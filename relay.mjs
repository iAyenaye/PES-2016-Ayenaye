// Same relay for Cloudflare Workers and `wrangler dev` on a LAN.
import { DurableObject } from 'cloudflare:workers';
const socketPaths = new Map([['/api/pes/v1', 'v1'], ['/api/pes/v2', 'v2'], ['/api/pes/v3', 'v3']]);
const healthPath = '/api/pes/health';
const CODE = /^[A-Z2-9]{10}$/;
const OPEN = 1;
const okSocket = s => s.readyState === OPEN;
const send = (s, data) => { try { s.send(data); return true; } catch { return false; } };
const json = (s, message) => send(s, JSON.stringify(message));
const close = (s, code = 1000, reason = '') => { try { s.close(code, reason); } catch {} };
const reply = (body, status) => new Response(body, {status, headers: {'Cache-Control':'no-store'}});

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    if (url.pathname === healthPath) {
      if (request.method !== 'GET' && request.method !== 'HEAD') return reply('Method not allowed', 405);
      return new Response(request.method === 'HEAD' ? null : JSON.stringify({ok:true, relay:'pes-v1'}), {
        headers: {'Content-Type':'application/json; charset=utf-8', 'Cache-Control':'no-store'}
      });
    }
    const protocol = socketPaths.get(url.pathname);
    if (!protocol) return env.ASSETS.fetch(request);
    if (request.method !== 'GET' || request.headers.get('Upgrade')?.toLowerCase() !== 'websocket') {
      return reply('WebSocket required', 426);
    }
    // Use the page origin, never a supplied backend address or the legacy TCP endpoint.
    if (request.headers.get('Origin') !== url.origin) return reply('Origin not allowed', 403);
    const mode = url.searchParams.get('mode');
    const code = url.searchParams.get('code');
    const sprint = url.searchParams.get('sprint');
    if (protocol === 'v3' && !['2','3'].includes(url.searchParams.get('lead'))) return reply('Invalid input buffer', 400);
    if (!['online','host','join'].includes(mode) || (mode !== 'online' && !CODE.test(code || '')) ||
        (sprint !== '0' && sprint !== '1')) return reply('Invalid match request', 400);
    const name = mode === 'online' ? 'quick-play-' + protocol : 'room-' + protocol + ':' + code;
    return env.ROOMS.get(env.ROOMS.idFromName(name)).fetch(request);
  }
};

export class PesRoom extends DurableObject {
  constructor(ctx, env) { super(ctx, env); this.ctx = ctx; this.rates = new WeakMap(); }
  fetch(request) {
    const url = new URL(request.url);
    const params = url.searchParams;
    const isV3 = url.pathname === '/api/pes/v3';
    const requestedLead = isV3 && params.get('lead') === '2' ? 2 : 3;
    const extended = Number(params.get('leadPref'));
    const leadPref = isV3 && [2,3,4,5].includes(extended) && Math.min(3, extended) === requestedLead ? extended : null;
    const mode = params.get('mode');
    const sprint = Number(params.get('sprint'));
    const pair = new WebSocketPair();
    const [client, server] = Object.values(pair);
    const sockets = this.ctx.getWebSockets().filter(s => okSocket(s) && s.deserializeAttachment()?.phase !== 'closed');
    const pending = sockets.find(s => s.deserializeAttachment()?.phase === 'waiting');
    const reject = message => {
      this.ctx.acceptWebSocket(server);
      server.serializeAttachment({phase:'closed'});
      json(server, {type:'error', message});
      close(server, 1008, 'Room unavailable');
      return new Response(null, {status:101, webSocket:client});
    };
    if (mode === 'host' && sockets.length) return reject('That room already exists. Create a new room.');
    if (mode === 'join' && !pending) return reject('Room not found or already in a match. Check the code with the host.');
    if (sockets.length >= 256) return reject('Matchmaking is busy. Please try again shortly.');
    this.ctx.acceptWebSocket(server);
    const peer = pending?.deserializeAttachment();
    if (!peer) {
      server.serializeAttachment({phase:'waiting', sprint, ...(isV3 ? {requestedLead, leadPref} : {})});
      json(server, {type:'waiting'});
    } else {
      const match = crypto.randomUUID();
      pending.serializeAttachment({phase:'playing', match, role:6});
      server.serializeAttachment({phase:'playing', match, role:8});
      // Older clients understand only 2 and 3; never send them an extended value.
      const bothExtended = leadPref !== null && [2,3,4,5].includes(peer.leadPref) &&
        Math.min(3, peer.leadPref) === peer.requestedLead;
      const agreed = !isV3 ? {} : bothExtended
        ? {lead: Math.max(peer.leadPref, leadPref), extendedLead:true}
        : {lead: Math.max(peer.requestedLead === 2 ? 2 : 3, requestedLead)};
      if (!json(pending, {type:'match', role:6, sprint:peer.sprint, ...agreed}) ||
          !json(server, {type:'match', role:8, sprint:peer.sprint, ...agreed})) {
        this.end(pending); this.end(server);
      }
    }
    return new Response(null, {status:101, webSocket:client});
  }
  peer(socket, meta) {
    return this.ctx.getWebSockets().find(s => {
      if (s === socket || !okSocket(s)) return false;
      const p = s.deserializeAttachment();
      return p?.phase === 'playing' && p.match === meta.match && p.role !== meta.role;
    });
  }
  webSocketMessage(socket, payload) {
    const meta = socket.deserializeAttachment();
    const now = Date.now();
    const previous = this.rates.get(socket) || {time:now, tokens:180};
    const tokens = Math.min(180, previous.tokens + (now - previous.time) * 0.12);
    this.rates.set(socket, {time:now, tokens:tokens - 1});
    if (tokens < 1 || meta?.phase !== 'playing' || !(payload instanceof ArrayBuffer) ||
        payload.byteLength < 1 || payload.byteLength > 255) {
      this.end(socket, 1008, 'Invalid game packet');
      return;
    }
    const other = this.peer(socket, meta);
    if (!other || !send(other, payload)) this.end(socket, 1011, 'Peer disconnected');
  }
  end(socket, code = 1000, reason = '') {
    const meta = socket.deserializeAttachment();
    if (meta?.phase === 'closed') { close(socket, code, reason); return; }
    socket.serializeAttachment({phase:'closed'});
    if (meta?.phase === 'playing') {
      const other = this.peer(socket, meta);
      if (other) {
        other.serializeAttachment({phase:'closed'});
        json(other, {type:'peer-left'});
        close(other, 1000, 'Peer left');
      }
    }
    close(socket, code, reason);
  }
  webSocketClose(socket, code) { this.end(socket, code === 1000 ? 1000 : 1011); }
  webSocketError(socket) { this.end(socket, 1011); }
}
