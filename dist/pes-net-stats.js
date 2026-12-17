/* Opt-in netplay diagnostics; no telemetry leaves the device. */
(() => {
  'use strict';
  let enabled = false, timer = null;
  const box = document.createElement('div');
  box.id = 'pes-net-stats';
  box.hidden = true;
  box.style.cssText = 'position:fixed;left:50%;transform:translateX(-50%);bottom:max(6px,env(safe-area-inset-bottom));width:max-content;max-width:94vw;z-index:2147483647;pointer-events:none;background:#101710ed;color:#e7f7e4;border:1px solid #81a085;border-radius:6px;padding:4px 8px;font:11px/1.35 monospace;text-align:center;white-space:pre-line';
  document.body.append(box);
  let lead = 0, playing = false, done = false;
  let frames=0, baseline=0, last=0, gaps=0, maxGap=0;
  let waitAt=-1, waits=0, waitMs=0, maxWait=0;
  const now = () => performance.now();
  const startWindow = () => { frames=0; baseline=now(); last=0; };
  function waitFinish() {
    if (waitAt < 0) return;
    const elapsed = now() - waitAt;
    waitAt = -1;
    waitMs += elapsed;
    maxWait = Math.max(maxWait, elapsed);
  }
  function draw() {
    if (!enabled) return;
    if (!lead) { box.textContent='Net stats enabled · start an online match'; return; }
    if (!playing && !done) { box.textContent=`${lead} ticks / ${lead*52} ms scheduled · waiting for gameplay`; return; }
    const t=now(), open=waitAt>=0 ? t-waitAt : 0;
    const rate = done ? 'match ended' : `${(frames*1000/Math.max(1,t-baseline)).toFixed(1)} updates/s`;
    const text = `${lead} ticks / ${lead*52} ms scheduled · ${rate}\nInput waits: ${waits} (${Math.round(waitMs+open)} ms total, ${Math.round(Math.max(maxWait,open))} ms max)${waitAt>=0?' · WAITING':''}\nPaint gaps ≥80 ms: ${gaps} (${Math.round(maxGap)} ms max)`;
    if (box.textContent !== text) box.textContent=text;
  }
  window.PESNetStats = Object.freeze({
    setEnabled(value) {
      if (enabled === Boolean(value)) return;
      enabled = Boolean(value); box.hidden = !enabled;
      if (!enabled) { clearInterval(timer); timer=null; waitAt=-1; return; }
      gaps=maxGap=waits=waitMs=maxWait=0; waitAt=-1; startWindow(); draw();
      timer=setInterval(() => { if (!playing || document.hidden) return; draw(); frames=0; baseline=now(); }, 1000);
    },
    match(value) {
      lead=value; playing=done=false; gaps=maxGap=waits=waitMs=maxWait=0; waitAt=-1;
      startWindow(); draw();
    },
    kickoff() { if (lead && !done) { playing=true; startWindow(); } },
    waitStart() { if (enabled && playing && waitAt < 0) { waitAt=now(); ++waits; } },
    waitFinish,
    frame() {
      if (!enabled || !playing || document.hidden) return;
      const t=now();
      if (last) { const gap=t-last; if (gap>=80) ++gaps; maxGap=Math.max(maxGap,gap); }
      last=t; ++frames;
    },
    end() { if (!lead || done) return; waitFinish(); playing=false; done=true; draw(); }
  });
  document.addEventListener('visibilitychange', startWindow);
  window.PESNetStats.setEnabled(new URLSearchParams(location.search).get('netstats') === '1');
})();
