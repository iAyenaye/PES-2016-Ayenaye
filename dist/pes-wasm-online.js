/* WASM GC adapter for the same v3 lockstep protocol as game.js. */
(() => {
  'use strict';
  const stats = window.PESNetStats;
  const TAG = 0xa7, MAX_PENDING = 64;
  let current = null;
  const start = (choice, sprint, callbacks) => {
    current?.link?.stop();
    const session = {lead: 0, sprint: 0, sent: 0, received: 0, consumed: 0, delayed: [], link: null};
    current = session;
    try {
      session.link = window.PESNet.start(choice, sprint, {
        match(role, agreedSprint, lead) {
          if (current !== session) return;
          session.lead = lead;
          session.sprint = agreedSprint;
          stats?.match(lead);
          callbacks.match(role, agreedSprint);
        },
        packet(bytes) {
          if (current !== session || !session.lead) return false;
          if (bytes.length === 8 && bytes[0] === TAG) {
            if (session.received - session.consumed >= MAX_PENDING || !(bytes[7] & 0x40) ||
                new DataView(bytes.buffer, bytes.byteOffset, bytes.byteLength).getUint32(1) !== (session.received >>> 0)) return false;
            if (!callbacks.packet(bytes.subarray(5, 8))) return false;
            ++session.received;
            stats?.waitFinish();
            return true;
          }
          return bytes.length !== 3 && callbacks.packet(bytes);
        },
        end() {
          if (current !== session) return;
          current = null;
          stats?.end();
          callbacks.end();
        }
      }, 'v3');
    } catch (error) {
      if (current === session) current = null;
      throw error;
    }
    return session.link;
  };
  const imports = Object.freeze({
    local(raw) {
      const s = current;
      return !s?.lead ? raw : s.delayed.length < s.lead ? (0x400000 | (s.sprint << 23)) : s.delayed[0];
    },
    send(raw, mode) {
      const s = current;
      if (!s?.lead) return 1;
      const sample = (raw & 0x3fffff) | 0x400000 | (mode << 23);
      const bytes = new Uint8Array(8);
      bytes[0] = TAG;
      new DataView(bytes.buffer).setUint32(1, s.sent >>> 0);
      bytes[5] = sample;
      bytes[6] = sample >>> 8;
      bytes[7] = sample >>> 16;
      if (!s.link.send(bytes)) return 1;
      if (!s.sent) stats?.kickoff();
      if (s.delayed.length === s.lead) s.delayed.shift();
      s.delayed.push(sample);
      ++s.sent;
      stats?.frame();
      return 0;
    },
    prime() {
      const s = current;
      if (!s?.lead) return 0;
      if (s.sent >= 1 && s.sent <= s.lead) return 0x40 | (s.sprint << 7);
      if (s.consumed >= s.received) stats?.waitStart();
      ++s.consumed;
      return 0;
    }
  });
  window.PESWsm = Object.freeze({start, installImports(target) { target.pesOnline = imports; }});
})();
