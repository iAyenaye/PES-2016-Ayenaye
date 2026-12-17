/* Browser-only PES multiplayer UI and WebSocket transport. */
(() => {
  'use strict';
  const status = document.createElement('div');
  status.id = 'pes-net-status';
  status.setAttribute('role', 'status');
  status.style.cssText = 'max-width:min(92vw,480px);text-align:center;color:#d8f4db;line-height:1.25';
  status.hidden = true;
  const label = document.createElement('span');
  const cancel = document.createElement('button');
  cancel.type = 'button'; cancel.textContent = 'Cancel'; cancel.style.marginLeft = '.65em';
  status.append(label, cancel);
  document.querySelector('#help').after(status);

  const dialog = document.createElement('dialog');
  dialog.setAttribute('aria-label', 'Join a PES LAN room');
  dialog.style.cssText = 'max-width:min(83vw,360px);color:#eee;background:#161b17;border:1px solid #81a085;border-radius:8px;padding:1.25em';
  dialog.innerHTML = '<form method="dialog"><h2>Join LAN room</h2><p>Open the same game address as the host and enter their room code.</p><label>Room code <input required name="code" minlength="10" maxlength="10" pattern="[A-Za-z2-9]{10}" autocomplete="off" autocapitalize="characters" spellcheck="false"></label><p><button value="join">Join</button> <button value="cancel" formnovalidate>Cancel</button></p></form>';
  document.body.append(dialog);
  const input = dialog.querySelector('input');
  // The TeaVM shell captures navigation keys at window scope. Keep typing in the dialog.
  for (const event of ['keydown','keyup']) dialog.addEventListener(event, e => e.stopPropagation());

  const codePattern = /^[A-Z2-9]{10}$/;
  const remember = code => { try { localStorage.setItem('pes.lan.last-room.v1', code); } catch {} };
  const recall = () => { try { return localStorage.getItem('pes.lan.last-room.v1') || ''; } catch { return ''; } };
  const newCode = () => Array.from(crypto.getRandomValues(new Uint8Array(10)), b => 'ABCDEFGHJKLMNPQRSTUVWXYZ23456789'[b & 31]).join('');
  const focusGame = () => document.querySelector('#game').focus({preventScroll:true});
  let current = null;
  function show(message, button) {
    label.textContent = message;
    cancel.hidden = !button;
    cancel.textContent = button || 'Cancel';
    status.hidden = !message;
  }
  cancel.addEventListener('click', () => { current?.stop('Match cancelled.'); focusGame(); });

  const legacyLead = new URLSearchParams(location.search).get('netlead') === '2' ? 2 : 3;
  function start(choice, sprint, callbacks, protocol = 'v1') {
    current?.stop();
    const choiceLead = window.PESSettings?.onlineLead?.();
    const preferredLead = [2,3,4,5].includes(choiceLead) ? choiceLead : legacyLead;
    const compatibleLead = Math.min(3, preferredLead);
    let socket, timer, matched = false, ended = false, room = '';
    const mode = choice === 121 ? 'online' : choice === 117 ? 'host' : 'join';
    const session = {
      send(bytes) {
        if (ended || !matched || socket?.readyState !== WebSocket.OPEN || socket.bufferedAmount > 16384) {
          session.stop('Connection lost or too slow. Please start a new match.'); return false;
        }
        try { socket.send(bytes); return true; }
        catch { session.stop('Could not send game data.'); return false; }
      },
      stop(message) {
        if (ended) return;
        ended = true;
        clearTimeout(timer);
        if (dialog.open) dialog.close('cancel');
        if (socket && socket.readyState < WebSocket.CLOSING) socket.close(1000);
        if (current === session) { current = null; if (message) show(message); else if (!cancel.hidden) show(''); }
        callbacks.end();
      }
    };
    current = session;
    function open(code = '') {
      if (ended) return;
      room = code;
      if (location.protocol !== 'http:' && location.protocol !== 'https:') {
        session.stop('Multiplayer needs the game served over HTTP or HTTPS.'); return;
      }
      // Use the same host as the game, so the relay follows this Worker deployment.
      const url = new URL('/api/pes/' + protocol, location.origin);
      url.protocol = location.protocol === 'https:' ? 'wss:' : 'ws:';
      url.search = new URLSearchParams({mode, sprint:String(sprint), ...(code ? {code} : {}), ...(protocol === 'v3' ? {lead:String(compatibleLead), leadPref:String(preferredLead)} : {})}).toString();
      show(mode === 'host' ? `Opening LAN room ${code}…` : 'Connecting to multiplayer…', 'Cancel');
      try { socket = new WebSocket(url); socket.binaryType = 'arraybuffer'; }
      catch { session.stop('Could not open multiplayer. Run the Worker rather than a static-only server.'); return; }
      timer = setTimeout(() => session.stop('Could not connect. Run the Worker rather than a static-only server.'), 12000);
      socket.addEventListener('message', e => {
        if (ended) return;
        if (e.data instanceof ArrayBuffer) {
          if (!matched || !e.data.byteLength || e.data.byteLength > 255 || !callbacks.packet(new Uint8Array(e.data))) {
            session.stop('Invalid game data or the match fell too far behind.');
          }
          return;
        }
        let response;
        try { response = JSON.parse(e.data); } catch { session.stop('Invalid relay response.'); return; }
        if (response?.type === 'waiting' && !matched) {
          clearTimeout(timer);
          show(mode === 'host' ? `LAN room: ${code} · Share this code with your opponent.` : 'Online · Waiting for an opponent…', 'Cancel');
          timer = setTimeout(() => session.stop('No opponent joined in time. Please try again.'), 180000);
        } else if (response?.type === 'match' && !matched && [6,8].includes(response.role) && [0,1].includes(response.sprint)) {
          if (protocol === 'v3' && (response.extendedLead === true
              ? (![2,3,4,5].includes(response.lead) || response.lead < preferredLead)
              : (![2,3].includes(response.lead) || response.lead < compatibleLead))) {
            session.stop('Could not agree on the input buffer. Reload both game pages and try again.'); return;
          }
          clearTimeout(timer); matched = true;
          if (room && mode === 'join') remember(room);
          show(mode === 'online' ? 'Online opponent connected.' : `LAN room ${room} connected.`, 'Leave');
          if (protocol === 'v3' && preferredLead > 3 && response.extendedLead !== true) {
            label.textContent += ' Using 3 ticks (older build).';
          }
          callbacks.match(response.role, response.sprint, response.lead);
        } else if (response?.type === 'error' && typeof response.message === 'string') {
          session.stop(response.message.slice(0,160));
        } else if (response?.type === 'peer-left') {
          session.stop('Opponent disconnected. Start a new match to play again.');
        } else session.stop('Invalid relay response.');
      });
      socket.addEventListener('error', () => session.stop('Multiplayer relay unavailable. Use the Worker game URL, not a static-only server.'));
      socket.addEventListener('close', () => session.stop(matched ? 'Connection closed. Start a new match to play again.' : 'Multiplayer connection closed. Please try again.'));
    }
    // Wait until the selecting keyup has reached the game before taking keyboard focus.
    setTimeout(() => {
      if (ended) return;
      if (mode !== 'join') {
        let hostCode = '';
        if (mode === 'host') {
          try { hostCode = localStorage.getItem('pes.lan.host-room.v1') || ''; } catch {}
          if (!codePattern.test(hostCode)) hostCode = newCode();
          try { localStorage.setItem('pes.lan.host-room.v1', hostCode); } catch {}
        }
        open(hostCode); return;
      }
      const previous = recall();
      if (choice === 119 && codePattern.test(previous)) { open(previous); return; }
      input.value = ''; dialog.returnValue = '';
      show('Enter the code from the LAN host.', 'Cancel');
      dialog.addEventListener('close', () => {
        if (ended) return;
        focusGame();
        const code = input.value.trim().toUpperCase();
        if (dialog.returnValue === 'join' && codePattern.test(code)) { remember(code); open(code); }
        else session.stop('LAN join cancelled.');
      }, {once:true});
      dialog.showModal();
      input.focus();
    }, 80);
    return session;
  }
  window.addEventListener('pagehide', () => current?.stop());
  window.PESNet = Object.freeze({start});
})();
