/* PES browser audio: original MIDI identities -> supplied MP3 recordings.
 * Keep this file identical in dist/ and src/main/webapp/.
 * The compiled game and original Java resources do not need rebuilding.
 */
(function (g) {
  'use strict';
  const tracks = {
    ccaafc1e: [454, 'track_01.mp3'], '5c5b7871': [428, 'track_02.mp3'],
    '8080ffd8': [475, 'track_03.mp3'], cf4f0f38: [279, 'track_04.mp3'],
    '40967488': [174, 'track_05.mp3'], c2986507: [192, 'track_06.mp3'],
    a233534c: [415, 'track_07.mp3'], '2b5bb412': [127, 'track_08.mp3'],
    d69b438c: [101, 'track_09.mp3'], '294aaf24': [4436, 'track_10.mp3'],
    '92c98ee3': [3147, 'track_11.mp3'], e03a4e0a: [1426, 'track_12.mp3'],
    '146bd0df': [915, 'track_13.mp3'], '0742cf8d': [3022, 'track_14.mp3']
  };
  /* The compiled port also delivers each MIDI with one trailing zero byte.
   * These are exact FNV-1a/length identities of those runtime buffers, not
   * guessed song names or a fallback based on length. The clean MIDI entries
   * above remain valid. Resource numbers below are the original a.java slots
   * in libs/game.jar resource /0; slot 9 is AMR and keeps its existing path.
   */
  Object.assign(tracks, {
    '4f2ae33a': [455, 'track_01.mp3'],  // resource 0, offset 29404
    d4fe99e3: [429, 'track_02.mp3'],    // resource 1, offset 29859
    '2312c108': [476, 'track_03.mp3'],  // resource 2, offset 30288
    '9174f528': [280, 'track_04.mp3'],  // resource 3, offset 30764
    '34d97218': [175, 'track_05.mp3'],  // resource 4, offset 31044
    '5ce70a05': [193, 'track_06.mp3'],  // resource 5, offset 31219
    a2cc20a4: [416, 'track_07.mp3'],    // resource 6, offset 31412
    '535c7856': [128, 'track_08.mp3'],  // resource 7, offset 31828
    '626b5564': [102, 'track_09.mp3'],  // resource 8, offset 31956
    '2491b5ac': [4437, 'track_10.mp3'], // resource 10, offset 37231
    f64bef59: [3148, 'track_11.mp3'],   // resource 11, offset 41668
    '05c8d9be': [1427, 'track_12.mp3'], // resource 12, offset 44816
    '04b9cf0d': [916, 'track_13.mp3'],  // resource 13, offset 46243
    fb2cbaf7: [3023, 'track_14.mp3']    // resource 14, offset 47159
  });
  const stats = { created: 0, prefetched: 0, started: 0, midiParsed: 0,
    midiNotes: 0, mp3Recognized: 0, amrRecognized: 0, unsupported: 0,
    parseErrors: 0, playErrors: 0, autoplayBlocked: 0 };
  const players = new Map();
  let next = 1;
  function bytes(a) {
    const b = new Uint8Array(a && Number(a.length) || 0);
    for (let i = 0; i < b.length; i++) b[i] = Number(a[i]) & 255;
    return b;
  }
  function text(b, p, n) {
    return String.fromCharCode.apply(null, Array.from(b.subarray(p, p + n)));
  }
  function hash(b) {
    let h = 2166136261;
    for (const x of b) h = Math.imul(h ^ x, 16777619) >>> 0;
    return h.toString(16).padStart(8, '0');
  }
  function create(data, type) {
    const b = bytes(data);
    const off = b[0] === 0 && text(b, 1, 4) === 'MThd' ? 1 : 0;
    let kind = 'unsupported', src = null;
    if (text(b, off, 4) === 'MThd') {
      const midi = b.subarray(off), match = tracks[hash(midi)];
      if (match && match[0] === midi.length) {
        kind = 'mp3'; src = 'audio/' + match[1]; stats.mp3Recognized++;
      }
    } else {
      const amrOffset = b[0] === 1 ? 1 : 0;
      if (text(b, amrOffset, 6) === '#!AMR\n') {
        kind = 'amr'; src = 'audio/amr0.wav'; stats.amrRecognized++;
      }
    }
    if (!src) {
      stats.unsupported++;
      console.warn('PES audio: no replacement for resource', type, b.length, hash(b));
    }
    const id = next++;
    players.set(id, { id, kind, src, type, loops: 1, remaining: 1,
      playing: false, want: false, audio: null, position: 0, token: 0 });
    stats.created++;
    return id;
  }
  function applyPosition(p) {
    if (!p.audio || p.audio.readyState < 1) return;
    const duration = p.audio.duration;
    if (Number.isFinite(duration)) p.position = Math.min(p.position, duration);
    try { p.audio.currentTime = p.position; } catch (_) { /* metadata not ready */ }
  }
  function failed(p, token, error) {
    if (p.token !== token || !players.has(p.id)) return;
    p.playing = false;
    if (error && error.name === 'NotAllowedError') {
      p.want = true; stats.autoplayBlocked++;
    } else {
      p.want = false; stats.playErrors++;
      console.warn('PES audio playback failed:', p.src, error);
    }
  }
  function play(p) {
    const token = ++p.token;
    p.want = false; p.playing = true;
    applyPosition(p);
    try {
      const promise = p.audio.play();
      if (promise && promise.catch) promise.catch(e => failed(p, token, e));
    } catch (e) { failed(p, token, e); }
  }
  function ensureAudio(p) {
    if (!p.src || p.audio) return;
    const audio = p.audio = new g.Audio(new URL(p.src, document.baseURI).href);
    audio.preload = 'auto';
    audio.addEventListener('loadedmetadata', () => applyPosition(p));
    audio.addEventListener('ended', () => {
      if (!p.playing || !players.has(p.id)) return;
      p.position = 0;
      if (p.loops < 0 || --p.remaining > 0) play(p);
      else { p.playing = false; p.want = false; }
    });
    audio.addEventListener('error', () => {
      if (players.has(p.id)) failed(p, p.token, audio.error || new Error('Cannot load ' + p.src));
    });
  }
  function prefetch(id) {
    const p = players.get(id);
    if (!p) return;
    stats.prefetched++;
    const existed = !!p.audio;
    ensureAudio(p);
    if (p.audio && !existed) p.audio.load();
  }
  function setLoopCount(id, n) {
    const p = players.get(id);
    if (!p) return;
    n = Number(n);
    if (!Number.isInteger(n) || n === 0 || n < -1) throw new RangeError('Invalid loop count');
    p.loops = n; p.remaining = n;
    if (p.audio) p.audio.loop = n < 0;
  }
  function begin(p) {
    if (!p.want || p.playing || !p.src) return;
    ensureAudio(p);
    p.audio.loop = p.loops < 0;
    stats.started++;
    play(p);
  }
  function start(id) {
    const p = players.get(id);
    if (!p || p.playing || p.want || !p.src) return;
    p.want = true; p.remaining = p.loops;
    begin(p);
  }
  function stop(id) {
    const p = players.get(id);
    if (!p) return;
    p.token++; p.want = false; p.playing = false; p.position = 0;
    if (p.audio) { p.audio.pause(); applyPosition(p); }
  }
  function seek(id, microseconds) {
    const p = players.get(id);
    if (!p) return 0;
    const t = Number(microseconds);
    p.position = Number.isFinite(t) ? Math.max(0, t / 1000000) : 0;
    applyPosition(p);
    return Math.round(p.position * 1000000);
  }
  function destroy(id) {
    const p = players.get(id);
    if (!p) return;
    stop(id);
    players.delete(id);
    if (p.audio) { p.audio.removeAttribute('src'); p.audio.load(); p.audio = null; }
  }
  function isPlaying(id) {
    const p = players.get(id);
    return !!(p && (p.playing || p.want));
  }
  function unlock() {
    for (const p of players.values()) if (p.want && !p.playing) begin(p);
  }
  for (const name of ['keydown', 'pointerdown', 'touchstart']) g.addEventListener(name, unlock, true);
  g.PESCompatAudio = { create, prefetch, setLoopCount, start, stop, seek,
    destroy, isPlaying, stats, backend: 'mp3' };
})(window);
