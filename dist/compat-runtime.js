/* PES2016 compatibility layer only. No game state or game assets are replaced here. */
(function(global){
'use strict';
const stats={surfaces:0,reads:0,regions:0,rgb:0,crops:0,preloaded:0,preloadFailed:0,failedAssets:[],transforms:0};
function surface(w,h,p,white){
 const c=document.createElement('canvas');c.width=w;c.height=h;c.__pesReady=true;const g=c.getContext('2d',{willReadFrequently:true});g.imageSmoothingEnabled=false;
 if(p){const im=g.createImageData(w,h),d=im.data;for(let i=0;i<w*h;i++){let v=p[i]>>>0,j=i*4;d[j]=(v>>>16)&255;d[j+1]=(v>>>8)&255;d[j+2]=v&255;d[j+3]=(v>>>24)&255;}g.putImageData(im,0,0);}
 else if(white){g.fillStyle='#ffffff';g.fillRect(0,0,w,h);}
 stats.surfaces++;return c;
}
function clipped(c,cx,cy,cw,ch,fn){if(cw<=0||ch<=0)return;const g=c.getContext('2d');g.save();try{g.setTransform(1,0,0,1,0,0);g.globalAlpha=1;g.globalCompositeOperation='source-over';g.imageSmoothingEnabled=false;g.beginPath();g.rect(cx,cy,cw,ch);g.clip();fn(g);}finally{g.restore();}}
const transforms=[(w,h)=>[1,0,0,1,0,0],(w,h)=>[1,0,0,-1,0,h],(w,h)=>[-1,0,0,1,w,0],(w,h)=>[-1,0,0,-1,w,h],(w,h)=>[0,1,1,0,0,0],(w,h)=>[0,1,-1,0,h,0],(w,h)=>[0,-1,1,0,0,w],(w,h)=>[0,-1,-1,0,h,w]];
function region(d,cx,cy,cw,ch,s,sx,sy,w,h,t,x,y){
 stats.regions++;if(t)stats.transforms++;
 if(s&&s.__pesReady===false){if(!s.__pesWaiters)s.__pesWaiters=new Map();const k=[cx,cy,cw,ch,sx,sy,w,h,t,x,y].join(':');if(!s.__pesWaiters.has(k))s.__pesWaiters.set(k,()=>region(d,cx,cy,cw,ch,s,sx,sy,w,h,t,x,y));return;}
 if(cw<=0||ch<=0)return;
 if(t===0&&s&&s!==d&&w>0&&h>0&&sx>=0&&sy>=0&&sx+w<=s.width&&sy+h<=s.height&&
    Number.isInteger(x)&&Number.isInteger(y)&&Number.isInteger(w)&&Number.isInteger(h)&&
    Number.isInteger(sx)&&Number.isInteger(sy)&&Number.isInteger(cx)&&Number.isInteger(cy)&&Number.isInteger(cw)&&Number.isInteger(ch)){
   const g=d.getContext('2d');
   // Unscaled integer blits with default compositing need no extra Canvas path/clip.
   if(g.globalAlpha===1&&g.globalCompositeOperation==='source-over'&&g.getTransform().isIdentity&&
      (!g.filter||g.filter==='none')&&g.shadowColor==='rgba(0, 0, 0, 0)'){
      const l=Math.max(x,cx,0),top=Math.max(y,cy,0),r=Math.min(x+w,cx+cw,d.width),b=Math.min(y+h,cy+ch,d.height);
      if(l>=r||top>=b)return;
      g.drawImage(s,sx+l-x,sy+top-y,r-l,b-top,l,top,r-l,b-top);
      return;
   }
 }
 clipped(d,cx,cy,cw,ch,g=>{g.translate(x,y);g.transform(...transforms[t](w,h));g.drawImage(s,sx,sy,w,h,0,0,w,h);});
}
function crop(s,x,y,w,h,t){stats.crops++;const c=surface(t>=4?h:w,t>=4?w:h,null,false);region(c,0,0,c.width,c.height,s,x,y,w,h,t,0,0);return c;}
function read(s,a,o,scan,x,y,w,h){stats.reads++;const p=s.getContext('2d').getImageData(x,y,w,h).data;for(let yy=0;yy<h;yy++)for(let xx=0;xx<w;xx++){const i=(yy*w+xx)*4;a[o+yy*scan+xx]=(p[i+3]<<24)|(p[i]<<16)|(p[i+1]<<8)|p[i+2];}}
// Keep at most two small scratch surfaces. putImageData replaces every pixel,
// so reusing a scratch surface cannot carry over alpha or color from another draw.
const rgbScratch = new Map();
function makeRgbScratch(w,h){
 const c=surface(w,h,null,false),ctx=c.getContext('2d');
 return {c,ctx,image:ctx.createImageData(w,h)};
}
function rgb(d,cx,cy,cw,ch,a,o,scan,x,y,w,h,alpha){
 stats.rgb++;
 const l=Math.max(x,cx,0),top=Math.max(y,cy,0),r=Math.min(x+w,cx+cw,d.width),bot=Math.min(y+h,cy+ch,d.height);
 if(r<=l||bot<=top)return;
 const rw=r-l,rh=bot-top,key=rw+':'+rh;
 let scratch=rgbScratch.get(key);
 if(!scratch)scratch=makeRgbScratch(rw,rh);
 if(rw*rh<=76800){
  rgbScratch.delete(key);rgbScratch.set(key,scratch);
  if(rgbScratch.size>2)rgbScratch.delete(rgbScratch.keys().next().value);
 }
 const pixels=scratch.image.data;
 for(let yy=0,i=0;yy<rh;yy++){
  let src=o+(top-y+yy)*scan+l-x;
  for(let xx=0;xx<rw;xx++,src++){
   const v=a[src];pixels[i++]=v>>>16&255;pixels[i++]=v>>>8&255;pixels[i++]=v&255;pixels[i++]=alpha?v>>>24:255;
  }
 }
 scratch.ctx.putImageData(scratch.image,0,0);
 clipped(d,cx,cy,cw,ch,g=>g.drawImage(scratch.c,l,top));
}
function primitive(d,cx,cy,cw,ch,kind,x,y,w,h,color,stroke){clipped(d,cx,cy,cw,ch,g=>{g.fillStyle='#'+(color>>>0).toString(16).padStart(6,'0');if(kind===0){g.fillRect(x,y,w,h);return;}
 // MIDP lines include both endpoints. Bresenham avoids Canvas half-pixel antialiasing.
 function line(x0,y0,x1,y1){let dx=Math.abs(x1-x0),sx=x0<x1?1:-1,dy=-Math.abs(y1-y0),sy=y0<y1?1:-1,err=dx+dy,k=0;for(;;){if(!stroke||!(k&1))g.fillRect(x0,y0,1,1);if(x0===x1&&y0===y1)break;const e=2*err;if(e>=dy){err+=dy;x0+=sx;}if(e<=dx){err+=dx;y0+=sy;}k++;}}
 if(kind===2)line(x,y,w,h);else{line(x,y,x+w,y);if(h)line(x,y+h,x+w,y+h);if(h>1){line(x,y+1,x,y+h-1);if(w)line(x+w,y+1,x+w,y+h-1);}}
});}
const imageCache=new Map();function assetKey(p){let s=String(p||'');while(s.charAt(0)==='/')s=s.slice(1);if(s.indexOf('game-assets/')===0)s=s.slice(12);return s;}function cachedSurface(p){return imageCache.get(assetKey(p))||null;}async function preloadAssets(paths){
 const names=Array.from(new Set((paths||[]).map(assetKey)));
 let next=0;
 async function loadOneWorker(){
  while(next<names.length){
   const k=names[next++];if(imageCache.has(k))continue;
   await new Promise(resolve=>{
    const fail=()=>{stats.preloadFailed++;stats.failedAssets.push(k);resolve();};
    const im=new global.Image();
    im.onload=()=>{try{
     const c=surface(im.naturalWidth||im.width,im.naturalHeight||im.height,null,false);
     c.getContext('2d').drawImage(im,0,0);imageCache.set(k,c);stats.preloaded++;resolve();
    }catch(e){fail();}};
    im.onerror=fail;
    const urlName=(global.PES_IMAGE_ASSET_URLS||{})[k]||k;
    im.src=new URL('game-assets/'+urlName,document.baseURI).href;
   });
  }
 }
 await Promise.all(Array.from({length:Math.min(6,names.length)},loadOneWorker));
}
function encodedSurface(w,h,data,o,n,path){if(path&&cachedSurface(path))return cachedSurface(path);const c=surface(w,h,null,false);c.__pesReady=false;c.__pesWaiters=new Map();const bytes=new Uint8Array(n);for(let i=0;i<n;i++)bytes[i]=(data[o+i]||0)&255;const url=URL.createObjectURL(new Blob([bytes],{type:'image/jpeg'})),im=new global.Image();im.onload=()=>{c.getContext('2d').drawImage(im,0,0,w,h);c.__pesReady=true;URL.revokeObjectURL(url);for(const f of c.__pesWaiters.values())try{f();}catch(e){}c.__pesWaiters.clear();};im.onerror=()=>{c.__pesReady=true;URL.revokeObjectURL(url);};im.src=url;return c;}global.PESCompat={surface,crop,read,region,rgb,primitive,stats,cachedSurface,preloadAssets,encodedSurface};
})(window);

/* Exact small-bitmap readback for MIDP font masks and indicator palettes.
 * Canvas remains the display renderer. Large composited camera surfaces retain
 * the existing Canvas readback path; no second software pitch is allocated.
 * Only use this after compat-runtime.js. No game data or artwork is modified.
 */
(function (global) {
'use strict';
const P = global.PESCompat;
if (!P || P.exactPixelsVersion) return;
const old = {surface:P.surface, region:P.region, rgb:P.rgb, primitive:P.primitive, read:P.read};
const mirrors = new WeakMap();
const SMALL_BITMAP_LIMIT = 8192;
P.exactPixelsVersion = 1;
P.stats.exactReads = 0;
P.stats.canvasReads = 0;
function valid(c) {
    const m = mirrors.get(c);
    if (m && m.w === c.width && m.h === c.height) return m;
    if (m) mirrors.delete(c);
    return null;
}
function blend(p, i, s) {
    const sa = s >>> 24;
    if (sa === 0) return;
    if (sa === 255 || (p[i] >>> 24) === 0) {p[i] = s; return;}
    const d = p[i], da = d >>> 24, inv = 1 - sa / 255;
    const oa = sa + da * inv;
    const r = Math.round((((s >>> 16) & 255) * sa + ((d >>> 16) & 255) * da * inv) / oa);
    const g = Math.round((((s >>> 8) & 255) * sa + ((d >>> 8) & 255) * da * inv) / oa);
    const b = Math.round(((s & 255) * sa + (d & 255) * da * inv) / oa);
    p[i] = (Math.round(oa) << 24) | (r << 16) | (g << 8) | b;
}
function bounds(d, cx, cy, cw, ch) {
    return [Math.max(0, cx), Math.max(0, cy), Math.min(d.width, cx + Math.max(0,cw)), Math.min(d.height, cy + Math.max(0,ch))];
}
P.surface = function (w, h, p, white) {
    const c = old.surface(w, h, p, white);
    // Immutable decoded PNG/RGB sources keep their original ARGB values at any
    // size. Small mutable scratch buffers also need exact color-key operations.
    if (p || w * h <= SMALL_BITMAP_LIMIT) {
        const pixels = new Int32Array(w * h);
        if (p) pixels.set(p);
        else if (white) pixels.fill(-1);
        mirrors.set(c, {w:w, h:h, p:pixels});
    }
    return c;
};
// Write straight into the validated MIDP destination, including negative scan strides.
P.read = function (s,a,o,scan,x,y,w,h) {
    const m=valid(s);
    if (!m) {
        P.stats.canvasReads++;
        old.read(s,a,o,scan,x,y,w,h);
        return;
    }
    P.stats.reads++;
    P.stats.exactReads++;
    for(let row=0;row<h;row++){
        const p=(y+row)*m.w+x;
        a.set(m.p.subarray(p,p+w),o+row*scan);
    }
};
// The non-Normal filter reads 320 consecutive full-width ranges from
// a finished offscreen world. Read 12 output rows' worth at a time.
const cameraWidths = new Map([[300,400],[352,470],[480,640]]);
let cameraTick = null;
P.cameraFrame = function (draw) {
    const previous = cameraTick;
    cameraTick = {pass:null};
    try { return draw(); } finally { cameraTick = previous; }
};
function cameraPixels(s,x,y,w,h) {
    if (!cameraTick) return null;
    const sh = cameraWidths.get(w);
    if (sh === undefined || s.width !== w || s.height !== sh || x !== 0 || h < 1 || h > 3) {
        cameraTick.pass = null;
        return null;
    }
    let pass = cameraTick.pass;
    if (y === 0) pass = cameraTick.pass = {s, row:0, start:0, end:0, data:null};
    if (!pass || pass.s !== s) { cameraTick.pass = null; return null; }
    const row = pass.row;
    if (y !== Math.floor(row*sh/320) || y+h !== Math.ceil((row+1)*sh/320)) {
        cameraTick.pass = null;
        return null;
    }
    if (y+h > pass.end) {
        pass.start = y;
        pass.end = Math.ceil(Math.min(row+12,320)*sh/320);
        pass.data = s.getContext('2d').getImageData(0,y,w,pass.end-y).data;
        P.stats.canvasReads++;
    }
    const from = (y-pass.start)*w*4;
    const data = pass.data.subarray(from,from+w*h*4);
    if (++pass.row === 320) cameraTick.pass = null;
    return data;
}

P.pixels = function (s, x, y, w, h) {
    P.stats.reads++;
    const m = valid(s), out = new Int32Array(w * h);
    if (m) {
        P.stats.exactReads++;
        for (let yy=0; yy<h; yy++) out.set(m.p.subarray((y+yy)*m.w+x, (y+yy)*m.w+x+w), yy*w);
    } else {
        let p = cameraPixels(s,x,y,w,h);
        if (!p) {
            P.stats.canvasReads++;
            p = s.getContext('2d').getImageData(x,y,w,h).data;
        }
        for (let i=0; i<out.length; i++) {const j=i*4; out[i]=(p[j+3]<<24)|(p[j]<<16)|(p[j+1]<<8)|p[j+2];}
    }
    return out;
};
P.read = function (s, a, o, scan, x, y, w, h) {
    const p = P.pixels(s,x,y,w,h);
    for (let yy=0; yy<h; yy++) for (let xx=0; xx<w; xx++) a[o+yy*scan+xx]=p[yy*w+xx];
};
P.region = function (d, cx, cy, cw, ch, s, sx, sy, w, h, t, x, y) {
    old.region(d,cx,cy,cw,ch,s,sx,sy,w,h,t,x,y);
    const dm=valid(d);
    if (!dm || w<=0 || h<=0 || cw<=0 || ch<=0) return;
    const sm=valid(s);
    // Never present a stale exact mirror when a non-raster/async source writes.
    if (!sm || s.__pesReady === false) {mirrors.delete(d); return;}
    const b=bounds(d,cx,cy,cw,ch), sp=d===s ? sm.p.slice() : sm.p;
    for (let yy=0; yy<h; yy++) for (let xx=0; xx<w; xx++) {
        let dx,dy;
        switch(t) {
        case 0: dx=xx;dy=yy;break;
        case 1: dx=xx;dy=h-1-yy;break;
        case 2: dx=w-1-xx;dy=yy;break;
        case 3: dx=w-1-xx;dy=h-1-yy;break;
        case 4: dx=yy;dy=xx;break;
        case 5: dx=h-1-yy;dy=xx;break;
        case 6: dx=yy;dy=w-1-xx;break;
        case 7: dx=h-1-yy;dy=w-1-xx;break;
        default: mirrors.delete(d);return;
        }
        dx+=x;dy+=y;
        if (dx>=b[0] && dx<b[2] && dy>=b[1] && dy<b[3]) blend(dm.p,dy*dm.w+dx,sp[(sy+yy)*sm.w+sx+xx]);
    }
};
P.crop = function (s,x,y,w,h,t) {
    P.stats.crops++;
    const c=P.surface(t>=4?h:w,t>=4?w:h,null,false);
    P.region(c,0,0,c.width,c.height,s,x,y,w,h,t,0,0);
    return c;
};
P.rgb = function (d,cx,cy,cw,ch,a,o,scan,x,y,w,h,alpha) {
    old.rgb(d,cx,cy,cw,ch,a,o,scan,x,y,w,h,alpha);
    const m=valid(d);if(!m)return;
    const b=bounds(d,cx,cy,cw,ch);
    const l=Math.max(x,b[0]),r=Math.min(x+w,b[2]),top=Math.max(y,b[1]),bottom=Math.min(y+h,b[3]);
    for(let yy=top;yy<bottom;yy++)for(let xx=l;xx<r;xx++) {
        const v=a[o+(yy-y)*scan+xx-x];blend(m.p,yy*m.w+xx,alpha?v:v|0xff000000);
    }
};
P.primitive = function(d,cx,cy,cw,ch,kind,x,y,w,h,color,stroke) {
    old.primitive(d,cx,cy,cw,ch,kind,x,y,w,h,color,stroke);
    const m=valid(d);if(!m)return;
    const b=bounds(d,cx,cy,cw,ch),v=(color&0xffffff)|0xff000000;
    function point(xx,yy) {if(xx>=b[0]&&xx<b[2]&&yy>=b[1]&&yy<b[3])m.p[yy*m.w+xx]=v;}
    function line(x0,y0,x1,y1) {
        let dx=Math.abs(x1-x0),sx=x0<x1?1:-1,dy=-Math.abs(y1-y0),sy=y0<y1?1:-1,err=dx+dy,k=0;
        for(;;){if(!stroke||!(k&1))point(x0,y0);if(x0===x1&&y0===y1)break;const e=2*err;if(e>=dy){err+=dy;x0+=sx;}if(e<=dx){err+=dx;y0+=sy;}k++;}
    }
    if(kind===0) {
        const l=Math.max(x,b[0]),r=Math.min(x+w,b[2]),top=Math.max(y,b[1]),bottom=Math.min(y+h,b[3]);
        if(r>l)for(let yy=top;yy<bottom;yy++)m.p.fill(v,yy*m.w+l,yy*m.w+r);
    }else if(kind===2)line(x,y,w,h);
    else{line(x,y,x+w,y);if(h)line(x,y+h,x+w,y+h);if(h>1){line(x,y+1,x,y+h-1);if(w)line(x+w,y+1,x+w,y+h-1);}}
};
})(window);
