package adoption.web;

/* The CSS of the website. Served at /css/furever.css. Split into several text blocks because Java limits one constant to 64 KB. */
final class Styles {
    private Styles() {}

    private static final String A = """
:root{--blue:#2a5793;--blue-d:#1d4274;--blue-h:#1d4274;--blue-t:#2a5793;--blue-l:#e8eff9;--peach:#ffbd59;--peach-l:#fff3dc;--peach-b:#ffe2a8;--on-peach:#1c2230;--ink:#1c2230;--ink2:#3b4357;--muted:#667085;--line:#e4e8ef;--line2:#cdd4e0;--bg:#f4f6fa;--surf:#fff;--surf2:#f9fafc;--tag:#e9edf4;--brand:#2a5793;--foot:#1d4274;--g1:#e8eff9;--g2:#fff3dc;--red:#b3402f;--red-bg:#b3402f;--red-l:#fbe9e5;--red-b:#f0c3ba;--ok:#1e6b3a;--ok-l:#e2f3e8;--ok-b:#bfe3cb;--pend:#7a5208;--pend-l:#fff1d2;--warn-t:#5a3d06;--r:22px;--font:-apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color-scheme:light}
:root[data-theme="dark"]{color-scheme:dark;--blue-h:#3a6db3;--blue-t:#8db4ec;--blue-l:#233652;--peach-l:#3b301b;--peach-b:#5a4824;--ink:#eceff4;--ink2:#c8cfdb;--muted:#9ba5b7;--line:#2e3644;--line2:#434d60;--bg:#14181f;--surf:#1d232d;--surf2:#222a36;--tag:#2b3445;--brand:#1f4175;--foot:#0f1c32;--g1:#151b26;--g2:#241f1a;--red:#f29a8c;--red-bg:#c2483a;--red-l:#3b2321;--red-b:#6a3a35;--ok:#74d49c;--ok-l:#1b3426;--ok-b:#2e5a42;--pend:#f2c874;--pend-l:#3b3016;--warn-t:#f3dba6}
*{box-sizing:border-box}
html{-webkit-text-size-adjust:100%}
body{margin:0;font-family:var(--font);color:var(--ink);background:var(--bg);font-size:16px;line-height:1.5;-webkit-font-smoothing:antialiased}
button,input,select,textarea{font-family:inherit;font-size:inherit;color:inherit}
a{color:inherit;text-decoration:none}
img{display:block;max-width:100%}
h1,h2,h3,h4{margin:0;font-weight:600;letter-spacing:-.015em;line-height:1.2}
p{margin:0}
.site{min-height:100vh;display:flex;flex-direction:column}
.in{width:100%;max-width:1200px;margin:0 auto;padding:0 28px}
.m{color:var(--muted)}.sm{font-size:13px;color:var(--muted)}.b{font-weight:600}.tc{text-align:center}
.h1{font-size:34px;font-weight:650}.h2{font-size:26px;font-weight:650}.h3{font-size:18px;font-weight:600}.h4{font-size:16px;font-weight:600}
.cap{font-size:12px;font-weight:600;text-transform:uppercase;letter-spacing:.09em;color:var(--muted)}
.row{display:flex;align-items:center}.col{display:flex;flex-direction:column}.sb{justify-content:space-between}.wrap{flex-wrap:wrap}.grow,.f1{flex:1}
.g4{gap:4px}.g6{gap:6px}.g8{gap:8px}.g12{gap:12px}.g16{gap:16px}
.stack{display:flex;flex-direction:column;gap:12px}
.ic{width:22px;height:22px;fill:none;stroke:currentColor;stroke-width:1.9;stroke-linecap:round;stroke-linejoin:round;flex:none}
.ic16{width:16px;height:16px}
.link{color:var(--blue-t);font-weight:600}.link:hover{text-decoration:underline}
[hidden]{display:none!important}
/* ---------- buttons ---------- */
.btn{display:inline-flex;align-items:center;justify-content:center;gap:8px;height:50px;padding:0 26px;border-radius:999px;border:2px solid transparent;font-weight:600;font-size:15px;cursor:pointer;white-space:nowrap;transition:background .15s,color .15s,border-color .15s}
.btn-p{background:var(--blue);color:#fff}.btn-p:hover{background:var(--blue-h)}
.btn-s{background:var(--surf);border-color:var(--blue-t);color:var(--blue-t)}.btn-s:hover{background:var(--blue-l)}
.btn-pe{background:var(--peach);color:var(--on-peach)}.btn-pe:hover{background:#ffcb7d}
.btn-d{background:var(--red-bg);color:#fff}.btn-ds{background:var(--surf);border-color:var(--red);color:var(--red)}.btn-ds:hover{background:var(--red-l)}
.btn-off{background:var(--line);color:var(--muted);cursor:default}
.btn-sm{height:40px;font-size:14px;padding:0 20px}.btn-w{width:100%}
.btnrow{display:flex;gap:12px;flex-wrap:wrap;align-items:center}
.btn:focus-visible,.input:focus-visible,a:focus-visible,summary:focus-visible{outline:3px solid var(--peach);outline-offset:2px}
/* ---------- top bar ---------- */
.top{position:sticky;top:0;z-index:50;background:var(--brand);color:#fff}
.top .in{display:flex;align-items:center;gap:20px;height:76px}
.logo{display:flex;align-items:center;gap:10px;font-weight:700;font-size:20px;letter-spacing:-.02em;color:var(--blue-t)}
.top .logo{color:#fff}
.logo .mark{width:50px;height:40px;flex:none}
.logo .mark .ic{display:none}
.menu{display:flex;gap:2px;flex:1;align-items:center;justify-content:center}
.menu a{padding:9px 13px;border-radius:999px;font-size:15px;font-weight:500;color:rgba(255,255,255,.86);white-space:nowrap}
.menu a:hover{background:rgba(255,255,255,.12);color:#fff}
.menu a.on{background:var(--surf);color:var(--blue-t);font-weight:600}
.menu a.cta{background:var(--peach);color:var(--on-peach);font-weight:600;margin-left:6px}
.menu a.cta:hover{background:#ffcb7d}
.who{display:flex;align-items:center;gap:10px}
.who .btn-s{background:transparent;border-color:rgba(255,255,255,.7);color:#fff}.who .btn-s:hover{background:rgba(255,255,255,.14)}
.who .btn-p{background:var(--peach);color:var(--on-peach)}.who .btn-p:hover{background:#ffcb7d}
.who-menu{position:relative}
.who-menu summary{list-style:none;display:flex;align-items:center;gap:10px;padding:5px 14px 5px 5px;border-radius:999px;background:rgba(255,255,255,.14);cursor:pointer;font-weight:600;font-size:15px}
.who-menu summary::-webkit-details-marker{display:none}
.who-menu summary:hover,.who-menu[open] summary{background:rgba(255,255,255,.24)}
.who-menu .caret{width:14px;height:14px;opacity:.8}
.dropdown{position:absolute;right:0;top:calc(100% + 10px);width:250px;background:var(--surf);color:var(--ink);border-radius:18px;padding:8px;box-shadow:0 16px 40px rgba(20,30,50,.22);z-index:60}
.dropdown a,.dropdown button{display:flex;align-items:center;gap:10px;width:100%;padding:11px 14px;border-radius:12px;font-weight:500;font-size:15px;background:none;border:0;cursor:pointer;text-align:left}
.dropdown a:hover,.dropdown button:hover{background:var(--blue-l);color:var(--blue-t)}
.dropdown .dhead{padding:10px 14px 8px;border-bottom:1px solid var(--line);margin-bottom:6px}
.dropdown .dhead b{display:block;font-size:15px}.dropdown .dhead span{font-size:13px;color:var(--muted);display:block;overflow:hidden;text-overflow:ellipsis}
.dropdown hr{border:0;border-top:1px solid var(--line);margin:6px 0}
.dropdown form{margin:0}
.dropdown .out{color:var(--red)}
.burger{display:none;width:44px;height:44px;border-radius:12px;border:0;background:rgba(255,255,255,.14);color:#fff;cursor:pointer;align-items:center;justify-content:center}
/* ---------- avatars ---------- */
.av{width:40px;height:40px;border-radius:50%;background:var(--peach);color:var(--on-peach);font-weight:700;font-size:14px;display:inline-flex;align-items:center;justify-content:center;flex:none;object-fit:cover;border:2px solid #fff}
.av.xs{width:26px;height:26px;font-size:10px;border-width:1.5px}.av.sm{width:38px;height:38px}.av.md{width:56px;height:56px;font-size:19px}.av.xl{width:128px;height:128px;font-size:42px;border-width:5px}
.avimg{background:var(--surf)}
/* ---------- banner (internal pages) ---------- */
.banner{position:relative;background:var(--brand);color:#fff;border-radius:0 0 56px 56px;overflow:hidden;margin-bottom:34px}
.banner::before{content:"";position:absolute;right:-90px;top:-120px;width:360px;height:360px;border-radius:50%;background:rgba(255,189,89,.9)}
.banner::after{content:"";position:absolute;right:210px;bottom:-110px;width:200px;height:200px;border-radius:50%;background:rgba(255,255,255,.09)}
.banner .in{position:relative;z-index:1;display:flex;align-items:center;gap:18px;padding-top:34px;padding-bottom:46px}
.banner .back{width:46px;height:46px;border-radius:50%;background:rgba(255,255,255,.16);display:flex;align-items:center;justify-content:center;flex:none}
.banner .back:hover{background:rgba(255,255,255,.3)}
.banner h1{font-size:38px;font-weight:650;letter-spacing:-.025em}
.banner p{margin-top:6px;color:rgba(255,255,255,.82);font-size:17px;max-width:560px}
.page{flex:1;width:100%}
.main{max-width:1200px;margin:0 auto;padding:0 28px 64px;display:flex;flex-direction:column;gap:24px}
.flash{position:fixed;top:76px;left:50%;transform:translateX(-50%);z-index:60;width:min(640px,calc(100% - 32px));margin:0;padding:14px 20px;border-radius:16px;background:var(--ok-l);color:var(--ok);font-weight:500;cursor:pointer;border:1px solid var(--ok-b);box-shadow:0 12px 32px rgba(20,30,50,.20);animation:flashout .5s ease 7s forwards}
@keyframes flashout{to{opacity:0;visibility:hidden}}
.flash.bad{background:var(--red-l);color:var(--red);border-color:var(--red-b)}
.page>.flash:first-child{margin-top:20px}
/* ---------- cards / generic ---------- */
.card{background:var(--surf);border-radius:var(--r);border:1px solid var(--line);box-shadow:0 1px 2px rgba(20,30,50,.04),0 8px 24px rgba(20,30,50,.05)}
.pad{padding:22px}.pad20{padding:26px}
.cols2{display:grid;grid-template-columns:1fr 1fr;gap:24px;align-items:start}
.col-stack{display:flex;flex-direction:column;gap:20px;min-width:0}
.grid2{display:grid;grid-template-columns:1fr 1fr;gap:16px}
.hint{font-size:13px;color:var(--muted)}
.kv{display:flex;justify-content:space-between;gap:16px;padding:11px 0;border-bottom:1px solid var(--line)}
.kv:last-child{border-bottom:0}.kv .k{color:var(--muted);font-size:14px}.kv .v{font-weight:600;text-align:right;font-size:14px;overflow-wrap:anywhere}
.tag{font-size:12.5px;font-weight:600;padding:4px 11px;border-radius:999px;background:var(--tag);color:var(--ink);white-space:nowrap}
.t-ad{background:var(--peach);color:var(--on-peach)}.t-re{background:var(--blue-l);color:var(--blue-t)}
.pill{height:26px;padding:0 11px;border-radius:999px;font-size:12.5px;font-weight:600;display:inline-flex;align-items:center;gap:6px;white-space:nowrap;flex:none}
.pill::before{content:"";width:6px;height:6px;border-radius:50%;background:currentColor}
.p-pending{background:var(--pend-l);color:var(--pend)}.p-adopted{background:var(--blue-l);color:var(--blue-t)}.p-ok,.p-avail{background:var(--ok-l);color:var(--ok)}.p-no{background:var(--red-l);color:var(--red)}
.notice{display:flex;gap:12px;align-items:flex-start;padding:16px 20px;border-radius:18px;background:var(--peach-l);border:1px solid var(--peach-b);color:var(--ink);font-size:15px}
.notice.bad{background:var(--red-l);border-color:var(--red-b);color:var(--red)}
.empty{display:flex;flex-direction:column;align-items:center;text-align:center;gap:10px;padding:48px 24px;border-radius:var(--r);background:var(--surf);border:2px dashed var(--line2)}
.empty .eic{width:64px;height:64px;border-radius:50%;background:var(--peach-l);color:var(--blue-t);display:flex;align-items:center;justify-content:center}
.empty .eic .ic{width:30px;height:30px}
.empty h3{font-size:20px}.empty p{color:var(--muted);max-width:420px}
.seg{display:inline-flex;background:var(--surf);border:1px solid var(--line);border-radius:999px;padding:5px;gap:4px;align-self:flex-start}
.seg a{padding:10px 22px;border-radius:999px;font-weight:600;font-size:15px;color:var(--muted)}
.seg a.on{background:var(--blue);color:#fff}
.seg a:not(.on):hover{background:var(--blue-l);color:var(--blue-t)}
.table{width:100%;border-collapse:collapse}
.table td{padding:12px 0;border-bottom:1px solid var(--line);vertical-align:top;font-size:15px}
.table tr:last-child td{border-bottom:0}.table td:last-child{text-align:right;font-weight:600;white-space:nowrap;padding-left:16px}
.list{margin:0;padding:0;list-style:none;display:flex;flex-direction:column;gap:10px}
.list li{position:relative;padding-left:22px;font-size:15px}
.list li::before{content:"";position:absolute;left:0;top:9px;width:8px;height:8px;border-radius:50%;background:var(--peach)}
.bar{height:9px;border-radius:5px;background:var(--line);overflow:hidden}.bar i{display:block;height:100%;border-radius:5px;background:var(--blue)}
.scorerow{display:flex;flex-direction:column;gap:6px}.scorerow .top{display:flex;justify-content:space-between;font-size:14px;position:static;background:none;color:inherit}
""";

    private static final String B = """
/* ---------- forms ---------- */
.field{display:flex;flex-direction:column;gap:7px;min-width:0}
.lbl{font-size:14px;font-weight:600}
.lbl .req{color:var(--red)}
.input{width:100%;height:52px;border-radius:16px;background:var(--surf);border:1.5px solid var(--line2);padding:0 18px;outline:none;transition:border-color .15s,box-shadow .15s}
.input:focus{border-color:var(--blue-t);box-shadow:0 0 0 4px rgba(42,87,147,.14)}
.textarea{height:auto;min-height:104px;padding:14px 18px;resize:vertical;line-height:1.5}
.input.err{border-color:var(--red);background:var(--surf)af9}
input[type=file].input{height:auto;padding:12px 16px;border-style:dashed}
select.input{appearance:none}
.fgrid{display:flex;flex-direction:column;gap:18px}
.fv-msg{font-size:13px;color:var(--red);font-weight:500;min-height:0}.fv-msg:empty{display:none}
.counter{font-size:12.5px;color:var(--muted);text-align:right}.counter.over{color:var(--red);font-weight:600}
.choice{display:flex;gap:8px;flex-wrap:wrap}
.choice label{cursor:pointer}.choice input{position:absolute;opacity:0;pointer-events:none}
.choice span{display:inline-flex;align-items:center;height:42px;padding:0 20px;border-radius:999px;border:1.5px solid var(--line2);background:var(--surf);font-weight:600;font-size:14.5px;transition:all .15s}
.choice label:hover span{border-color:var(--blue-t)}
.choice input:checked+span{background:var(--blue);border-color:var(--blue-t);color:#fff}
.choice input:focus-visible+span{outline:3px solid var(--peach);outline-offset:2px}
.opt{position:relative;display:flex;align-items:center;gap:12px;min-height:50px;padding:10px 16px;border-radius:16px;border:1.5px solid var(--line2);background:var(--surf);font-weight:500;cursor:pointer;font-size:15px}
.opt input{position:absolute;opacity:0;pointer-events:none}
.opt .box{width:22px;height:22px;border-radius:7px;border:2px solid var(--muted);flex:none;position:relative}
.opt:has(input:checked){border-color:var(--blue-t);background:var(--blue-l)}
.opt:has(input:checked) .box{background:var(--blue);border-color:var(--blue-t)}
.opt:has(input:checked) .box::after{content:"";position:absolute;left:5px;top:1px;width:6px;height:11px;border:solid #fff;border-width:0 2.5px 2.5px 0;transform:rotate(45deg)}
.opt:has(input:focus-visible){outline:3px solid var(--peach);outline-offset:2px}
.warn{padding:16px 18px;border-radius:16px;background:var(--peach-l);border:1px solid var(--peach);color:var(--warn-t);font-size:14.5px;line-height:1.55}
.formcard{padding:0;overflow:hidden}
.fsec{display:grid;grid-template-columns:260px 1fr;gap:20px 44px;padding:34px 38px;border-bottom:1px solid var(--line)}
.fhead h2,.fhead h3{font-size:19px;font-weight:650}
.fhead p,.fhead .hint{margin-top:6px;font-size:14px;color:var(--muted)}
.fnum{display:inline-flex;width:30px;height:30px;border-radius:50%;background:var(--peach);color:var(--on-peach);font-size:14px;font-weight:700;align-items:center;justify-content:center;margin-bottom:12px}
.fbody{display:flex;flex-direction:column;gap:18px;min-width:0}
.formfoot{display:flex;gap:12px;padding:24px 38px;background:var(--surf2);flex-wrap:wrap}
.picrow{display:flex;gap:24px;align-items:center;flex-wrap:wrap}
.prevbox{display:flex;gap:10px;flex-wrap:wrap}.prevbox .prev-img{width:120px;height:120px;border-radius:18px;object-fit:cover;border:3px solid var(--surf);box-shadow:0 2px 10px rgba(20,30,50,.18)}
.prevbox .av.xl{width:128px;height:128px}
.postlayout{display:grid;grid-template-columns:320px 1fr;gap:28px;align-items:start}
.tips{position:sticky;top:100px;background:var(--brand);color:#fff;border-radius:var(--r);padding:30px 28px;overflow:hidden}
.tips::after{content:"";position:absolute;right:-60px;bottom:-60px;width:180px;height:180px;border-radius:50%;background:rgba(255,189,89,.9)}
.tips h2{font-size:22px;margin-bottom:6px}.tips p{color:rgba(255,255,255,.82);font-size:14.5px}
.tips ul{list-style:none;margin:20px 0 0;padding:0;display:flex;flex-direction:column;gap:14px;position:relative;z-index:1}
.tips li{display:flex;gap:12px;font-size:14.5px}.tips li b{display:flex;width:26px;height:26px;border-radius:50%;background:var(--peach);color:var(--on-peach);align-items:center;justify-content:center;flex:none;font-size:13px}
.tips .tipfoot{margin-top:28px;padding-top:16px;border-top:1px solid rgba(255,255,255,.2);font-size:13.5px;color:rgba(255,255,255,.8);position:relative;z-index:1}
/* ---------- animal cards ---------- */
.cards{display:grid;grid-template-columns:repeat(auto-fill,minmax(270px,1fr));gap:24px}
.acard{position:relative;display:flex;flex-direction:column;overflow:hidden;transition:transform .18s,box-shadow .18s}
.acard:hover{transform:translateY(-4px);box-shadow:0 14px 34px rgba(20,30,50,.14)}
.acard .stretch{position:absolute;inset:0;z-index:1}
.acard .cimg{position:relative;aspect-ratio:4/3;background:var(--blue-l);overflow:hidden}
.acard .cimg img{width:100%;height:100%;object-fit:cover}
.acard .cimg .ph-ph{width:100%;height:100%;display:flex;align-items:center;justify-content:center;color:var(--blue-t)}
.acard .cimg .ph-ph .ic{width:56px;height:56px}
.acard .cimg .tag{position:absolute;left:14px;top:14px;box-shadow:0 2px 8px rgba(0,0,0,.12)}
.acard .cimg .pill{position:absolute;right:14px;top:14px;background:var(--surf);box-shadow:0 2px 8px rgba(0,0,0,.12)}
.acard .cimg .pill.p-pending{background:var(--pend-l)}
.acard .info{display:flex;flex-direction:column;gap:6px;padding:18px 20px 20px;flex:1}
.acard .info .h3{font-size:20px}
.acard .meta{display:flex;gap:8px;flex-wrap:wrap;margin-top:4px}
.acard .byline{position:relative;z-index:2;display:flex;align-items:center;gap:10px;margin-top:10px;padding-top:14px;border-top:1px solid var(--line);font-size:13.5px;color:var(--muted)}
.acard .byline b{color:var(--ink);font-weight:600}.acard .byline:hover b{color:var(--blue-t);text-decoration:underline}
.acard .where{display:flex;gap:6px;align-items:center;font-size:13.5px;color:var(--muted);margin-top:auto;padding-top:6px}
/* ---------- browse ---------- */
.browse{display:grid;grid-template-columns:300px 1fr;gap:28px;align-items:start}
.side{position:sticky;top:100px;padding:24px;display:flex;flex-direction:column;gap:20px}
.side h2{font-size:18px}
.side .btnrow .btn{flex:1}
.results{display:flex;flex-direction:column;gap:18px;min-width:0}
.resulthead{display:flex;justify-content:space-between;align-items:center;gap:12px}
.resulthead b{font-size:20px;font-weight:650}
.searchbox{position:relative}.searchbox .ic{position:absolute;left:16px;top:15px;color:var(--muted)}.searchbox .input{padding-left:46px}
/* ---------- animal details ---------- */
.detail{display:grid;grid-template-columns:minmax(0,1.15fr) minmax(0,1fr);gap:34px;align-items:start}
.gallery{display:flex;flex-direction:column;gap:14px}
.heroimg{border-radius:28px;overflow:hidden;background:var(--blue-l);position:relative;box-shadow:0 14px 36px rgba(20,30,50,.15)}
.heroimg .zoom{display:block;position:relative;cursor:zoom-in}
.heroimg .cover{width:100%;aspect-ratio:4/3;object-fit:cover}
.zoomhint{position:absolute;left:18px;bottom:18px;padding:8px 14px;border-radius:999px;background:rgba(20,28,45,.72);color:#fff;font-size:13px;font-weight:500}
.thumbs{display:flex;gap:12px;flex-wrap:wrap}
.thumbs a{border-radius:16px;overflow:hidden;border:3px solid var(--surf);box-shadow:0 2px 10px rgba(20,30,50,.12);display:block}
.thumbs img{width:104px;height:84px;object-fit:cover}
.thumbs a:hover{border-color:var(--peach)}
.bigph{aspect-ratio:4/3;display:flex;align-items:center;justify-content:center;background:var(--blue-l);color:var(--blue-t);border-radius:28px}
.apanel{display:flex;flex-direction:column;gap:20px;position:sticky;top:100px}
.apanel .h1{font-size:40px;letter-spacing:-.03em}
.facts{display:grid;grid-template-columns:1fr 1fr;gap:12px}
.fact{background:var(--surf);border:1px solid var(--line);border-radius:18px;padding:14px 16px}
.fact span{display:block;font-size:12px;font-weight:600;color:var(--muted);text-transform:uppercase;letter-spacing:.07em}
.fact b{display:block;font-size:16px;margin-top:3px;overflow-wrap:anywhere}
.about{display:grid;grid-template-columns:repeat(2,1fr);gap:20px}
.aboutcard{padding:24px 26px;display:flex;flex-direction:column;gap:8px}
.aboutcard h3{font-size:17px;display:flex;align-items:center;gap:10px}
.aboutcard h3::before{content:"";width:10px;height:10px;border-radius:50%;background:var(--peach)}
.aboutcard p{color:var(--ink2);overflow-wrap:anywhere}
.poster{padding:20px 22px}
.posterlink{display:flex;align-items:center;gap:14px;padding:4px 0 14px;margin-bottom:6px;border-bottom:1px solid var(--line)}
.posterlink span{display:flex;flex-direction:column}.posterlink b{font-size:18px;font-weight:600}.posterlink small{color:var(--blue-t);font-size:13.5px;font-weight:600}
.posterlink:hover b{color:var(--blue-t)}
/* ---------- lightbox (works with :target and with JavaScript) ---------- */
body.lb-lock{overflow:hidden}
.lb{display:none;position:fixed;inset:0;z-index:1000;align-items:center;justify-content:center;background:rgba(10,14,22,.9);padding:60px 24px}
.lb:target,.lb.is-open{display:flex}
.lb-bg{position:absolute;inset:0;cursor:zoom-out}
.lb img{position:relative;z-index:1;width:min(94vw,1200px);height:84vh;object-fit:contain;border-radius:14px}
.lb-x{position:absolute;z-index:3;top:18px;right:22px;display:flex;align-items:center;gap:8px;height:46px;padding:0 20px 0 16px;border-radius:999px;background:var(--surf);color:#1c2230;font-size:20px;font-weight:700;box-shadow:0 4px 18px rgba(0,0,0,.35)}
.lb-x span{font-size:15px;font-weight:600}.lb-x:hover{background:var(--peach)}
.lb-nav{position:absolute;z-index:3;top:50%;transform:translateY(-50%);width:54px;height:54px;border-radius:50%;background:rgba(255,255,255,.94);color:#1c2230;display:flex;align-items:center;justify-content:center;font-size:36px;line-height:1;padding-bottom:5px}
.lb-nav:hover{background:var(--peach)}.lb-prev{left:20px}.lb-next{right:20px}
.lb-count{position:absolute;z-index:3;bottom:22px;left:50%;transform:translateX(-50%);color:#fff;font-size:14px;background:rgba(255,255,255,.16);padding:6px 16px;border-radius:999px}
""";

    private static final String C = """
/* ---------- home ---------- */
.hero{position:relative;background:var(--brand);color:#fff;border-radius:0 0 64px 64px;overflow:hidden}
.hero::before{content:"";position:absolute;left:-140px;bottom:-180px;width:420px;height:420px;border-radius:50%;background:rgba(255,255,255,.07)}
.hero .in{position:relative;display:grid;grid-template-columns:1.05fr .95fr;gap:40px;align-items:center;padding-top:56px;padding-bottom:112px}
.hero .eyebrow{display:inline-flex;align-self:flex-start;padding:8px 16px;border-radius:999px;background:rgba(255,255,255,.14);font-size:14px;font-weight:600}
.hero h1{font-size:62px;line-height:1.04;font-weight:700;letter-spacing:-.035em}
.hero h1 em{font-style:normal;color:var(--peach)}
.hero p{font-size:19px;color:rgba(255,255,255,.86);max-width:520px}
.hero .ctas{display:flex;gap:14px;flex-wrap:wrap}
.hero .btn-s{background:transparent;border-color:#fff;color:#fff}.hero .btn-s:hover{background:rgba(255,255,255,.14)}
.hero .btn-p{background:var(--peach);color:var(--on-peach)}.hero .btn-p:hover{background:#ffcb7d}
.herostats{display:flex;gap:34px;margin-top:6px}
.herostats b{display:block;font-size:34px;font-weight:700;color:var(--peach)}.herostats span{font-size:14px;color:rgba(255,255,255,.8)}
.herovis{position:relative;display:flex;justify-content:center;align-items:center;min-height:480px}
.herovis .blob{position:absolute;width:470px;height:470px;border-radius:50%;background:var(--peach);right:10px;top:10px}
.herovis .ring{position:absolute;width:520px;height:520px;border-radius:50%;border:3px dashed rgba(255,255,255,.35);right:-15px;top:-15px}
.herovis .photo{position:relative;width:410px;height:410px;border-radius:50%;overflow:hidden;border:8px solid var(--surf);box-shadow:0 20px 50px rgba(0,0,0,.25);background:var(--blue-l);display:flex;align-items:center;justify-content:center;color:var(--blue-t);margin-left:auto;margin-right:40px}
.herovis .photo img{width:100%;height:100%;object-fit:cover}
.herovis .photo .ic{width:110px;height:110px}
.floatcard{position:absolute;display:flex;align-items:center;gap:12px;background:var(--surf);color:var(--ink);border-radius:18px;padding:12px 18px;box-shadow:0 12px 30px rgba(0,0,0,.2);font-weight:600;font-size:15px}
.floatcard small{display:block;font-weight:500;color:var(--muted);font-size:12.5px}
.floatcard .ok{width:34px;height:34px;border-radius:50%;background:var(--ok-l);color:var(--ok);display:flex;align-items:center;justify-content:center}
.floatcard.a{left:0;bottom:60px}.floatcard.b{right:0;top:40px}
.floatcard.b .ok{background:var(--peach-l);color:var(--blue-t)}
.cats{position:relative;z-index:2;display:grid;grid-template-columns:repeat(4,1fr);gap:18px;margin-top:-62px}
.cat{display:flex;align-items:center;gap:16px;background:var(--surf);border-radius:22px;padding:20px 22px;box-shadow:0 12px 30px rgba(20,30,50,.12);border:1px solid var(--line);transition:transform .18s}
.cat:hover{transform:translateY(-4px)}
.cat .ci{width:54px;height:54px;border-radius:16px;background:var(--peach-l);color:var(--blue-t);display:flex;align-items:center;justify-content:center;flex:none}
.cat:nth-child(even) .ci{background:var(--blue-l)}
.cat b{display:block;font-size:17px}.cat span{font-size:13.5px;color:var(--muted)}
.sec{display:flex;flex-direction:column;gap:22px}
.sech{display:flex;justify-content:space-between;align-items:flex-end;gap:16px}
.sech h2{font-size:32px;letter-spacing:-.025em}
.sech .kicker{display:block;font-size:13px;font-weight:700;text-transform:uppercase;letter-spacing:.1em;color:var(--blue-t);margin-bottom:6px}
.bento{display:grid;grid-template-columns:repeat(3,1fr);gap:24px}
.bento .acard:first-child{grid-row:span 2}
.bento .acard:first-child .cimg{aspect-ratio:auto;flex:1;min-height:320px}
.timeline{display:grid;grid-template-columns:repeat(4,1fr);gap:22px;position:relative}
.timeline::before{content:"";position:absolute;left:8%;right:8%;top:30px;border-top:3px dashed var(--line2)}
.tstep{position:relative;display:flex;flex-direction:column;align-items:center;text-align:center;gap:8px;padding:0 6px}
.tstep .num{width:60px;height:60px;border-radius:50%;background:var(--peach);color:var(--on-peach);font-size:24px;font-weight:700;display:flex;align-items:center;justify-content:center;border:6px solid var(--bg)}
.tstep b{font-size:18px}.tstep span{font-size:14.5px;color:var(--muted)}
.own{color:var(--on-peach);display:grid;grid-template-columns:1.4fr 1fr;gap:30px;align-items:center;background:var(--peach);border-radius:40px;padding:48px 56px;position:relative;overflow:hidden}
.own::after{content:"";position:absolute;right:-70px;top:-70px;width:260px;height:260px;border-radius:50%;background:rgba(255,255,255,.35)}
.own h2{font-size:34px;margin-bottom:10px}.own p{font-size:17px;max-width:540px}
.own .btn{justify-self:end;position:relative;z-index:1;background:var(--blue);color:#fff}.own .btn:hover{background:var(--blue-h)}
.quick{display:flex;gap:12px;flex-wrap:wrap}
.quick a{display:flex;align-items:center;gap:10px;background:var(--surf);border:1px solid var(--line);border-radius:999px;padding:10px 20px 10px 12px;font-weight:600;font-size:15px}
.quick a .ci{width:34px;height:34px;border-radius:50%;background:var(--blue-l);color:var(--blue-t);display:flex;align-items:center;justify-content:center}
.quick a:hover{border-color:var(--blue-t);color:var(--blue-t)}
/* ---------- footer ---------- */
.foot{background:var(--foot);color:rgba(255,255,255,.85);margin-top:auto;border-radius:48px 48px 0 0}
.foot .in{display:grid;grid-template-columns:1.4fr 1fr 1fr;gap:40px;padding-top:48px;padding-bottom:40px}
.foot .logo{color:#fff}
.foot .tagline{margin-top:14px;font-size:14.5px;max-width:300px;color:rgba(255,255,255,.72)}
.foot h4{font-size:13px;text-transform:uppercase;letter-spacing:.1em;color:var(--peach);margin-bottom:14px}
.foot .links{display:flex;flex-direction:column;gap:10px;font-size:15px}.foot .links a:hover{color:var(--peach)}
.foot .copy{border-top:1px solid rgba(255,255,255,.14);text-align:center;padding:18px;font-size:13px;color:rgba(255,255,255,.6)}
/* ---------- auth ---------- */
.authbg2{min-height:100vh;display:flex;align-items:center;justify-content:center;padding:40px 32px;background:linear-gradient(160deg,var(--g1) 0%,var(--g2) 100%)}
.authsplit{display:grid;grid-template-columns:minmax(400px,.9fr) 1fr;width:100%;max-width:1080px;min-height:min(660px,calc(100vh - 80px));padding:16px;background:var(--surf);border:1px solid var(--line);border-radius:36px;box-shadow:0 30px 80px rgba(20,30,50,.20)}
.authsplit.wide{max-width:1120px;min-height:0}
.authleft{position:relative;background:var(--brand);color:#fff;padding:44px 44px 40px;border-radius:26px;display:flex;flex-direction:column;overflow:hidden}
.authleft::before{content:"";position:absolute;right:-110px;top:-110px;width:240px;height:240px;border-radius:50%;background:var(--peach)}
.authleft::after{content:"";position:absolute;left:-120px;bottom:-170px;width:300px;height:300px;border-radius:50%;background:rgba(255,255,255,.08)}
.authleft>*{position:relative;z-index:1}
.authleft .logo{color:#fff}
.authleft h2{font-size:42px;line-height:1.08;letter-spacing:-.035em;margin-top:44px}
.authleft .tg{margin-top:12px;font-size:16.5px;line-height:1.45;color:rgba(255,255,255,.82);max-width:320px}
.authleft ul{list-style:none;margin:34px 0 28px;padding:0;display:flex;flex-direction:column;gap:16px}
.authleft li{position:relative;padding-left:36px;font-size:15.5px;color:rgba(255,255,255,.94)}
.authleft li::before{content:"";position:absolute;left:0;top:1px;width:22px;height:22px;border-radius:50%;background:var(--peach)}
.authleft li::after{content:"";position:absolute;left:7px;top:5px;width:5px;height:9px;border:solid var(--on-peach);border-width:0 2px 2px 0;transform:rotate(45deg)}
.authleft .btn{background:transparent;border-color:#fff;color:#fff;align-self:flex-start;margin-top:auto}.authleft .btn:hover{background:rgba(255,255,255,.14)}
.authright{padding:44px clamp(32px,6vw,72px);display:flex;flex-direction:column;justify-content:center;gap:24px}
.authright>*{width:100%;max-width:440px;margin-left:auto;margin-right:auto}
.authright .h2{font-size:38px;line-height:1.1;letter-spacing:-.03em}
.authright form{display:flex;flex-direction:column;gap:20px}
.authright form>.btn{height:54px;margin-top:6px;font-size:16px}
.authright .alt{text-align:center;font-size:15px;color:var(--muted)}
.authright .flash{position:static;transform:none;width:auto;margin:0 0 4px;box-shadow:none;animation:none}
.authright .fgrid{gap:18px}
.authright .input{height:54px;font-size:15.5px}
.listfilter{padding:22px 24px;display:grid;grid-template-columns:2fr 1.3fr 1fr auto;gap:18px 20px;align-items:end;margin-bottom:6px}
.listfilter .field{display:flex;flex-direction:column;gap:8px;min-width:0}
.listfilter .lbl{margin:0;line-height:18px;height:18px;display:block}
.listfilter .choice{margin:0;min-height:42px;align-items:center}
.listfilter .input{height:42px;margin:0}
.listfilter .btn{align-self:end}
.listfilter .chips,.listfilter .seg{flex-wrap:wrap}
@media(max-width:900px){.listfilter{grid-template-columns:1fr}}
/* ---------- applications ---------- */
.approws{display:flex;flex-direction:column;gap:14px}
.approw{position:relative;display:grid;grid-template-columns:8px 1.4fr 1fr auto 24px;gap:20px;align-items:center;background:var(--surf);border:1px solid var(--line);border-radius:20px;padding:0 24px 0 0;overflow:hidden;min-height:92px;transition:transform .15s,box-shadow .15s}
.approw:hover{transform:translateX(4px);box-shadow:0 10px 26px rgba(20,30,50,.1)}
.approw .stripe{align-self:stretch;background:var(--peach)}
.approw.s-ok .stripe{background:#3fa468}.approw.s-no .stripe{background:#d0675a}
.approw .t{padding:16px 0}.approw .t b{display:block;font-size:18px}.approw .t span{font-size:14px;color:var(--muted)}
.approw .sc{font-size:14px;color:var(--muted)}.approw .sc b{display:block;color:var(--ink);font-size:15px}
.approw .chev{color:var(--muted)}
.statbar{display:grid;grid-template-columns:repeat(3,1fr);gap:16px}
.stat{background:var(--surf);border:1px solid var(--line);border-radius:20px;padding:18px 22px}
.stat b{display:block;font-size:30px;font-weight:700;color:var(--blue-t)}.stat span{font-size:13.5px;color:var(--muted)}
.reviewhead{display:flex;align-items:center;gap:22px;padding:20px 24px}
.reviewhead .rimg{width:92px;height:92px;border-radius:20px;overflow:hidden;background:var(--blue-l);flex:none;display:flex;align-items:center;justify-content:center;color:var(--blue-t)}
.reviewhead .rimg img{width:100%;height:100%;object-fit:cover}
.person{display:flex;gap:16px;align-items:center;padding-bottom:12px;margin-bottom:6px;border-bottom:1px solid var(--line)}
.person .h4 a:hover{color:var(--blue-t);text-decoration:underline}
.ring{--p:0;width:132px;height:132px;border-radius:50%;background:conic-gradient(var(--blue) calc(var(--p)*1%),var(--line) 0);display:flex;align-items:center;justify-content:center;flex:none}
.ring i{display:flex;flex-direction:column;align-items:center;justify-content:center;width:100px;height:100px;border-radius:50%;background:var(--surf);font-style:normal}
.ring b{font-size:30px;line-height:1}.ring span{font-size:12.5px;color:var(--muted)}
.scorehead{display:flex;align-items:center;gap:24px}
.actionbar{position:sticky;bottom:16px;z-index:5;display:flex;gap:14px;align-items:center;justify-content:space-between;background:var(--surf);border:1px solid var(--line);border-radius:22px;padding:16px 22px;box-shadow:0 12px 34px rgba(20,30,50,.18)}
.qa{display:flex;flex-direction:column}.qa>div{padding:13px 0;border-bottom:1px solid var(--line)}.qa>div:last-child{border-bottom:0}
.qa dt{font-size:12.5px;font-weight:600;color:var(--muted);text-transform:uppercase;letter-spacing:.06em}.qa dd{margin:3px 0 0;font-weight:500;overflow-wrap:anywhere}
.applylayout{display:grid;grid-template-columns:340px 1fr;gap:28px;align-items:start}
.applylayout .acard{position:sticky;top:100px}
/* ---------- assessment ---------- */
.qcard{padding:0;overflow:hidden}
.qcard .qh{display:flex;align-items:center;gap:16px;padding:20px 28px;background:var(--brand);color:#fff}
.qcard .qh .qn{width:42px;height:42px;border-radius:50%;background:var(--peach);color:var(--on-peach);font-weight:700;font-size:18px;display:flex;align-items:center;justify-content:center;flex:none}
.qcard .qh h2{font-size:21px;color:#fff}
.qcard .qb{padding:10px 28px 24px;display:flex;flex-direction:column}
.q{display:flex;flex-direction:column;gap:12px;padding:20px 0;border-bottom:1px solid var(--line)}.q:last-child{border-bottom:0}
.qt{font-weight:600;line-height:1.4}
.scale{display:grid;grid-template-columns:repeat(5,1fr);gap:10px;max-width:480px}
.rc{position:relative;height:46px;border-radius:14px;border:1.5px solid var(--line2);background:var(--surf);display:flex;align-items:center;justify-content:center;font-weight:700;cursor:pointer;transition:all .15s}
.rc:hover{border-color:var(--blue-t)}
.rc input{position:absolute;opacity:0;pointer-events:none}
.rc:has(input:checked){background:var(--blue);border-color:var(--blue-t);color:#fff}
.rc:has(input:focus-visible){outline:3px solid var(--peach);outline-offset:2px}
.legend{display:flex;justify-content:space-between;max-width:480px;font-size:12px;color:var(--muted)}
.resultcard{display:grid;grid-template-columns:auto 1fr;gap:34px;align-items:center}
.resultcard .bars{display:flex;flex-direction:column;gap:16px}
/* ---------- guide ---------- */
.coststats{display:grid;grid-template-columns:repeat(3,1fr);gap:18px}
.cstat{border-radius:24px;padding:26px 28px;background:var(--surf);border:1px solid var(--line)}
.cstat.hi{background:var(--blue);color:#fff;border-color:var(--blue-t)}
.cstat span{font-size:13px;font-weight:600;text-transform:uppercase;letter-spacing:.08em;opacity:.75}
.cstat b{display:block;font-size:26px;margin-top:8px;letter-spacing:-.02em}
.cstat.hi b{color:var(--peach)}
.yearsform{display:flex;gap:10px;align-items:center;flex-wrap:wrap}.yearsform .input{width:110px;height:44px}
.intro{font-size:17px;max-width:820px;color:var(--ink2)}
.cards2{display:block;columns:2;column-gap:22px}.cards2>*{break-inside:avoid;margin-bottom:22px;display:block}.cards2>.hint{margin:-10px 0 22px;padding:0 6px}
details.fold{background:var(--surf);border:1px solid var(--line);border-radius:22px;overflow:hidden}
details.fold>summary{list-style:none;display:flex;justify-content:space-between;align-items:center;padding:20px 26px;cursor:pointer;font-size:18px;font-weight:600}
details.fold>summary::-webkit-details-marker{display:none}
details.fold>summary::after{content:"+";width:30px;height:30px;border-radius:50%;background:var(--peach-l);color:var(--blue-t);display:flex;align-items:center;justify-content:center;font-size:20px;font-weight:600;flex:none}
details.fold[open]>summary::after{content:"\\2212"}
details.fold>.fb{padding:0 26px 24px}
details.fold>summary:hover{background:var(--surf2)}
.toolbar{display:flex;justify-content:space-between;align-items:center;gap:14px;flex-wrap:wrap}
.js [data-toggle-all]{display:inline-flex}[data-toggle-all]{display:none}
/* ---------- profile ---------- */
.pcover{position:relative;border-radius:30px;overflow:hidden;background:var(--surf);border:1px solid var(--line);box-shadow:0 8px 24px rgba(20,30,50,.06)}
.pcover .cv{height:170px;background:var(--brand);position:relative;overflow:hidden}
.pcover .cv::before{content:"";position:absolute;right:-60px;top:-90px;width:300px;height:300px;border-radius:50%;background:var(--peach)}
.pcover .cv::after{content:"";position:absolute;left:30%;bottom:-120px;width:240px;height:240px;border-radius:50%;background:rgba(255,255,255,.1)}
.pcover .pb{display:flex;gap:28px;padding:0 36px 32px;align-items:flex-start;margin-top:-64px;position:relative}
.pcover .ph-main{padding-top:72px;display:flex;flex-direction:column;gap:10px;min-width:0;flex:1}
.pcover .h2{font-size:32px}
.bio{white-space:pre-line;overflow-wrap:anywhere;font-size:16.5px;line-height:1.6;max-width:720px;color:var(--ink2)}
.chips{display:flex;flex-wrap:wrap;gap:10px}
.chipx{display:inline-flex;gap:8px;align-items:center;padding:8px 16px;border-radius:999px;background:var(--blue-l);color:var(--blue-t);font-size:14px}
.chipx b{font-weight:700}a.chipx:hover{background:var(--blue);color:#fff}
.infogrid{display:grid;grid-template-columns:1fr 1fr 1fr;gap:20px;align-items:start}
.qgrid{display:grid;grid-template-columns:1fr;gap:12px}
.tile{display:flex;align-items:center;gap:14px;background:var(--surf);border:1px solid var(--line);border-radius:18px;padding:16px 18px}
.tile .ic{width:40px;height:40px;padding:9px;border-radius:12px;background:var(--peach-l);color:var(--blue-t)}
.tile b{display:block}.tile .sub{font-size:13px;color:var(--muted)}
.tile:hover{border-color:var(--blue-t)}
/* ---------- confirm / error ---------- */
.confirm{max-width:520px;margin:20px auto 0;background:var(--surf);border:1px solid var(--line);border-radius:30px;padding:44px 40px;text-align:center;display:flex;flex-direction:column;gap:14px;box-shadow:0 18px 44px rgba(20,30,50,.1)}
.confirm::before{content:"!";align-self:center;width:68px;height:68px;border-radius:50%;background:var(--peach);color:var(--on-peach);font-size:34px;font-weight:700;display:flex;align-items:center;justify-content:center;margin-bottom:6px}
.confirm .h2{font-size:28px}
.confirm form{margin-top:10px}
/* ---------- responsive ---------- */
@media(max-width:1020px){
.hero .in{grid-template-columns:1fr;padding-bottom:90px}.hero h1{font-size:46px}.herovis{min-height:380px}.herovis .blob{width:340px;height:340px;right:auto;left:50%;transform:translateX(-50%)}.herovis .ring{display:none}.herovis .photo{width:300px;height:300px;margin:0}
.cats{grid-template-columns:1fr 1fr}.bento{grid-template-columns:1fr 1fr}.bento .acard:first-child{grid-row:auto}.timeline{grid-template-columns:1fr 1fr;row-gap:30px}.timeline::before{display:none}
.own{grid-template-columns:1fr;padding:36px}.own .btn{justify-self:start}
.browse,.detail,.postlayout,.applylayout,.cols2,.infogrid{grid-template-columns:1fr}.cards2{columns:1}
.side,.apanel,.tips,.applylayout .acard{position:static}
.fsec{grid-template-columns:1fr;padding:26px 22px}.formfoot{padding:20px 22px}
.about,.coststats,.statbar{grid-template-columns:1fr}
.authsplit,.authsplit.wide{grid-template-columns:1fr;min-height:0;border-radius:28px;padding:10px}.authbg2{padding:20px 14px}.authleft{padding:26px 26px 24px;gap:14px;border-radius:20px}.authleft h2{margin-top:6px}.authleft::before{width:120px;height:120px;right:-50px;top:-55px}.authleft::after{display:none}.authleft .tg{font-size:15px}.authleft .btn{margin-top:4px}.authleft ul,.authleft .grow{display:none}.authleft h2{font-size:28px}.authleft .btn{margin-top:4px}.authright{padding:30px 24px}.authright .h2{font-size:26px}
.foot .in{grid-template-columns:1fr}
.approw{grid-template-columns:8px 1fr auto;gap:12px;padding-right:16px}.approw .sc,.approw .chev{display:none}
.resultcard,.scorehead{grid-template-columns:1fr;flex-direction:column;align-items:flex-start}
}
@media(max-width:900px){
.js .burger{display:flex;margin-left:auto}
.js .menu{display:none;position:absolute;left:0;right:0;top:76px;background:var(--brand);flex-direction:column;align-items:stretch;padding:12px 20px 20px;gap:4px}
.js .menu.open{display:flex}
.top .in{gap:12px}.menu{overflow-x:auto}
.who-menu summary span{display:none}
}
@media(max-width:620px){
.in,.main{padding-left:18px;padding-right:18px}.banner h1{font-size:28px}.banner{border-radius:0 0 36px 36px}.banner::before{width:170px;height:170px;right:-70px;top:-80px}.banner::after{display:none}.banner p{font-size:15px}.hero h1{font-size:36px}.cats,.bento,.timeline,.grid2,.facts{grid-template-columns:1fr}.cards{grid-template-columns:1fr}
.pcover .pb{flex-direction:column;padding:0 22px 26px}.pcover .ph-main{padding-top:0}.sech h2{font-size:26px}.btn{height:46px}
.actionbar{flex-direction:column;align-items:stretch}
}

/* ---------- theme toggle (shown only when JavaScript is on) ---------- */
.themebtn{display:none;position:relative;flex:none;width:64px;height:34px;padding:0;border-radius:999px;border:1.5px solid var(--line2);background:var(--surf2);cursor:pointer;transition:background .2s,border-color .2s}
.th-on .themebtn{display:inline-block}
.themebtn .tk{position:absolute;top:3px;left:3px;width:25px;height:25px;border-radius:50%;background:var(--peach);box-shadow:0 1px 4px rgba(0,0,0,.25);transition:transform .22s cubic-bezier(.4,.1,.2,1)}
.themebtn .ic{position:absolute;top:7px;width:16px;height:16px;stroke-width:2;transition:color .2s}
.themebtn .ts{left:8px;color:#1c2230}.themebtn .tm{right:8px;color:var(--muted)}
:root[data-theme="dark"] .themebtn .tk{transform:translateX(30px)}
:root[data-theme="dark"] .themebtn .ts{color:var(--muted)}:root[data-theme="dark"] .themebtn .tm{color:#1c2230}
.themebtn:focus-visible{outline:3px solid var(--peach);outline-offset:2px}
.top .themebtn{background:rgba(255,255,255,.14);border-color:rgba(255,255,255,.35)}
.top .themebtn .tm{color:rgba(255,255,255,.8)}:root[data-theme="dark"] .top .themebtn .ts{color:rgba(255,255,255,.8)}:root[data-theme="dark"] .top .themebtn .tm{color:#1c2230}
.themefloat{position:fixed;top:18px;right:22px;z-index:30}
input::placeholder,textarea::placeholder{color:var(--muted);opacity:.75}
:root[data-theme="dark"] .acard .cimg,:root[data-theme="dark"] .heroimg{background:var(--blue-l)}
:root[data-theme="dark"] .card,:root[data-theme="dark"] .acard,:root[data-theme="dark"] .authsplit{box-shadow:0 1px 2px rgba(0,0,0,.3),0 10px 28px rgba(0,0,0,.28)}
:root[data-theme="dark"] .authsplit{border-color:var(--line)}
:root[data-theme="dark"] .banner,:root[data-theme="dark"] .hero{box-shadow:0 12px 30px rgba(0,0,0,.25)}
@media(max-width:620px){.themefloat{top:10px;right:12px}.who{gap:6px}.who .themebtn{width:54px;height:32px}.who .themebtn .tk{width:23px;height:23px}:root[data-theme="dark"] .themebtn .tk{transform:translateX(22px)}}
.logo{white-space:nowrap}
.main>.acard{max-width:380px;margin:0 0 18px}
@media(max-width:620px){.top .in{gap:8px}.top .logo{font-size:17px;gap:6px}.logo .mark{width:40px;height:34px}.who-menu summary{padding:4px}.who-menu summary>svg{display:none}.js .burger{width:40px;height:40px}.who .btn{padding:0 12px;height:38px;font-size:14px}}
@media(max-width:370px){.top .logo{font-size:0;gap:0}.who .themebtn{width:48px}:root[data-theme="dark"] .themebtn .tk{transform:translateX(16px)}.themebtn .ts{left:6px}.themebtn .tm{right:6px}}

@media(max-width:620px){.flash{top:68px}}
""";

    private static final String LOGO = """
.logo .mark{width:50px;height:40px;border-radius:0;background:url(data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAALAAAACMCAYAAADcDyOIAABFVUlEQVR42u29eZRc93Ue+H3396p6RW8AGgsJAgRBEmxwEQmSIilaDS226chOxskp2rGcSMpCnSTO8cnMcTL5Zwqdf+YkzjKyI+eQiSMrx7GP2TMZ29HIsmWbaMmSSIpNiiDRJEgQCxdsDaCB3qvq/e43f7xX1YW9QZEUINbl6QOiC1396r377vvuvd/9LtCylrWsZS1rWcta1rKWtaxlLWtZy1rWspa1rGVXpfES3+clXm/ZMk9ky96v810uZ+d8YhsBoNT04mj+99GhPcLITgFU65S1rGUta9kP/6RT/rVcE1F6MqBcttaT8uKWtE7B+w7RlH3VfbBsd/5kd0ehO/QsJMUuGgtKUsaqxwAuAHG2ujaZ2/ebrGAU8QJwrwUrWhj4g7CyoQyUJrZxdLSk7Y89EWrz00VWuvtqqF1HcjMMa93ZLXgAUaHzNIxHGHBorlA7eOir/+x09lZlG94FGxucEEZHveXELQf+wG3o7/+7gcJC2w21NG4DbavIzRRWA+gWFABVBU4bcFTgG4J2A5XXFtpn3jz01ZHF8+BFK8FrOfD7iHcB7CQw4gAw8MiXetb0hdvo/rDIT0DYSqIXQEFQIfsROYyR4DykkxD2mPhdFvRUsfvBV8efuLe2hI1HDaMlbzlxy4HfB8cF6o615ZEvtRU6w1oV4q0U7wfxMMD7LRT6SUIxNiFbARZAAooR7n7MwOdl+KZTT6ep7yvi1JmJ0ZHqOZH4Q42LQ8vv3gsTUdpmw6sn7bbbXin09n7c+h9+pNMK6WYG7gD5GRCfInA7aX2s53aqp3k6J+czAN4FoV/AaoOvJFQw66m2DX1qbnriz1JA3P7YE8mRn90ujI2pFYFb9sOcv4YDDQ+X2ycHV/cpYCNjvBfkp2C4F+AGMkCKklDLvFRsvgD5mzhAIxByaDEt4DANL8LxHSL5Vvv80dfHvzYy33wcpdKTBgCjHzJo0YrAP1TUnTCUSoaxMa9/d+2dP78yFnCHyE8K/DTA+wy21kKBkAMAKRkJI0g0feX/YwQNrMdpGcABo10n+RpRNRU6Z9be/cnpY7u/WQOA7dsfL0xtXizOLnaEB7dN+MTEqFp14JZdLviquU575y//elfNsWqmprsIPgjpIZC3kVgNEO5plLsTSDJfvcwD0V0CI4EIs3YmhZWo+XZAC9FUiLX2nlv/3m++1p0UJ8ef+GI63F1WR8eGgBWzLQjRsuUka3nyVC7b1v2r+pGmtyCGu0k8BPB2gtcL6jULCSRIDki6uPNeMMoLAmiBIKHsfU4DeIPQ9wl9N8KeWWg/8eahr44slkpPhjqn4sNSpWg58JWbZTgVGCo9WYz2zvrgttWDPmrO+0C7XcJqQgUZRCFAJKgcIbwriwBSAAmIIKFK4BCgF1wYk/FZzM/v3fvH/2LmEt3AFgZuYd5t4YFtD7SF+x5M1m7/Ox3JwvxGGR8i+WkIOwgOkVhFmgEisngbQNoP4bxLNEsBgJxgIqiH4DoSa0zotLa22fU3/eT0sb1/WkW5TIyNCaVSQKkEjI21krgPq9OWStvCxMSTGeadGFXPtgfbwYGBUIs3G/2joj5J4EGStwDsISEI1czlyLyacDnn1TJ4wvXIXwEomhVpSZek1SB7DEjSwMLqrT9pq2ZXxBO7/2QBExPNJbYfS55xy4EvEfWGywhvT/e033jrX4Q1D/8tFm/fXgyxb5Bu28z1CYCfBHUvgetp1kEJOVEhkChQzKPvJWFuM+9XuYvxok8BImRQwpjD6QKgAUjXkbyOFjoNlq686WdmTrz6JwsAgFIplLbt5MQ2EBMTLQz8IWGQAQCGh59K3unYHYor0q5YKF7HVHcTvI/QdgGbSazMA4FTTB0yZCWycNkEDWRWLmPuvcqbGvlrlz68KAgEQQtBckiaIrBb5NMm+6vgyZ4Ufe9MjD5abUGID9PExOA/MZSGiLExHfr8JqxI27qLteRmAz8B4G8S3AHyBpKdEJO8pUtkkTer417WeREBOiADLa9pCBBchChwqWLBunejqYqReX9WN85uArID8JUA1gJY6agVarWFmRu7/saZI0e+5s1YHhNPAhhpReAfZ9v+2OOF02dm1gYv3pwA94scBvFwSNq7oRQxplUCktwI1uu7l8azUjNMEAAXGAGBYkIzAy0vu0XlrtzUd8Y5BHcJoEtyGhPSKHcBehOO5wT+eUI8e2YuHLhx9tjM2NhI2orAP6YVhnrUBYDtP1vuXPSwmR4eDuRPifwkhW0k+xo+KgVAIe+cMQe0vsSyOQcGCC4gklTO+FkEOAngCMATIGqQuhmSrGsnpQBTEJ4VIEhS51Q0WE8XDaz/YaSrQ4ZeGgcE9CYJOd3XXevc+snF6dKDjrExoFQKmNhzTUfiD3sEvmCN9I7P/J/96uzeGqH7aHwY0l0ANwJoA5ECSgUmWYXh7GiYRVOAUHP1IQuftPxRD7inixAOiHzZqEOCRcA3QNxG8EYQKwhQLgdZE5wQjdTFqxpZoyTWR5cIRgemAL0J8Hk4nzX6+GxHPNQgy1/jrDZ+2PFuPjHhwKM2PPyPObXhlYFaFXeS8SchPQzyZkl9ZqEAOQTVH+u8QAGMS9SyupNlj3gIgllCM7jXIsDX5Po24E8FxFdo7XL4JkXcQ+JBEHcBWpPBCdUg1Z0/5DDiUiU51g9B8hqAGoRTBrws4M+9kHxnIel4ddPBg7PYsQOVicnC00N7ahjZGa+17h1bDLKlqJu2r1jPREMCHyI0DOg2WtIuOeAZKAXZ7EBCztBBlrjxfEdiHV3AqRTSKZL7JY1L/leint679Z+9WUYZXz+4enB20W6mqvcDfEjknQBuMCbF7Fbw/H0dl68tZzeaKDdakqFoTQL6vmDfEfV9i9UDherAib7TWBwb+8Litdi9Sz58WPdRa6gxjD4aAWDLZ7/Uo6ptJf0hSR8H7XYI62nW3rieVN1BeX7/4ezAl//ds7+7gYGSR4CHBH6PwNMyvVwM9mZasRPDu56yXdiFzk3bTlcKr+z1FGckvg3pbcF2SPEWmrWLAp0C6YAu0yDJ6nMELavOyUH0CLhH0CoKN5DJcxWbfX5ysHoQwCIk4tH8/FwjXIoPNQYeKpWL1fS6wSSZv43gx2jhY4LuIW2AIKQ05uD13OxfDbig3IsbkIICYRk5MkCKkLRAYD+gZwT8Gd3Ggcmj1bWnatftvodHe2MBOIm1/YO1d3qmdd10D6crswNV+e2u5BNAfIDELQ6sCkyKgLJ0Ua7ch3lJSCFEABUQiaAEYI3km4j+EsDvkrVnugrhpWf/+69Ot6oQV3OVoan2uX37451pf2FzMH+Yxp8B+VOEDZFcmphAnbPbiLzNDrtUiq1TeQWBVoNEApZVDjQDx4SIP4PsT1SrPTN44tTh574+snjq2WfjoUN/FD955y+na5L+2td/77PpqWcfSA+9+Efp0b91/1zv6Y7jBU/eEf2EgaDYDaiXpAGSyBoluwzDLSMSEQFgQpjRLJHUA3INoNUAiynt9KrbPnP6xMTXqyiXDWO70FSZaUXgqwXrbn/s8UKcWuyrItwqaDuoh2l2N4CbaAnkUfCYAgi5Y/CcaNYccc9+LW/uKsvj5lw6QdqrkJ51+FOs2u5X//Cfnjx7OPPRc8bkywacLSt12y/9x40W8XFJw6LfS9mNCNZDWHZIHi+EYS5ccBFSkAajAYRiOkfiJYnfRNT32uT7pqImD/1Rc5Xi6tWl4I+1LkMp0x/D6KM+jKfC5PCedq1M14UQbndqWOB9IG4G2G+hmbfrdSESLot4k1EgHGYJCbjHRYKvSPq+gO9E4EVb7Ny/94//wcy7+iilJ8OdbUdvqFbCEEO8n8JPCPhokrR3uiI8raUgSDX60peGFPUWNgl5KgCzDr5lwkuSvivq2YHFrj3frR9v6clQwihGh4aEkRFdTU7MH0u4cF7yUbbbf+761bFY2USLd4F2P4AHRNxkFtqziOlRUsbfXR7pvOHIdb5OVmLzaQGvA/w2pG8lBT330pZThzGSjdgjJ51fJkkiymJpYpQZOf0X4gOlf9txBG29neY30/AxOB4hbJvIXsgLtFDHxZfhUixVKMCMSEQykQDJj5N6DuC3zfW9NI2vdb3ZdWJ8/Iu1FoT4wLDuqJUAjOYVBgC4/Rf/8xqpepcUHwT0MYBbRa4hWWRWZ13mhT+nq8aM9AuGAEUAdgzw3QD/irJvc6E48fI9b082nPfKhEmaHtnixs/9TlucP8UeoAMFu8Fr9jHSPkbiHgA30Kwje3DoSm5EnXUDujugSZGvy32c4PcIG6/OxLf2feNXK0vHvpPnwpyWA7/neFe89a//m+5CV991itVtTjwI4aOk7iCtVzBAaWz68bDsMZ+sS8ysJCy4xyqgNynuRsB3kPLZQrXr5Rf/6Aunz466e1QXO7kyWudTYXJiT/tc52R66KuobvwcioWpgc2Fgu5hCA+BuFvQLZD1WRIMGTMN8GVXKQQoAgx5VJ6XdADUDwh8x70wXkXYt3/0senMaa+eMjF/bGq7Q0Ns7iRt/uXfGgxV31okPiroPkB3QlwPckX9mi41BpZ7LiQBESQpBFoCj6lDeA2mv7Dof5UW455Q63lnYvQfnnrvkiCxVBq10aaEb2j4P3YX+mqrqu2FmyDfDthPAPoIDddn4/sOudeYZXq2PFI9s1JK1nhZkHCS9Fcl+54l9lRcqLy60NM/dWi+yzG0J8XEBPEjxsX8ceMxDJWeLFaLRwaDJ3fD9WCAHoB0K8C1JE3yrPyERkt2mXhXaJDIaVCaOqApCa+LeMapp7joLy72nT56aNPOKkYolEqWX2B/zz51uWzYuVPDO3aGwbFt2l+a6l5A7cYY9IAJDwL6CIGNoPUSllWrPTYGRC8DKxxSBJGx2gSIfgrCXhi/i5TPpsaXoieH949+8czVUKXgNc3bndjGRjJULtutL3R2sX3FxoD0Hgc/QeIeCJtAdQJMQEQ4rOlTLxvvAoo0SxgSyh2K6WFIzzr5TQS+kJq/FWa6zpxTafhAnrUbP1du58zqNe2FeKuJD4L4GIHtsGQgw7Yx5pMfQCMiXwoiNaY9IHlFUgXG43DsJvGnMeB73dPFN8a/9sX5+k1VmtjGUYzig1bP5I9LR20R/WsL5E0Myd3m/oCk7UZcDyZFeeoAayAcQBFgyM/xpWqnalwHGnPCOCTNw+NRAM+5+5iRu5Ib+g+lb75R61hYn4x39Ffw/q8IIFAmygBGRlCfkr7jl36r39N0yMkHKeyAYRuANXC004x5fVpZl/tS2DivUmTcjxRAB2iQx+Mkvi3Ht4wYby+07cer4yfGx5+o/agmoXlNRt2hPY3H8vaffbxzsWt+o1S4R/QHAd4H4EYI/UYkyPFgXtutU7oaADiPSBd8nCpL2CLJAkFKPg3xZRqeNuB71ai9SipHVqxYMf/cE48tcEnY7wPPcnJNiPA6ZnprbXPrYzXcRfP7INxP6RZa6MuY9B7h7vmsXmi4QFaKOdex8++FvEHjknTcgNdBPSPoGXh8Ye749NuHxnIJ2HLZznoythz44onNHZ/5T33erdvo8d5ofADERwDcbAxJxiDzWk4Fy4kvdb+iL7EeG2Utnscis9DAkHIdA/QiwV1M7OnOQucrc11ds3Fxmt0z0bqP3zI3NvaJ9INnc4ko7wx3vtHd1lnZ6Cdmun3Vba/YmWNtg4q8lYofI/FRAHeKYbWZJXDPDs6j8g6i8mrdhRshgpNKBRaRJ3iAXpf0vDm+E4kXFjp73ji06eD0OXj/fcfF4ZqoMpRh2LGjPi1BbH+sMPTwm6tjwe6mxc+A/GlA9wG23kIoLKk9XiADz7pmWSuYDWnIJSiRTUo6JDIpMJNBTU8Q3EXwD6PSP/OFhb27/+CfTE1+fzQ9+c7T6S3H22tjY1+IP5rzMwKM7dLHb30n/tloqXZq363p20//aXpi6+dne1SdLEBHRU1ldE91Cd5LmuUuVc0ggjy/ae2CTyTmY/05lDKzAoQ+gGsBDtDYmVQXfN2RzsqGj//8wpHxrzkADg+Xw6HP73hfdSl4lXfUzr57y2W7ZXzFADva1hl4G8gHyDgMcKtZ0ulyAB4pRAnJBS5GM5fB6llKNnNGZrM4uYaIpxEIM0A8JscLJP8M4rcnRn9lX+PdhssJxkbiMiIMz29DN8lT4T1uoTc3GUoKN8f/tLFQiA8I+Bjg9wK8keAAgZDfvWk+NhouAanq2DglLcDMIIe7jpHaK+k5iuPm9jLb+t566fc+O/VBqATxau6oNbdctz/2eGF6anYwYeE2ktshPQjYbYJfR6KTzObIMt6rhIuPtTcgQr5/RVn5CA5aQjPKIyQdJu0Fyb8F2nh0359g7eTE6KOz7wq317Fq/ufx43s4OLhN78NOuPOcZHi4nBy7vne115LNwbBdroeM4X7Ab6AlQZ6qMVh6WSGWepXCAAqKsQJgVsBxCq+BfIYR30vS7h80GjmN6/neVymuNge+IGZa91i5s/fMquvBuA0KDxh5P9zvADCQh9NqRmZpKhGxvtLq3IvRYGUtJXH5WLtIwOOioMMSngfwlIe2v/SpDQf2feOZ2vDwpiKwKR0cnNTokyXPsONV14hSjos5vAs2BgD5JPJQqVyM6LsxGPPGB7cL2kKgj1ZgVgZWPeG9DJcCErMbn2CS//8pAC8b8B0nx1IPr67vbD859tXPV865Qd+zSMyrC+vuzLBWU0ft/s9+qWehFrfEpHCvHA8SuBfCRoIrVCfQAJFL0uYhP8OeefG5kwusw4Za3kINsFBgpmg6R+A10J+R21PVNjzf11k4NP7EF2vnwJrLPfqzyDsCLK91nH/25UdiQkJ9emL4+J7GQQ0OblPz5s9zqwHbH3u8MDU/3d8Z22+S436HPklgO2nX0QLkUe6eEgyXYbYtwaGMngxREdIUwP0AnzH5c8H0UmdMDz09+r+datreZNi5M74XAYBXa0dt+2OPF+bm5lYFL9wJ13bB7nXodgNupIUEHuVSrV4Wy9Gk1ScjLu7AyKOHIrPJYjqZUn4cwmsEn3byaXrhhYmhw0cxMlLNlw3i3TzqS6Unw+4V053tM7WeiqVd8sBiXKzVhIVqUp3v7++fX7pB3icrl2141w4b27HL61WCUqkUXsUntqSofoJmwwS3C7iODJ2oJwrLarXnuhRABBGQEeznCByENEHDc+b+fPRkT0d/4eR7/Vn5o3feekE+d45y2e5846YOjwsbPC5uF+zTgO4hcB3IbtLa8pGaLCFjHhUzwRDl/9/UbTtPxT8uzVMwSJ4CfFPU04j6K0v13Hwb3hyY3Txz5sYDcd9v1llYV07n3Pi5r7QPzMytWWzHRkbfLOcqAcGgqoBpOA6j6PsKYeDw7t/9u3NXwFa7wkdwnUF29tNgqFQuAqtvoPmdUHhYjA+AHCKsVwQQYx0m8cLduzx/WBIKsqWnXKwImAK4j/DnafYtr8Td8yum3mqsDSuVAp588oeCYrzaOmpA/1qZbSTsLtEfhOMhAhsZCpSngBBJxWxqR0tq50vVhNyBeTF8CDJQEOQ+B+B1Es8J+hYd4z1IDzyNDdXhzrnC0alY6F4bF8efeCy9fOQ92+m2/p3fXAnHxqSqoUhuA/wWgAPMugI1d8yRehsBL3rUi4WksPel2lPTGB2Ny6JbShx69MtdNPY71QNYUbFmsRBioVaZnS10nFzdHWbPiXhE6UkbPr6HY4PbhNFHY6n0ZNiD46tl2AbEB0B+HOIQgDV5AyefMFFdHYgXduC6g9MB1FuXkDQN4CCI7yPqGS/oeczbwVf/8FdOvReJK6+WlVR3/vJ/61Jl9vqIuF3G+0htl3STgFUGFmnWRBGE52/Bi9QsecFoweaf0RmCL8n9m4r8LmCvr5iPU3GyfQEAxn/2cFzSjLi88w4P7wx12aY1v/zrXatj573R04cpuw/QFgHrQBTrQ2oCI+SzBPbK+F0X/rJWDRP9q38wNb5uXcTIiOfafWeNG21/bH04fBiF/pXFHq/O3mji7VG40agVOY1ska53EOyVGGsHioW241trx+ZGG+u5LiRiIt7613+7W8n8daGoh+TcYeT9EDbSrD0nQEXIL1ClOFcHo34RVG94OoAqgWMS9gL+XSe/Zx52bxsdmxxF8w175Qscf1Rj9fVSlgDxrr/xf/VW0+lbQ+DddD0g4W4RN5PWAbkgVNxjYF17ISPz4vwPe15HremGyXXwsjbUJIjdgHYB/PPj6cIrJ//4n89ueeQ3ir3r1hWyHzkcm0nxVzL+s6J2ZK1nsqvDgm4HtMpCsbDErag3vNTnMe0mUCSQdpiqZ9q2jWPkV7Oo+eiTBjRziEf8zJtfLwz0vrUO1YWP0LVd0DaKG4DMgQnOAzoO95vN7CVHuntfWHVg+2OPTzY9SbKbvFQy9H/a8ARre/8YMwBe3foLv+kuVSmfN4a7pXgrEPJVCTErUGTT0Bep8mTgWVLMMk2QtHZAGwH0QtZNoA8h9uz9hY/v3nh06M1DY1y85jpxQyUU27b99eLKO58dCElyh6ifgvRTILaT2ECGzrypQEgh47XmGmSNr3pHDczKYU3Oq4aAGWjGrKUmCJgE/Tla+EOh9s0Zxb3H/t9fmwNGcGrfn/iRv/378eHTA3Hit35leRRIiRihDh3apTJg72zrWBmU3mPUTwvcDmJl3iAJ5+meZCJ+RRBdBDpJzXYvtu098vLX5gFgaNtQYWg1cOjQ0hak9ffuWAWr3B+jSiR/GsAtlkGTlSB6kSm3rwe5icRaA0JNtnBmwWfPrJ5fxKGvqqHgPjFBjG8XsLRnzj/yS7WeWJ0yD0dBzkLqFNBHs/asKw8XkeasEl7m2W4ZkcLqAi/tEAcAXSewXwLaVnScmNzzjazpUYY1uq1XbwQuGzCijn4k6ZSvYTW53RM8BGhY4FaSfVQ23iIiE/C4OIeVyyk4LXWJ/TSBFx34S09t197/+3/dC+XJxNCQMLITGBnx0Sv5OI8+arlUqkZL5QJ89npL7A4It9JsJSBKqrhHsCkRksNhlmtLsA/CEKg3F1D57gOlfzf39NB0pePIeg2if6kEVnq8d16V2wn9BIGHQihuyDgfaVXKKioAjSEkpPVItT6XANdcF/wIBicnz2HgOTDCOmH++PHVPJgcrM693fV2f4efqXUtziLQAc0qrd0u2mAmoM1iNgAbddEoLGZPSebXEohmTCyELok3uacdMpundODWv/dfju/9r39/FtiJq1mZhwC05ZFThc7468n8bMeqIv2uGPAZAg9KtolEVzamUxd4xLtdjNKIDRlFhZA7CLwlYBeJpwyrDjRAxpOjfjbWXH52P3x8J+ud/kK1rxPttkXybQCvI60jq5hEIywAsnr7j5RBGR5lCCZPVwm4xVPeN9PePrPx4PSB8U2Hq+NPPNZYW1vx6s0wfcodHye1JkuuiAbJJoO2Sb3UDYZuKb3LDEdd/MHGjrn9h4CYVXxGmh8FGB3Nk7ExpABw2yNf1/7iW68l6fy8kQeAcL+AB+Tp3ZYU2hUjJKQgrCka8+zz35A3Zh0VQ56RpBQHIWwR7ebizMyhodLOAxMjOU4vlWy5HTv7oONvbWGAlc5kdXDdI+DTNP4EwNsshC5AUnTPZJikiyZjTWydZSepchGchDBRSKqvTYw+Wi2VngwoPRnwaMmW67DlctnKWV2Y576mYlc/oJtAu4FEZ4NErjpU0xL+rN+YzKZJkc0BrSUwhNRvWJOimNVsKZRKwTsKvR78Vgr303gzaUExrbinMbvjXbl+m7unUYqV7EYJAwJvDsYt3Zxf3ahpA8TwU0ldybJ+Y+UJtgGATy3OxBXVNyR8N1ryJ5D/qaRnPK2dABTNkoJZEjKNiXNLe+deJxHucnlV8mi0QGCNgZvcknXA6iLe5cqoD4CUs5RTbdq0Cey0jVH4aQceEXkjjTk7isw0yC621adRtvHLO7HO6U0zyrUI+szu3/21OQAYGioJo486Rpe32bJUGrVdB1HcdRDFbLUrNbYji1zDwztDLVQHAW4AsMbJojLLc3LVhazralUGqj4hSTIBwD5Q16eudYvz3e2NfAHDHe1JugnEVgGbzArdZBJE1ZWDLM8MLVtTS6rOHgsJAF0n6S4u+tahidWdAFVGmUPY0z48vPMCeRD9G9/4merdK/4qDe1d6kDHGYvxJQf/J4Hfl/BNCO/UcXze9YgCIpT1oyW4VO9Nn/VUzGFOgYB6Ba0yeG+hs6uBBoaPD3G5Ze4PwIF3srkjNIm5PoNtJnAXzW4yhqJ7rEkxLik9nhd51ViGIvKcFcPLXazpGSc9GFQ2lMu2a9cua4o8V2TH6+3bnTsFALMr1hchHwC0CsIKCJZ1A73pRhYvPvwhiSgI7DdhME06euqvVouxD/RtEIayTL7uGLzIe+bwy11wdwDdIG92x9ZaR+ht/LPBS5+w/fv7rTBXS0JxUVMLk9O2iq9Z2jYG6euQ/lIeX/JYOy14pCXBLElgZkvihroQDCDqu0BENTk4rsYIzIY6DqiNB1FMK22DcqyX0JMxmtA0p3WR3RIZ4SFVNnCoPNIsc54tqz5AlCAlAMrIkrWxwUldCd96dLTkOzahOjg/URsb2+ln5S8dKBjQAaCbUGdWL60PUmYqkVx6smQXThRFZk1FJ8GCEQMA1wbaqkaiUrNB0e4EsY3GLnl0ycnzJV2XtFbyu11yE9ThwHo3bGhP04GMRTwiYLA6NrYzXkAWFgAwPv5E2nfw9OyzXe0LoaNHU2nBPdjxNKbftST8dwK/C+DbBN6Wx2bNuEjQCXPkhJ8m9XqXMpgD6IykEw4/U5ufa6w+GBuc0HILER94FcIMBUYPIGP21AkXioA661tmZgi2NF8pXXEThhk3QoB97YvjoamDdAVJKDUyUj+ws++1BcwGMDE5LS8489IVk3Nq2HJINAA9JFamSPu3P/Z4YXzd4ahXrNfk60CskhSomIJIcKllMnUJbvfsYIluiv2Suut4tTS0Jx3Bo5ecCxwbG0mxo2w9U6vbqnOLNolQnTzU9dbQ5trxQrAjFfgUxUlAH5HHDYL6jUxAS1DnV+U9ilxII9ACPK2mEk6Q9haNR+WT1asxAivnRAEADm1CNcT50yBOEpivlxsaCuZL2LbO0U0FZOrkzJ/2rkUBcwBSLuVCWkaVLRJMaXBgvJmvdaluITP2VNlQetJQejJkSZAI+FnYvtBpLnpKsAKgKqmZ6J6JrqnxSOV5cF2QkQmBXkJ9BLtn09PtW54ZKBhjO4g2wArMRAeX+dioa7CAdCSgEk8ZUC4TAEaaeMqXtJER34bBhX3VdXOTo5PzGP9ibWL0V2ZrcfD1oPANBvtdI34P0FOADkqqZGcv7ztltJXYUI13B4STRh0i/KCnHccnRnfWsqoMgNEnl80Zfv8jcEbWyHDZCL299PiJqi2+HWmTkFdo7DRaEJeorPmaVtEsEMwpfrVpSFMCZiB2iFhHs2TJ35cBJShe2c2XH9TIBcZ4Sk+GEp5ENkqOeHi+kK60OE9oGsAsgO688VIX87k0q4t0mAV47BS4gu7t/UwKtRvaY2U6tegx3z/3bsGcnM7oUMTOEV3pXpemriRRLhtGgHz/3Fsby1+Z7Ns7d1zAcclPg7jD5ddD6AHYniUujJCbhCqkUwB3S3pOHvYPntgyvdRKvtqqEDnTqJRPWGxG/6wrOQxpP2RvK6bp0oCEC9lCHhfYBKp4FNB3CH4NsG8BOkBxMV/MU0eaujhlFQAUBAR582cuXYKfW7ZyWTY8XE4u4HS8s22xffeKA51bZo4kgDg5s7cGYRrAMUqnAERjMDbm7urVgkYuvvRffQkcCVpIAHQ4UKjNywbmp0kpgdAGqY1ZW+tyOYCWdstSEFIIcw7NgqjUb6byUKkpB2gkmZdX8BkZ8WZm26GRLyzW4uTrKfUXNP6BwD8w4RuQngU0AeCA3N+S/LXse/g6jP9DjqdoONQYhuVF4NXVhIFHRx+N237hy0cBvgCiD1BNHtfL2EWgABozgWhVJc3BdQLQ90E9hZAcUhrXkuwSdEedSJ3rPYTL3khyXv6ezQklI9Cu8o5kasOagTs++6VixdsX3RarnazGzor5if5V6XUDb8Sx3/7nGTH7G+Va8jd52hMcBXkCwGaQ7U0X5Fyn40XEq3KCvkUAOB6SQqypuJS4kjqLLnqJDmSWMxLRF2F4C+KbXtP88HA5GRzcpq8deSLHZRd0mMtQNjMS/vYj68P4usMxb0IcvvXv/ZeZpDZzBNXkDYkbAQ1C6BEYAJ+HeBiG15Nge0/MTR498rWReVwLOzJGR/c0TsZse+fkiurM01E2D2mStNspbAS4Eo62jGyOKRIHCP8BiLEibXwOocqoOxA0Y/SlKkBjeSAvUsIQAKUi0gjXwtRhno2B6xdQNjz8O8XZ2cfj5s39vvutlwetqiEFW2VptWKw2RSFhdloJ7qm9x4d+42RM1lHS0R5J7C3Y4qx+nakHyYxLfkK1g+AvMT0FEHJ5C655kmdgXHekjbNTC8W2wtWZCb4HgEm9UbDpdQ08w5k/jpPQnpJFvZ0BM4sXD/Quad63DEF4LHHgXWH8+4cgPJOlnJsPNqkv3EhTIIRYBw6i2q697/+g5mhUvmNQrXvSKrkeXZ5ly1aZw1ehKFSSKtTC8UV04NHb5l7aewfp5dMbK+uCPyvGjXeQ1/9wuLw575y8Oji6cXAwjSow3DeBOcaEO0UU8BPSHiVxLgl8z944ff+5RSGy8ktg6tr5IVqh9Q5BLQ6AolZ5EVKMuqS5Gl6R8eXNDnYuWIPTq61Gb8dtLvpWJ+Xg+YBzinh4epi2Lv17/7bN3q8cPRZcBoj0MrPfeXM8UrloAFvSZg5nz+7JN9ej24yicq2E2YVA81ROu1MZqcLxeqiZort1uZ5zURXjHzlLmKS4CsKyWtJqlkAmEYlts8kjtFfqTVwffaHRpcfjetKlaw7/uhoySdGWQVQBXD6Yge2/yJq9FexA599jGNf/cLiUKl82NPeSijoiKzwA4P3RiUFhaTmtTidtIcjJh156ff+5RQAXD/YU0iCFyUlOC+faYy21Iu/uf9Ymkk9yCXq7OJZCcCTZ3FQD6zvKhbm080u/zgcD5G6BbB+QQUaUsgqIqYI289qYXzWw3fu+hv/4eUX/+ifnR77nc9XNv+d/3SgveavU35UwEYIbZmOcD7KBDrkotFz6CkAxYwjrBqBSQDHgHR270fD4sbvrqupNjdPV8xZeLqsgGaeNCumEnkawCEnDnj/wuGFo6fUU+0J7TOJF1esE4afSjZuOpgU0ulimOlS2PdWZWJipHqWmODEBDOi/cXvE4wAo1fcFBrxH3ZLaPKjJLRPjLI2PFyerAxOnz4RNhX6C6FQmbVQbU+jn+6rTVtbbU3/VFonjE+ip4Oa6wRQlGSXPKGNSqicbFLiwaVF8pJa5XpEvxfEp0G7B8QqisGSpC4CDSm6pA1GWydoILaxZ6j0b56fII/uL5dPDL3Wv4/RXpN0EyxsCFYouiLgMeZBOVPUzuiilnWvCMU4Z+A+wPeZOI3+fj/03x6tbfulLy+I8lz4lPWa9kXOrMMsmBDcY43yIzLbp4ijjfGoctk2T6xfUbCT/UPXHe+zKnujs9PaFzy9bXDm1m3/4aSSzpNJeni6QbC5/KiTmrFxaWIbjw/l3cpdS8OmZ8sJ/PCyrMmPiMzewID5FEMKYOHscZmdhbmF9UmtraMoIOXYSNxcejx2ZM9dW5rqaGxwJyCrM2SUzb4h7ztnBbRzT9XQHqG8hxjJxjw7P/vlNXK/X4yfEHi3WbImm9RNs9olkFEIM9jaJ/Bu0W9IGdZLhWSo9B//cmLkV2bjL/7r/bSO5yjcKMV1DG0JokNkFYBREoGYxUplZRSPbtls3rhSfwlttdNb/uuRZJ8QPY0LBGYIzMhjL8QoQ0KdJZBSX/vlzCYzDOApkBOI2sM0PdH42BM9fSwu3JTW7Da5tki2FkKXALfgp4HiW0qrr8di3wRKT+6r79PLltLgMjXa5mh8IfGW93atrQE/yoHOrFx1Hk9g5072oCcUQ7FYiAsd9z72RAJAVlzUZaoHbCpXNaY3Lhqtcx4DAFz/6Gg7Umyk6wHC7iFtdaaBHd3lVfe0Jo+VDAdjkYIsJF1WaLuB0EOG8EANtS3bH3u8EE+3n4TpedC+B2i3x9qU3GuQJ4SKINsEtoNoF2SuOCton4jnKf0g8eqBBOl0beFU5pmuk3LuBXCQkFtI2sySkHXijEsrbo0kCzCaZ7pwbwn2YkJOLJw6MzVUKhe3/i+/uVIW7lYMnxbxGYiPuPBJkB8XNAzik6R/xqifTdx+4iYcv3Hj577Sfk6NdjmrC9R4Ep71M3xPxbB/lA6cfcA6ZbD50TQy4k8PTVcKlekFpKh17z3ceC0uM2NldmWtvlu40Vw3Z3XtABultZERR7lsfeFMj8BNIu9gKNxgoRDkrvyxXWD2tCoA6ADUAagoCPAII/sY7COByb21+di/7xu/Wi1a9VV37gL4PxDTMboOAJiFuAihCiAqmxU7QfBl0L4p6qlI28uu9VMLpzrnN2VPJoRC4YgR3wP4jIQTsCzny+kFeZ2XVQCOTMstFXEQ8B9A9oJVuvcfGttZqaYDg6HDHxL5c5J+XuAnCd5OYj2B1SRXA7oBwt0CflKRP1s0H+5JT2/c8k9/o5hpTEB5J48/VBKEH69Vs+fT50bon0W59qelHtuxY6ePjY3UNxI7HH7500Hl5aZsJ5oUMpXK8237kfVhbnGxlwWuEbWGoVCUR4dUy5yWtkQFXBpZck+dQg1gIuhGQrdJ+DaA47t/99fmbvzF/zzRXpudl2kSTI6YcKOAXgB1quQ8jG9DeBUBL1Td9rV524m00l7b941fre7LnyzF7idmZ89wb0D6HRhXeq3y0WzaA52gBRJJltgCLp+lcAjGpwGMVT2+9srb1bmBR35jRSgkN7unnyBtB4GtsNBGCe6xRjIX+EORZkVCK1wuAJPudrxr2o8ha5MDu2BnxRK0diVfkH00ghENH3+qNjK6FG2ZMuPVmtTghuvcH8/J1KJnXAADstmzxIy0gTVnuX9hajYpFNkdFXoka8uzeBNzjNr4PS4RMccrgVlxHgCKkNaAWI80HRTwGgEd6PFTG4+h0tHuUzDttRiuh2GtnD2AROGkpLeU6C0inGDsmF9EGgevfyvUC1fDw7/TNnWgI3T0Tc3NRz4fCpojuE/uHwNws+TdANokJqCmmf3u7wb6rmpafL6C+VMbr691dRTtJlq8j+KDEG4h2SaPnm8jDarXlpvnYoUBwIfg3Ds/3/58vSy2/db1HB/TVaHKcNUv+96xY4ePjS3FW9KEZZFIqeaZFgGBROJgqJ06wrOnRKaZdvcVIAZCnq2bgjUYXU3vSSDmI/pLWJtGwjskDMq08a6f//W9w6dmT42tOxwPPTExM1Qamp/qXf92z3T1dYOvcVqvIURFPxWLlWOv3TxzGhPbdD3eKnZVepPpt9sC/uHjBTzx5z442eXv3HBE1x3vmZntmJ629rlJD12TwTgL6m3AegF0EEoAnKQ0YeT32tPwwp7Rf3QUAG7+hS9vgqcPQHgYwhYQHZJSAovIMLk1PVyU844yzTPYWknXB0u70NpWf+U2MTHa5EKnIA1kUwxnyRCcW2LIN7FQhPISWkaYMKOF3kr7WVDiWEePOmKQAQhGXJRUQuVt3OyN4dmuOKMFAG2AXwfwtmqha99rK2ZnMZK1SSdGEQFUj5RKlbuqD83PF9MuRydYLFTaQ88Cjqwg1h4JxaO1Ymhb7GiLaLvtREDt5x+OL7a/udgZtDBYOVgbw0Tc2Dk01zWf7Hd2LJrpBwS7EVGgyR2YDknhuDoKb/sPvn8KAIbL5eTYXr+eZh+D9ADAAQgRVBDQUSfFL+2HZj4KTxBMJA04OBCUdFyNmjhXvQM3W1VrQhLSQDXmWC43ysTmjddZJ8FZm59eGj4slayr0pugM3XzWirJYEZEP3/jQB2Fq5k5Va85k5J6XbzePG7o6hh4A8ACJOCLX0yG967TWP8Rzr25f6F3TWVufO86rVuxvqiOuf6tUL/PsjdYWw8YuypgN1EtFsAoL05FaurlMHD6Vj001X769Olace7UHfq1ybfivy8uVHvaKpwNbYpRK9LafL/Szw4cq01Mf5qbN386vPr6iRVGH3Rpc7BkteCQ+zzB9qVdIUuno+6/2dgACSAxqZgIba0I/C6w8ejQnvpmEt4x81+KcYUndJmcvHTjp3FhrEkOWJSps7IxF7h70vYv7Gk7kx5rR6E7WmIViJGgzp5aWpJQytb3qD5KoiUmVz1icYWg3lAtdgGYBInhclmVqZ7C0NTqgBWT6F6HxdLUhP4qWdGZeHEzarq9IG6BhbVy9SKgC0o7CDjF0x41abJDBptYLK55oXshvDX6NauCWMjk/s8je6KuC8wNK/uQcsCALprVRwnDpamLagZiJBhS1gr17+VVoR/JLpBrOgLXuBhyJV+9m0cYQdGi960+4gCwf/+f25nV25LuFbNYQGEe9BlIiw1i9RINgEsyT2dlOUssXzkEGKAOC2pPGBr/5p1TvxFWIUVc0c4w09V14tW2NSfx0GBvGjbBcAfFIRGbIa4StAJgkUQxbwXMEeGMww8T3BTMVy10+L6tpS9PsuAnaitj3mETh4d3hdlbf5+5NJXeGOwprIyF1URtlYPmipGACTIu9/yRicDAq2Ct7DXtwDuxk6Fttcc0uhFxSbCEyxdwZTa1/+bRKQFAd/c6LawI3llJFhfD4jRRnAR1NKaVGwG0Nckn5XN757O/Gp20bGw/Sk43KoRKpT6t/M6pgbYDpz2uhAoKbesQ/S5nuNfIIUk3iOgjrBtQgRasWeQR8i5InaT1E369gFtoOmTy15ny5XCq8ML20uNHsfBEbaqvg/NvtqV4YmcKjKi9mBSqtbhKwGojOiCFjGNvlz9xTQoAEiBTo2w2e+t6Yuzq2Ddr11IE9rTKZdxzF8MVF2Q9bcNgtXD3/QvpQpgjeVTkXnl6GO4yC0lOJK5dmLooAUgbM3rSIoATjJycY7EKgDt2wGuzbn0r23ujVbdK9gmGwl8D7BEAD4ekeBNDYSVobRmTQS5Po+df2ZpNkrQOhsJaAPcJ+BSIn3Hp5yyNP1e1+NBCx+z6+f6pcN3CQEMcvNfbizK1kSgsUTCRqXdesnpjgBkEjxBOgjgZoFjf+dy97ha1IvCVViNK25im+0NihYRiyOVVz+1UNmmi5brXbFQgHC4FAt3oCahPvw4hxciINg5/pRpWnD5sDN+HsApUD4SVktcILgjqIOvnS9lbEtGAyhJG1jGSe4LsDSVVbRwut/3OQaC7vbgiwraa0h2AfopWuJHmvYAngufuplxCKJ/NaN7Xxia+nZnJtRLwTpI3ALojMj5rofj/acaee2NwW62Msk9gG1+ZPRPYqUWB8xDSjKJ3Vn3xQlQ2N5KgSR5nQOwB8JqSpHZnsti+G5gbG9kRWxj4Cm1oqKRnJ76cFvyC+xt0KUZsrkOQTSXHYNNrkpC/aYOw3TV40KfRM9ntbT9ASHvoHJTinQC6BHXQrJDlPQ6Inm93pxNFSgmIKYFvOuzljoVwaLrz2Nz8IJKBSmcP4DdR/jFAnwC4nUlCpinkXvGYZi1vsYmHVE8+88/lkphKWfUDhAXSOpgUO+S1VR6906la20ItKdixF7/2s+vf7p5ZXV2sHfGiaUYKswQctHrHMy4pBDWfu1ynIRjNQkhjWiH5hqh9HivzaUfB3i3x/MMKIRrTASMjlApWkUJNzX0MnaVGyXNnzepi7gSdBnjC0H0mNq0MyELcBCbi29hwporpfYh8msRfOvAigFnSCtn4kjuECKAGZpGXQCKiAvFN0Sec2IcjOHPoqyOL69HTa7Wu2wR8nNAOAFsZEirW6kWNnGNBWzpmWtPsHBsqPpn3BYJJHZTn25QAYqOEz0D8RTofnu2IGw72HexeXJFGhrYZkDOAFnN5VAeYNjmu5zP9yva20OEOjykATAl4KwHeqqU8PX08xh/lYu9rvQohznWIbXNahvw+LqgIIzcwIGnrOuc1J4Z2CiOP+n5h+pZfevz1EBfbQcZc6/Y2euwFUGTWtAiQF3JlkjkBh0A8C9gzBddb4+NfrG155EttVeNm0h+W7OMkhkD15LjWsyUqvBLxQjbXpOWU6DGfNOmgJRvkaTuhNMAr7e2L39m79Z63u/e9dpysTQKYgpSSIYFisSE0qEyWNmv9JCAYpBQe/YjAF93jPkLHa8d7Z9bPVuORq8wp7FqqAwdbKNKU0HjuvvkLjMw3+NXGrPcQnKRZ9NnqlNfnv5oYcPURJL12y+FTsxV/ISh8w2h/CNNfCNzj1HHJFwWHCCdwkrKXTPoLpfqzhO3fnxj9ldlSqRTa+5JbBT0E8FOU7iVsJcDQiKKEvft2FvM9o0qYLS/P+fG2GsQnAP20qbZlCJPW1bXuDGv2DsB9EI4gywlDPl+3CDDm/WORBlqA5CdB7gL0daLwYtJWO3lo7POV8fHD8WqJvNdkHbgQi4ljNhgCr3xVApcjGEeUM/2KQ8DpO3/yv02kfdM1Jn4CroMgNosYpNRFY5XgUbgmQIxXK/7iq//PPzw2VCoX97StvsGr8WECPyFim5n15Jc9RSZMwh9iJqu5bZY1JTIt5RottJHJaqW1jxpxwF45dmquikNW8DchPgugX5AJWGOwRPB20pijrwXFtCZpVuQLcP45DE+fnpp751jfs4vnUV5bDvxubGFJFf1sOS9e9IlL1SFzNFHuZr0d/U0YeORsBxlZuki7v/l357Y88qX9KzrDVI3aG4MNWvBViCo6sCjgZILkeK1QPLxw5PCZ4c99pf1k9eQmr+EByj4N6h4C/XWQnks5XmR0uiGneYEardD0+vmDooRBKizNZnCjqM9EMbDN/pSoHIxq+36gm8QapbtFrQVYdCkFMQfgJKS3Ab0ix/OhxmfbBwtvv/oH/3T+fab0fngcmKEoYOFC3Es/Z/9wEw6WA26Uef5XppU5LnPxIPatGJ0rj5Zmv7b9icNnti52hGjdxYKs5tXF9kQL8yeUvv4n/6i64cF/336yOrMpevFjBD5N6h4Qg5mOg6dZE+FdRd5s80+mVn+pBgThUQ5Ekm0AbhflRFqJKnwTtdohb8O3TMmcS8dJXC+xE2CV9FmJJyDfL/Pdot4Ic+nk5qlnK+Pv047jD50DE9T2zsexWAvmVLZVPd/+xIYD59qVWa0pT6oZl7C+RKPPVs2bpF91kbmuLDqP5jF6HI5x1CDNNCsOAeK9XxxPOjZ0Djh1B5A+IvjDZFjVRKC3yzgvz6qnLM35ZWqGbAzV86I531LhOBOgEtvofiuIBaNV1Ra+5vPtb7J3dsarhX1E2m2GdnoUaFUEztHTk4VFHHmxeN0Mvvlo3H01h95rxoF37hRGssd8WnWTgiHEC2vinsXAyfXIyLzr4JbPAHt7T8GXfd9IwM482RvZqYbjlp4MGN2jLY/8RmHxTDJYCLxbMe4gcS+RrM13Q6Q4f1Po+zuGo6ybl6lzcYWEOwDNEzxW7K4uTG/uPbzqSPXI+NQuH+78a4WpwydC2tfB1Z2T6eD8RG30j+rj843liGo58Hu0ys7TQCVVSs3xjFA2VdAU5ZoU/9TQHSbkRCRqB3I6ZRmXkyXQ2UqQS/94y8yRpFjaJuCtLpE3S/ZTkD4l4Ho2WhBX4LxsrghRuZLlOZCIl09YmT+QREemzNYv1zZAn3LJu96Y+273TdsO4okvxjFcRuvhKnbca8SBxe1ffCIZR7bfLCaFNBN8OU9rlxfR9qPyrZGkPOugAWm1g+9+VUIGPYorQmFh8XBXsau4waTtgD9AcgtpQR5rUGNZ9oVYMliWYxO5Jguapra5TOqSBIeDIs0GCXyU2XbphaOvvppeX/p3x9b0d6fj6w5HjGwjyrn018Q24j3SbPjQO/Dw8M4wOYW2MhBHAAFp1QE3KNuM07hcyrZ3SvVuFnNRZzQWKQuRxpjKid4uXqAKsSylproXFqr/IfEOXYfIjxL8mFObLSmGTFm/LuV6QfKP13XYLuHE5wuIXFECSGblulxV0KwNwCaPaUrYYQqn24tJemxq9iSeGKkBdaQAvgvh71YjY/lYYho0dwLxfIkl6gKrsnjOw5V4Dza/o1QKWpEWndhgtI/CkjtI65ZizDcFvTfzNmezxnSFZ8uWlAgk0gokN7j8fiJ+hDWuDMenc0G//8Mai9evMbuqHXhsbGfs6F9fGQFULotAWxGkRKRqKFI2opPhQrq5knJqV8GlAmQMbYs6rxO3TNvyzEBhy8zDXbGWrDQmm0XcZaGwIYRiIdORiGfrAJ8fGS98nBdyQLKxzSiTOZdfwYqx+i80SdmidLNuEHeB/pEiNLBq9kg8+wbZqZYDv7dBV+OPfzEFqImJUVZssZDPVvpl9iRfKLMpGFQsBIRYaf+hIk0oLnaLtpHiFgLrGKyQsWouumXp3IHTKyfDEHp3yxhhULafDaAsJAMkbgJxPW7Z3jtcfirBxMQ1F3mvIQihXMl3FO0ADB6U1YG5PC1E1pEwAQZJxWJ3NTmL/4Dl7YgDgH0fPVWzpK1L0q0EbwHUpZjmW4Zgy6Q3KFuVtVw1x3xweLkTKBdGUcz2xhUAYC3A2xZj5dZj+1/uLTWU6tly4PehDsylRT4pARaQCYnYlVcPMuXVWCu8+ys1MuKWWCc8bIB0HUTzWPM8+L6/HrDsz3yRG1nZNk8BKwS7RQi3qJquGKqvGiiXw7XmxddOEjc6pFhtM8oSkgnz5Q/L4L4wnxJ3gFGOWKgm/sM0mCLUAfgAsxUJbcgIMnmUXJYDNHGWwWVF6ox/xnfnYMwJxKKUGoVOQDe46QZZaB8ZoUvi9vH1xSzXuHbsGiPzYEmD4904H+EMim1tiS/3l5VKozY0tEe7dq3mEhs3JAV6mwNtNCPe3bJJvtswvOw68oX2xmXT04FSL8E+OdoA8NFHR23WQjhbSKYVgd9TC0W65KncI0BfXlVMbATbTAmMsWuey8W9xzvnCrsOojg5OGnnvKs1bYzJyWbva/Ri06e44mrEWdOuJAUGSIkZCyg9aceP71mqzrQc+H26glZQzt65HHbQWfvX3DNNM0qSszobf6jPbamlAqsCqvnq0Pcc7GLZC/CuoIqBhqyclvIKI+p7n1tViA/qkHnxIKPmyWRAkntW4koBRsjYHrqWNZyY7Ub+fHXHJlQ79k81/dvFarbnF2cAVaBc4UTvgeMqj7BCCimisdCmEXFzbgevcGljvnE6c+CagCrAagFWxdjOuKO++7nlwO8DG+3868yz1XMuv2gxW9ijAEdhbtELy5zi0MgIfWRkxLu7l0S2lXBOxElSZyDRLLHMp664DXtOpCVhNNICyQLJAmgB1qzE3mBeCle0VCW/AUgjVAM1CeJoUG0aoCYwyurMpLUc+H1io5UBFNkW3bxC44KIdGnX8lmrN5r5EFnWl1UsjEACR6Ga1pL6vuDldeTOGYBINU3D2yCOAqzCDCCjwLgM2atcqCLXGsw+Q8zG9KX62lE0T70vdeFSATVJqYBUWUam+gb0c6CHzlqVBwhm+b5iTEF4VdArZ6pxCgD2b5+yUNzQwsDvPRvtsSTbowFUohaNOE35NMTaEk3yrHmxpSuvZrzMICBkiosLV3gczvqWHQCwpDhjqO036XUQJzNNkhCYqblL8CjB8+7cuU6V3VxmpJmZJYEWEloS8i2lklSVfMGhWUmzynR8HWBiZNEsKeRfgWa2FKEbXb7mcptoNKMVjSEIiBCOGvQya3HvodOnZwGxu/uwuj3GRk34Wknsr+aDK5W2hamp/uJ67tDvj/+Sr972RkRhpihwHYRbKF/TwHRkHSw0tt2LjABroEChQvCAoOd8DvtO/fb/Pt+4yGO7cGlW2ggmJoYIZLLkk6X70rVTVvO0mABYLWgAUFe+rKZKcQGQZyqXDUybVRDYVKygsa6Dlq3v0hzBkwCOAHiHwBGQpyDNZxEaRrBIa55OatwfynfOZZT2nPlmmYhJIA2ZcDXeEfGMAX8+Nzm158zYSBWlbeHQ1/+JH7nrX/vYbz2qVh34PbXDALYDyLajb/nCb0+GhdkDJF+X+3qaraKF9kyVyZsf3pZ/r5gvID4F4jRlZwaLc4v7zhbGxRVsGgVGRjyWyscVuncTvhYeE4kfAbgSQFFEACzJpnuWZIWb6J+Q3CGvyr0i+CLAU6SOQzwC8riAM3SvIRvB75O4xsA1Lq1mrK0A0AmwCKAIoAAzWxKkaiowxlQZ/I8LkI6R9n0RT3sI+w+NjSyexeYbvTr2XvzYOPDoaMlLJVRG1/1Pofw/iRGott9muIavG/EMTL2C7jOiNwOUMeaNDmad/0K9ErEI6TCggxZworK2bzFvnTLjQ/AKpnsyv58YHamue6x8YOX04F8IPiNgCoaPSNpEoYsWcljLswoe8qhMj0GnAZzMcfQxOd6B4Z3A+FYMdoJRs7FqKYoAxW4AawWuBeM6CCudXEVgFaRBkn2SuiEVACSgEgghp4EsQDgN2iHQX4yOb7uFF7QyPbp0ovdcc9j3GonA1Gg9KuQ4+NDY56u3/O0n3pEq45DaQbjHeKOINoguKOROI08rCWgVQEdBjkP+Aykce+6Jx1Liiz90ZnnkiZH5Wz73ldeOLdYWDZV5CccI2ypgNTy2g6JcSc4lioJSEvNwzZI6KeAYhLcpO+xeO2JFO26snWjrnJ0d34sqxnZGgNq+/bnCmc0v9iW1+f4YvL8Ykj54ugZMBiWsAbSSQB/AdghFQEWIIT/SGRmPwfE6LdmNamW3KnZk3x/8agXlsmXacP/Kr1UH5jV2rFmkeOzxws2LPlioVW4kuFUpNtKwWrLOTP4J7tBijkdnCL4TDXuk9PXF9r6jh776hUW8h+PiQ6UnizWcXG0hXVcE1qfRV8GSFZR3Et4BA1xcBDhn0CyAWcpnBDvjZqdrldkz6OyYLlZPLU6MNq92Pdu2b3+8cHjd4UJxZV8xzLMnWKHLUu8qBnbW5CsM1mFEm0tJJslKR6jNSTalmh1rm4vHexdOTeXbUX8s7Np0YIAbP1du6/C2rlDt6pNzpQGrRa4AWTBYdKSLjrgAhFkmOon29OjE9IYzjbWp74UDl8uWjSXl+KBctuGJ1Z2TQDeAbtK7Yq3WgQJgiS1K7XOJVRcqXlvss0LVqutqbUOra2MjnzjHocqGcjafVgKQ7xX2C/7+iQlu7/8XtjD1dFtXTW0L7e1JWnEDgCJiZE+lehqnFw99tRnvnoNrWg78ozv+4XI5VCZ6CjV0F2eSmUJnWmBI2rWQzvoiarG7bX2aVt6oXSqy4X2Z5ysn73QMhN7kVACAMzcOxOsG7oxjO3fEy26cfw/Kjz8uDvrj6sDvUt6zbNnYzHt6YYlymZeNlhdT/wEA7AQmRvNp4J0659KooTpU3nn272meIt658xwJgHN+Ty5Tey1NHLfs2rsp+R7+uw/NSbuGbSm6lAAcP4dVNTi4TaONqLPzg1BXXIqUdWuOfHUbaeZ38IeRbuJ5Zb5z2+JLEV0tB77qP8elpuo/8EcmP8it7S1rWcta1rKWtaxlLWtZy1rWspa1rGUta1nLWtaylrWsZS1rWcta1rKWtaxlLWtZy1rWspa1rGUta1nLWtaylrWsZS1rWcta9iGw/x8YuxbE1dtevAAAAABJRU5ErkJggg==) center/contain no-repeat}
.logo .mark .ic{display:none}
.logo.wl{color:#fff}
.logo.wl .mark{background-image:url(data:image/png;base64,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)}
""";

    static final String CSS = String.join("", A, B, C, LOGO);
}
