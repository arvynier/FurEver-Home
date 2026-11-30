package adoption.web;

/* The CSS of the website. Served at /css/furever.css */
final class Styles {
    private Styles() {}

    static final String BASE = """
:root{--bg:#FFFFFF;--ink:#252525;--muted:#6B7280;--line:#E9EAEC;--edge:rgba(107,114,128,.45);--blue:#2A5793;--peach:#FFBD59;--gray:#E9EAEC;--ok-t:#E3F3E7;--ok-ink:#1E6B3A;--pend-t:#FFF1D6;--pend-ink:#6B470A;--rev-t:#E3ECF8;--red:#A23A2A;--red-t:#F8E3DE;--red-ink:#86291C}
*{box-sizing:border-box}
body{margin:0;font-family:-apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:var(--ink);background:var(--bg)}
a{color:inherit;text-decoration:none}
button,input,select,textarea{font-family:inherit;color:var(--ink)}
.scr{position:relative;display:flex;flex-direction:column;background:var(--bg);overflow:hidden;font-size:15px;line-height:1.45}
.safe{height:44px;flex:none}
.body{flex:1;min-height:0;padding:0 20px;display:flex;flex-direction:column;gap:16px;overflow:hidden}
.row{display:flex;align-items:center}.col{display:flex;flex-direction:column}
.g4{gap:4px}.g6{gap:6px}.g8{gap:8px}.g12{gap:12px}.g16{gap:16px}.g20{gap:20px}.g24{gap:24px}
.sb{justify-content:space-between}.jc{justify-content:center}.ae{align-items:flex-end}.as{align-items:flex-start}.f1{flex:1;min-width:0}.wrap{flex-wrap:wrap}.tc{text-align:center}.none{flex:none}
.h1{font:700 28px/1.2 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;margin:0}.h2{font:600 22px/1.25 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;margin:0}.h3{font:600 17px/1.3 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;margin:0}.h4{font:600 15px/1.3 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;margin:0}
.sm{font-size:13px;color:var(--muted)}.m{color:var(--muted)}.b{font-weight:600}.lbl{font-size:13px;font-weight:600;color:var(--ink)}
.cap{font-size:12px;font-weight:600;text-transform:uppercase;letter-spacing:.08em;color:var(--muted)}
.ic{width:24px;height:24px;fill:none;stroke:currentColor;stroke-width:1.8;stroke-linecap:round;stroke-linejoin:round;flex:none}.ic16{width:16px;height:16px}.ic20{width:20px;height:20px}
.btn{height:52px;border-radius:26px;display:flex;align-items:center;justify-content:center;gap:8px;font:600 16px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;border:1.5px solid transparent;padding:0 24px;cursor:pointer;background:none;white-space:nowrap}
.btn-p{background:var(--blue);color:#fff}.btn-s{background:#fff;border-color:var(--blue);color:var(--blue)}.btn-g{color:var(--blue)}.btn-d{background:var(--red);color:#fff}.btn-ds{background:#fff;border-color:var(--red);color:var(--red)}
.btn-off{background:var(--gray);color:var(--muted);cursor:default}
.btn-sm{height:40px;font-size:14px;padding:0 18px;border-radius:20px}.btn-w{width:100%}
.field{display:flex;flex-direction:column;gap:6px}
.input{height:52px;border-radius:26px;background:#fff;border:1.5px solid var(--edge);padding:0 18px;font-size:15px;width:100%;display:flex;align-items:center;outline:none}
.input::placeholder,.textarea::placeholder{color:var(--muted);opacity:1}
.select{appearance:none;-webkit-appearance:none;background:#fff url("data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' width='16' height='16' fill='none' stroke='%23252525' stroke-width='2' stroke-linecap='round' stroke-linejoin='round'><path d='M3 6l5 5 5-5'/></svg>") no-repeat right 18px center}
.textarea{border-radius:20px;padding:14px 18px;min-height:96px;resize:none;line-height:1.45;height:auto;align-items:flex-start}
.input.err{border-color:var(--red);background:#FFF8F6}
.msg{display:flex;gap:6px;align-items:center;font-size:13px;color:var(--red-ink);font-weight:500}
.hint{font-size:13px;color:var(--muted)}
.chip{height:40px;padding:0 16px;border-radius:20px;background:#fff;border:1.5px solid var(--edge);font:600 14px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;display:inline-flex;align-items:center;gap:6px;white-space:nowrap;flex:none}
.chip.on{background:var(--blue);border-color:var(--blue);color:#fff}
.tag{font-size:12px;font-weight:600;padding:3px 9px;border-radius:10px;background:var(--gray);color:var(--ink);white-space:nowrap}
.pill{height:26px;padding:0 10px;border-radius:13px;font-size:12px;font-weight:600;display:inline-flex;align-items:center;gap:6px;white-space:nowrap;flex:none}
.pill::before{content:'';width:6px;height:6px;border-radius:50%;background:currentColor}
.p-pending,.p-reserved{background:var(--pend-t);color:var(--pend-ink)}.p-review,.p-adopted{background:var(--rev-t);color:var(--blue)}.p-ok,.p-avail{background:var(--ok-t);color:var(--ok-ink)}.p-no{background:var(--red-t);color:var(--red-ink)}.p-new,.p-rehomed{background:var(--gray);color:var(--ink)}
.card{background:#fff;border-radius:20px;border:1px solid var(--line);box-shadow:0 1px 2px rgba(37,37,37,.05),0 6px 14px rgba(37,37,37,.05)}
.pad{padding:16px}.pad20{padding:20px}
.soft{background:var(--gray);border-radius:20px}
.ph{object-fit:cover;display:block;flex:none}
.acard{display:flex;gap:14px;padding:10px}
.acard .ph{width:104px;height:120px;border-radius:14px}
.ph-ph{background:var(--gray);color:var(--blue);display:flex;align-items:center;justify-content:center;flex:none}
.av{width:44px;height:44px;border-radius:50%;background:var(--gray);color:var(--blue);font:700 15px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;display:flex;align-items:center;justify-content:center;border:2px solid var(--blue);flex:none}
.av.lg{width:88px;height:88px;font-size:30px}.av.sm{width:40px;height:40px;font-size:14px}
.iconbtn{width:44px;height:44px;border-radius:22px;background:#fff;border:1px solid var(--line);display:flex;align-items:center;justify-content:center;position:relative;flex:none;color:var(--ink)}
.badge{position:absolute;top:-2px;right:-2px;min-width:18px;height:18px;border-radius:9px;background:var(--peach);color:var(--ink);font-size:11px;font-weight:700;display:flex;align-items:center;justify-content:center;padding:0 4px}
.appbar{height:56px;display:flex;align-items:center;gap:8px;padding:0 16px;flex:none}
.appbar .ttl{flex:1;font:600 18px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;text-align:center;margin:0}
.appbar .sp{width:44px;flex:none}
.prog{height:6px;border-radius:3px;background:var(--gray)}.prog i{display:block;height:100%;border-radius:3px;background:var(--blue)}
.opt{position:relative;display:flex;align-items:center;gap:12px;min-height:52px;padding:10px 16px;border-radius:16px;border:1.5px solid var(--edge);background:#fff;font-weight:500;cursor:pointer}
.opt input{position:absolute;opacity:0;pointer-events:none}
.opt .dot{width:22px;height:22px;border-radius:50%;border:2px solid var(--muted);flex:none}
.opt .box{width:22px;height:22px;border-radius:6px;border:2px solid var(--muted);flex:none;display:flex;align-items:center;justify-content:center}
.opt:has(input:checked){border-color:var(--blue);background:var(--rev-t)}
.opt:has(input:checked) .dot{border:7px solid var(--blue)}
.opt:has(input:checked) .box{background:var(--blue);border-color:var(--blue)}
.opt:has(input:checked) .box::after{content:'';width:5px;height:10px;border:solid #fff;border-width:0 2px 2px 0;transform:rotate(45deg);margin-top:-2px}
.q{display:flex;flex-direction:column;gap:8px;min-width:0}.q .qt{font-weight:600;font-size:14px;line-height:1.35}
.rc{flex:1;min-height:38px;border-radius:19px;border:1.5px solid var(--edge);background:#fff;display:flex;align-items:center;justify-content:center;font-size:13px;font-weight:600;position:relative;cursor:pointer;text-align:center;padding:0 6px;line-height:1.2}
.rc input{position:absolute;opacity:0;pointer-events:none}
.rc:has(input:checked){background:var(--blue);border-color:var(--blue);color:#fff}
.sw{position:relative;width:52px;height:44px;flex:none;display:block}
.sw input{position:absolute;left:0;top:0;width:100%;height:100%;opacity:0;margin:0;cursor:pointer}
.sw span{position:absolute;left:0;right:0;top:6px;bottom:6px;border-radius:16px;background:var(--muted)}
.sw span::after{content:'';position:absolute;top:4px;left:4px;width:24px;height:24px;border-radius:50%;background:#fff}
.sw input:checked+span{background:var(--blue)}
.sw input:checked+span::after{left:24px}
.seg{display:flex;background:var(--gray);border-radius:22px;padding:4px}
.seg a{flex:1;height:38px;border-radius:19px;display:flex;align-items:center;justify-content:center;font:600 14px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:var(--muted)}
.seg a.on{background:#fff;color:var(--blue);box-shadow:0 1px 3px rgba(37,37,37,.12)}
.kv{display:flex;justify-content:space-between;gap:16px;padding:10px 0;border-bottom:1px solid var(--line)}
.kv:last-child{border-bottom:0}.kv .k{color:var(--muted);font-size:14px}.kv .v{font-weight:600;text-align:right;font-size:14px}
.scrim{position:absolute;left:0;right:0;top:0;bottom:0;background:rgba(37,37,37,.55)}
.sheet{position:absolute;left:0;right:0;bottom:0;background:#fff;border-radius:28px 28px 0 0;padding:12px 20px 32px;display:flex;flex-direction:column;gap:16px}
.grab{width:40px;height:4px;border-radius:2px;background:var(--edge);margin:0 auto}
.dialog{position:absolute;left:24px;right:24px;background:#fff;border-radius:28px;padding:28px 24px 24px;display:flex;flex-direction:column;align-items:center;gap:12px;text-align:center;box-shadow:0 12px 40px rgba(0,0,0,.25)}
.dicon{width:64px;height:64px;border-radius:50%;display:flex;align-items:center;justify-content:center}
.actbar{flex:none;background:#fff;border-top:1px solid var(--line);padding:12px 20px 30px;display:flex;gap:12px}
.hero{background-color:#2A5793}
.hero.paw{background-image:url("data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' width='90' height='90'><g fill='%23ffffff' fill-opacity='.08'><g transform='translate(10 12) rotate(-20 30 30)'><ellipse cx='30' cy='38' rx='11' ry='9'/><circle cx='17' cy='25' r='5'/><circle cx='26' cy='16' r='5.5'/><circle cx='36' cy='16' r='5.5'/><circle cx='45' cy='25' r='5'/></g><g transform='translate(54 58) scale(.7) rotate(25 30 30)'><ellipse cx='30' cy='38' rx='11' ry='9'/><circle cx='17' cy='25' r='5'/><circle cx='26' cy='16' r='5.5'/><circle cx='36' cy='16' r='5.5'/><circle cx='45' cy='25' r='5'/></g></g></svg>");background-size:90px 90px}
.sheetw{background:#fff;border-radius:40px 40px 0 0;flex:1;min-height:0;padding:32px 28px 24px;display:flex;flex-direction:column;gap:16px;overflow:hidden}
.step{display:flex;gap:12px}.step .n{width:28px;height:28px;border-radius:50%;background:var(--gray);color:var(--blue);font-weight:700;font-size:13px;display:flex;align-items:center;justify-content:center;flex:none}
.sec-h{display:flex;justify-content:space-between;align-items:baseline}
.link{color:var(--blue);font-weight:600;font-size:14px}
.divider{height:1px;background:var(--line);flex:none}
.toast{position:absolute;left:20px;right:20px;background:var(--ink);color:#fff;border-radius:16px;padding:14px 16px;display:flex;gap:10px;align-items:center;font-weight:500;font-size:14px}
.notice{display:flex;gap:12px;align-items:flex-start;padding:14px 16px;border-radius:16px;background:var(--pend-t);color:var(--ink);font-size:14px}
.notice .ic{color:var(--pend-ink)}
.bn{height:84px;flex:none;background:#fff;border-top:1px solid var(--line);display:flex;align-items:flex-start;justify-content:space-around;padding:8px 8px 0}
.bn a{width:68px;display:flex;flex-direction:column;align-items:center;gap:2px;font-size:12px;font-weight:600;color:var(--muted);padding-top:4px;position:relative}
.bn a.on{color:var(--blue)}
.bn a.on .ic{stroke-width:2.2}
.bn a.post .plus{width:48px;height:48px;border-radius:24px;background:var(--blue);color:#fff;display:flex;align-items:center;justify-content:center;margin-top:-14px;box-shadow:0 4px 10px rgba(42,87,147,.35)}
.bn a.post{color:var(--blue)}
.bn .badge{top:0;right:14px}
.t-ad{background:var(--peach);color:var(--ink)}
.t-re{background:var(--rev-t);color:var(--blue)}
.qrow{display:flex;align-items:center;gap:8px;min-height:52px;padding:6px 6px 6px 16px;border-radius:26px;border:1.5px solid var(--edge);background:#fff;font-size:14px}
.qrow span{flex:1;min-width:0}
.mini{width:44px;height:44px;border-radius:22px;display:flex;align-items:center;justify-content:center;color:var(--blue);flex:none}

.btn-pe{background:var(--peach);color:#252525;border-color:var(--peach)}
.t-pe{background:#FFF1D6;color:#252525}

.flash{margin:0 20px;padding:12px 16px;border-radius:14px;background:#E8EEF6;color:var(--blue);font-weight:600;font-size:14px}
.flash.bad,.notice.bad{background:var(--red-t);color:var(--red-ink)}
form{margin:0}
button.btn,button.chip{font-family:inherit}
.btn:focus-visible,.input:focus-visible,.chip:focus-visible,.rc:focus-within,.opt:focus-within,a:focus-visible{outline:3px solid #9DB8DD;outline-offset:2px}
.input:focus{border-color:var(--blue)}
.field .msg{margin-top:2px}
.input[type=file]{height:auto;padding:12px 18px;border-radius:20px;font-size:14px}
.input[type=date]{min-height:52px}
a.chip,button.chip{cursor:pointer}
.cover{width:100%;height:300px;object-fit:cover;display:block;background:var(--gray)}
.thumbs{display:flex;gap:8px;overflow-x:auto}
.thumbs img{width:64px;height:64px;border-radius:12px;object-fit:cover;flex:none}
.avimg{border-radius:50%;object-fit:cover;flex:none;border:2px solid var(--blue);display:block}
.grid2{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));gap:14px 16px}
.span2{grid-column:span 2}
.statrow{display:flex;gap:12px}
.choice{display:flex;flex-wrap:wrap;gap:8px}
.choice label{cursor:pointer;position:relative}
.choice input{position:absolute;opacity:0;pointer-events:none}
.choice span{height:40px;padding:0 16px;border-radius:20px;background:#fff;border:1.5px solid var(--edge);font-weight:600;font-size:14px;display:inline-flex;align-items:center}
.choice input:checked+span{background:var(--blue);border-color:var(--blue);color:#fff}
.choice input:focus-visible+span{outline:3px solid #9DB8DD;outline-offset:2px}
.err-text{color:var(--red-ink);font-size:13px;font-weight:500}
.sr{position:absolute;width:1px;height:1px;overflow:hidden;clip:rect(0,0,0,0)}
/* ===== Desktop website layout ===== */
html{scroll-behavior:smooth}
body{background:#F6F7F9;font-size:15px;line-height:1.5}
.site{min-height:100vh;display:flex;flex-direction:column}
.top{position:sticky;top:0;z-index:20;background:#fff;border-bottom:1px solid var(--line)}
.top .in{max-width:1240px;margin:0 auto;padding:0 32px;min-height:68px;display:flex;align-items:center;gap:24px}
.logo{display:flex;align-items:center;gap:10px;font:700 20px -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:var(--blue);white-space:nowrap}
.logo .mark{width:38px;height:38px;border-radius:50%;background:var(--blue);color:#fff;display:flex;align-items:center;justify-content:center}
.logo .mark .ic{width:20px;height:20px}
.menu{display:flex;gap:2px;flex:1;flex-wrap:wrap}
.menu a{padding:9px 14px;border-radius:20px;font-weight:600;font-size:14px;color:var(--muted);white-space:nowrap}
.menu a:hover{background:var(--gray);color:var(--ink)}
.menu a.on{background:var(--rev-t);color:var(--blue)}
.who{display:flex;align-items:center;gap:12px}
.who-link{display:flex;align-items:center;gap:8px;font-weight:600;font-size:14px;padding:4px 10px 4px 4px;border-radius:24px}
.who-link:hover,.who-link.on{background:var(--rev-t)}
.who .btn-sm{height:38px}
.page{width:100%;max-width:1240px;margin:0 auto;padding:30px 32px 64px;display:flex;flex-direction:column;gap:22px}
.pagehead{display:flex;align-items:center;gap:14px}
.pagehead h1{margin:0;font:700 32px/1.2 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif}
.main{display:flex;flex-direction:column;gap:22px;min-width:0}
.flash{margin:0;padding:13px 18px}
.cards{display:grid;grid-template-columns:repeat(auto-fill,minmax(360px,1fr));gap:18px}
.cards .card{height:100%}
.cards2{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));gap:22px;align-items:start}
.cols2{display:grid;grid-template-columns:minmax(0,1fr) minmax(0,1fr);gap:28px;align-items:start}
.col-stack{display:flex;flex-direction:column;gap:20px;min-width:0}
.fgrid{display:grid;grid-template-columns:repeat(2,minmax(0,1fr));gap:20px 26px;align-items:start}
.fgrid > .grid2,.fgrid > .field:has(textarea),.fgrid > .field:has(input[type=file]),.fgrid > .opt,.fgrid > .hint,.fgrid > .notice{grid-column:1/-1}
.fgrid > .btn,.fgrid > .btnrow{grid-column:1/-1;justify-self:start;width:auto;min-width:240px}
.cards2 .card,.cols2 .card{min-width:0}
.qgrid{display:grid;grid-template-columns:repeat(auto-fill,minmax(190px,1fr));gap:16px}
.tile{display:flex;flex-direction:column;gap:8px;padding:20px;border-radius:20px;border:1px solid var(--line);background:#fff;box-shadow:0 1px 2px rgba(37,37,37,.05),0 6px 14px rgba(37,37,37,.05);min-height:120px;transition:transform .12s,box-shadow .12s}
.tile:hover{transform:translateY(-2px);box-shadow:0 8px 20px rgba(37,37,37,.10)}
.tile .ic{color:var(--blue);width:28px;height:28px}
.sub{font-size:13px;color:var(--muted)}
.cover{height:440px;border-radius:24px;width:100%;object-fit:cover}
.heroimg{margin:0}
.thumbs img{width:88px;height:88px}
.bigph{height:340px;border-radius:24px}
.bigph .ic{width:64px;height:64px}
.q{flex-direction:row;align-items:center;justify-content:space-between;gap:24px;padding:8px 0;border-bottom:1px solid var(--line)}
.q:last-child{border-bottom:0}
.q .qt{flex:1;font-weight:500;font-size:15px}
.scale{display:flex;gap:6px;width:340px;flex:none}
.rc{min-height:42px}
.table{width:100%;border-collapse:collapse;font-size:14px}
.table td{padding:9px 0;border-bottom:1px solid var(--line);vertical-align:top}
.table td:last-child{text-align:right;font-weight:600;white-space:nowrap;padding-left:14px}
.list{margin:0;padding-left:20px;display:flex;flex-direction:column;gap:6px;font-size:14px}
.bar{height:8px;border-radius:4px;background:var(--gray);overflow:hidden}
.bar i{display:block;height:100%;background:var(--blue);border-radius:4px}
.scorerow{display:flex;flex-direction:column;gap:6px}
.scorerow .top{display:flex;justify-content:space-between;font-size:14px}
.btnrow{display:flex;gap:12px;flex-wrap:wrap}
.btnrow .btn{flex:0 1 auto;min-width:190px}
a.btn{text-decoration:none}
select.input{padding-right:40px}
.seg{max-width:360px}
.confirm{max-width:520px;margin:32px auto;flex:none}
.confirm .stack{max-width:360px}
.notice{max-width:900px}
.intro{max-width:860px}
/* login / register */
.split{min-height:100vh;display:grid;grid-template-columns:minmax(0,1fr) minmax(0,1fr)}
.split .left{display:flex;flex-direction:column;justify-content:center;align-items:flex-start;gap:18px;padding:64px 72px;color:#fff}
.split .bigname{margin:0;font:700 46px/1.1 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif}
.split .tagline{font-size:19px;opacity:.9}
.split .points{margin:10px 0 0;padding-left:20px;display:flex;flex-direction:column;gap:10px;font-size:16px;opacity:.92}
.split .right{display:flex;align-items:center;justify-content:center;padding:48px 40px;background:#fff}
.split .box{width:100%;max-width:560px;display:flex;flex-direction:column;gap:18px}
.split .flash{margin:0}
@media (max-width:980px){
  .cols2,.cards2{grid-template-columns:1fr}
  .split{grid-template-columns:1fr}
  .split .left{padding:36px 28px}
  .q{flex-direction:column;align-items:stretch;gap:8px}
  .scale{width:100%}
  .cover{height:300px}
}
@media (max-width:640px){
  .fgrid{grid-template-columns:1fr}
  .top .in{padding:10px 16px}
  .page{padding:20px 16px 48px}
}

/* ===== Modern theme (visual layer only) ===== */
:root{--warm:#FBF7F0;--line:#ECE7DE;--edge:#D9D3C7;--peach-t:#FFF3DD}
body{background:var(--warm)}
.top{border-bottom:0;box-shadow:0 1px 0 var(--line)}
.top .in{min-height:72px}
.logo .mark{background:var(--peach);color:var(--blue)}
.menu a{border-radius:8px;padding:10px 13px}
.menu a:hover{background:#F3EEE5;color:var(--ink)}
.menu a.on{background:transparent;color:var(--blue);border-radius:0;box-shadow:inset 0 -3px 0 var(--peach)}
.who-link:hover,.who-link.on{background:#F3EEE5}
.btn{height:46px;border-radius:12px;font-size:15px;transition:background .15s,box-shadow .15s}
.btn-sm{height:38px;border-radius:10px;font-size:14px;padding:0 16px}
.btn-p:hover{background:#234a80}
.btn-s:hover{background:var(--rev-t)}
.btn-pe{background:var(--peach);border-color:var(--peach);color:var(--ink)}
.btn-pe:hover{background:#f5ae42}
.input{height:46px;border-radius:12px;border:1.5px solid var(--edge);padding:0 14px}
.input:focus{border-color:var(--blue);box-shadow:0 0 0 3px rgba(42,87,147,.14)}
.textarea{border-radius:12px;padding:12px 14px}
.select{background-position:right 14px center}
.chip,.choice span{border-radius:10px;border-color:var(--edge)}
.opt{border-radius:12px;border-color:var(--edge)}
.rc{border-radius:10px;border-color:var(--edge)}
.card{border-radius:16px;border:1px solid var(--line);box-shadow:0 1px 2px rgba(37,37,37,.04),0 4px 14px rgba(37,37,37,.04)}
.soft{border-radius:14px;background:#F3EEE5}
.tag{border-radius:8px;background:#F3EEE5}
.t-ad{background:var(--peach)}
.pagehead h1{font-size:28px}
.h1{font-size:26px}
.cards{grid-template-columns:repeat(auto-fill,minmax(270px,1fr));gap:20px}
.acard{flex-direction:column;gap:0;padding:0;overflow:hidden;transition:transform .15s,box-shadow .15s}
.acard:hover{transform:translateY(-2px);box-shadow:0 10px 24px rgba(37,37,37,.10)}
.acard .ph,.acard .ph-ph{width:100%!important;height:200px!important;border-radius:0!important}
.acard .info{padding:14px 16px 16px;display:flex;flex-direction:column;gap:6px;flex:1}
.cover{border-radius:16px;height:420px}
.bigph{border-radius:16px}
.tile{border-radius:16px;min-height:104px;padding:18px}
.tile .ic{background:var(--peach-t);color:var(--blue);padding:6px;width:36px;height:36px;border-radius:10px;box-sizing:border-box;stroke-width:2}
.notice{border-radius:12px}
.flash{border-radius:12px}
/* landing hero */
.hero2{display:grid;grid-template-columns:minmax(0,1.05fr) minmax(0,.95fr);gap:48px;align-items:center;background:var(--peach-t);border-radius:24px;padding:48px 52px}
.hero2 .eyebrow{display:inline-flex;align-self:flex-start;padding:5px 12px;border-radius:8px;background:#fff;color:var(--blue);font-weight:600;font-size:13px;border:1px solid var(--line)}
.hero2 h1{margin:0;font:700 40px/1.15 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:var(--ink)}
.hero2 h1 em{font-style:normal;color:var(--blue)}
.hero2 p{margin:0;color:#4b5058;font-size:16px;max-width:520px}
.hero2 .ctas{display:flex;gap:12px;flex-wrap:wrap;margin-top:6px}
.hero2 .ctas .btn{min-width:170px}
.hero2 .stat{display:flex;gap:28px;margin-top:10px}
.hero2 .stat b{display:block;font-size:24px;color:var(--blue)}
.hero2 .stat span{font-size:13px;color:var(--muted)}
.hero2 .pic{position:relative;border-radius:20px;overflow:hidden;aspect-ratio:4/3.4;background:var(--blue);display:flex;align-items:center;justify-content:center;color:#fff;box-shadow:0 12px 30px rgba(42,87,147,.18)}
.hero2 .pic img{width:100%;height:100%;object-fit:cover;display:block}
.hero2 .pic .ic{width:96px;height:96px;stroke-width:1.4;opacity:.9}
.hero2 .cap2{position:absolute;left:16px;bottom:16px;background:#fff;border-radius:12px;padding:10px 14px;font-weight:600;font-size:14px;box-shadow:0 4px 12px rgba(0,0,0,.12)}
.hero2 .cap2 span{display:block;font-weight:400;font-size:12px;color:var(--muted)}
.sec{display:flex;flex-direction:column;gap:14px}
.sec .sech{display:flex;justify-content:space-between;align-items:baseline}
.sec h2{margin:0;font:600 22px/1.25 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif}
.steps{display:grid;grid-template-columns:repeat(4,minmax(0,1fr));gap:18px}
.stepc{background:#fff;border:1px solid var(--line);border-radius:16px;padding:20px;display:flex;flex-direction:column;gap:8px}
.stepc .num{width:34px;height:34px;border-radius:10px;background:var(--peach);color:var(--ink);font-weight:700;display:flex;align-items:center;justify-content:center}
.stepc b{font-size:16px}.stepc span{font-size:14px;color:var(--muted)}
.own{display:grid;grid-template-columns:minmax(0,1fr) auto;gap:32px;align-items:center;background:var(--blue);color:#fff;border-radius:20px;padding:32px 40px}
.own h2{margin:0 0 6px;font:600 22px/1.25 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:#fff}
.own p{margin:0;opacity:.9;max-width:640px}
/* login / register */
.authbg{position:relative;min-height:100vh;background:#FFF3DD;overflow:hidden;display:flex;flex-direction:column;align-items:center}
.authbg::before{content:'';position:absolute;right:-140px;top:-160px;width:460px;height:460px;border-radius:50%;background:var(--peach);opacity:.35}
.authbg::after{content:'';position:absolute;left:-10%;right:-10%;bottom:-330px;height:420px;border-radius:50% 50% 0 0;background:var(--blue)}
.authbg .logo{position:relative;z-index:1;margin:28px 0 0}
.authcard{position:relative;z-index:1;width:calc(100% - 32px);max-width:480px;margin:32px 0 72px;background:#fff;border-radius:20px;padding:34px 36px;box-shadow:0 14px 40px rgba(37,37,37,.14);display:flex;flex-direction:column;gap:16px}
.authcard.wide{max-width:780px}
.authcard .sub2{margin:-8px 0 0;color:var(--muted);font-size:14px}
.authcard .flash{margin:0}
.authpoints{position:relative;z-index:1;list-style:none;margin:-40px 16px 56px;padding:10px 18px;background:rgba(255,255,255,.9);border-radius:12px;display:flex;gap:10px 22px;flex-wrap:wrap;justify-content:center;color:#4b5058;font-size:13px;max-width:900px}
.authpoints li::before{content:'✓  ';font-weight:700;color:var(--blue)}
@media (max-width:980px){.hero2{grid-template-columns:1fr;padding:32px}.steps{grid-template-columns:repeat(2,minmax(0,1fr))}.own{grid-template-columns:1fr}}

""";

    static final String EXTRA = """
/* ===== v3: logo, hero, split auth, filters, footer ===== */
.logo .mark{width:50px;height:40px;border-radius:0;background:url(data:image/png;base64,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) center/contain no-repeat}
.logo .mark .ic{display:none}
.logo.wl{color:#fff}
.logo.wl .mark{background-image:url(data:image/png;base64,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)}
.hero2{background:#fff;border:1px solid var(--line);box-shadow:0 8px 30px rgba(37,37,37,.06);padding:44px 56px;overflow:hidden}
.hero2 .pic{aspect-ratio:auto;height:470px;background:transparent;box-shadow:none;border-radius:0;overflow:visible;align-items:flex-end;justify-content:center}
.hero2 .pic::before{content:'';position:absolute;right:0;left:0;bottom:0;top:34px;border-radius:230px 230px 24px 24px;background:var(--peach)}
.hero2 .pic .frame{position:relative;width:78%;height:100%;margin-bottom:0;border-radius:230px 230px 24px 24px;overflow:hidden;background:var(--blue);display:flex;align-items:center;justify-content:center;box-shadow:0 14px 34px rgba(42,87,147,.22)}
.hero2 .pic img{width:100%;height:100%;object-fit:cover}
.hero2 .cap2{color:var(--ink);left:0;bottom:26px;z-index:2;display:flex;align-items:center;gap:10px}
.hero2 .cap2 span.ok{display:flex;font-size:inherit;width:30px;height:30px;border-radius:50%;background:var(--ok-t);color:var(--ok-ink);display:flex;align-items:center;justify-content:center}
.hero2 .cap2 .ok .ic{width:16px;height:16px;stroke-width:2.6;opacity:1}
.hero2 .badge2{position:absolute;right:6px;top:10px;z-index:2;background:#fff;border-radius:12px;padding:9px 14px;font-weight:600;font-size:13px;box-shadow:0 4px 12px rgba(0,0,0,.12);color:var(--blue)}
.hero2 .eyebrow{background:var(--peach-t);border-color:transparent}
.filterbar{display:flex;flex-wrap:wrap;gap:16px 26px;align-items:flex-end}
.filterbar>.field:first-child{flex:1 1 340px}
.filterbar #q{padding-left:42px;background:#fff url("data:image/svg+xml;utf8,<svg xmlns='http://www.w3.org/2000/svg' width='18' height='18' fill='none' stroke='%236B7280' stroke-width='2' stroke-linecap='round'><circle cx='8' cy='8' r='6'/><path d='M13 13l4 4'/></svg>") no-repeat 14px center}
.filterbar .opt{min-height:44px;flex:none;padding:8px 14px}
.filterbar .btnrow{margin-left:auto}
.filterbar .btnrow .btn{min-width:0}
.authbg2{position:relative;min-height:100vh;background:#F4F1EB;display:flex;align-items:center;justify-content:center;padding:40px 24px;overflow:hidden}
.authbg2::before{content:'';position:absolute;right:-120px;top:-150px;width:420px;height:420px;border-radius:50%;background:var(--peach)}
.authbg2::after{content:'';position:absolute;left:-90px;bottom:-130px;width:300px;height:300px;border-radius:50%;background:#DDE6F2}
.authsplit{position:relative;z-index:1;width:100%;max-width:1020px;display:grid;grid-template-columns:minmax(0,5fr) minmax(0,7fr);background:#fff;border-radius:20px;overflow:hidden;box-shadow:0 20px 50px rgba(37,37,37,.14)}
.authsplit.wide{max-width:1160px;grid-template-columns:minmax(0,4fr) minmax(0,8fr)}
.authleft{position:relative;background:var(--blue);color:#fff;padding:34px 38px;display:flex;flex-direction:column;gap:16px;overflow:hidden}
.authleft::before{content:'';position:absolute;left:-80px;bottom:-110px;width:200px;height:200px;border-radius:50%;background:var(--peach);opacity:.9}
.authleft::after{content:'';position:absolute;right:34px;top:96px;width:46px;height:46px;background:rgba(255,255,255,.14);transform:rotate(45deg);border-radius:8px}
.authleft>*{position:relative;z-index:1}
.authleft .grow{flex:1;min-height:20px}
.authleft h2{margin:0;font:700 32px/1.15 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif}
.authleft .tg{opacity:.92;font-size:15px}
.authleft ul{margin:0;padding-left:18px;display:flex;flex-direction:column;gap:8px;font-size:14px;opacity:.95}
.authleft .btn{align-self:flex-start;background:transparent;color:#fff;border-color:#fff;min-width:190px;margin-bottom:56px}
.authleft .btn:hover{background:rgba(255,255,255,.14)}
.authright{padding:44px 52px;display:flex;flex-direction:column;justify-content:center;gap:16px;min-width:0}
.authright .flash{margin:0}
.authright .sub2{margin:0;color:var(--muted);font-size:14px;text-align:center}
.sec>.qgrid{grid-template-columns:repeat(6,minmax(0,1fr))}
.col-stack>.qgrid{grid-template-columns:repeat(3,minmax(0,1fr));gap:12px}
.col-stack>.qgrid .tile{min-height:0;padding:14px}
.cards.wide{grid-template-columns:repeat(auto-fill,minmax(400px,1fr))}
.confirm{max-width:480px;margin:36px auto;background:#fff;border:1px solid var(--line);border-radius:16px;padding:30px 32px;box-shadow:0 4px 14px rgba(37,37,37,.06);display:flex;flex-direction:column;gap:12px}
.formcard{padding:30px 34px;max-width:980px;display:flex;flex-direction:column}
.fsec{display:flex;flex-direction:column;gap:18px;padding-bottom:26px;margin-bottom:26px;border-bottom:1px solid var(--line)}
.fsec h3{margin:0;font:600 17px/1.3 -apple-system,BlinkMacSystemFont,"SF Pro Display","SF Pro Text","Helvetica Neue",Arial,sans-serif;color:var(--blue)}
.formfoot{display:flex;gap:12px}
.formfoot .btn{min-width:200px}
.formfoot .btn-s{min-width:120px}
.foot{background:#fff;border-top:1px solid var(--line);margin-top:auto}
.foot .in{max-width:1240px;margin:0 auto;padding:26px 32px;display:flex;align-items:center;gap:28px;flex-wrap:wrap;font-size:14px;color:var(--muted)}
.foot .logo{font-size:17px}
.foot .logo .mark{width:40px;height:32px}
.foot .links{display:flex;gap:18px;flex:1}
.foot .links a{font-weight:600}.foot .links a:hover{color:var(--blue)}
@media (max-width:1100px){.sec>.qgrid{grid-template-columns:repeat(3,minmax(0,1fr))}}
@media (max-width:980px){.authsplit,.authsplit.wide{grid-template-columns:1fr}.authright{padding:32px 24px}.hero2{padding:28px}.hero2 .pic{height:360px}}
""";


    static final String PROFILE = """
/* ---- avatars ---- */
.av.xs{width:26px;height:26px;font-size:10px}
.av.md{width:52px;height:52px;font-size:18px}
.av.xl{width:120px;height:120px;font-size:40px}
.avimg.xs{border-width:1.5px}
/* ---- clickable card: whole card opens the animal, byline opens the poster ---- */
.acard{position:relative}
.acard .stretch{position:absolute;inset:0;z-index:1;border-radius:inherit}
.acard .byline{position:relative;z-index:2;display:flex;align-items:center;gap:8px;margin-top:6px;padding-top:10px;border-top:1px solid var(--line);font-size:13px;color:var(--muted)}
.acard .byline b{color:var(--ink);font-weight:600}
.acard .byline:hover b{color:var(--blue);text-decoration:underline}
/* ---- poster card on Animal Details ---- */
.posterlink{display:flex;align-items:center;gap:14px;padding:6px 0 12px;margin-bottom:6px;border-bottom:1px solid var(--line)}
.posterlink span{display:flex;flex-direction:column}
.posterlink b{font-size:17px;font-weight:600}
.posterlink small{color:var(--blue);font-size:13px;font-weight:500}
.posterlink:hover b{color:var(--blue)}
/* ---- profile header ---- */
.profilehead{display:flex;gap:28px;padding:28px;align-items:flex-start;border-top:6px solid var(--peach)}
.ph-main{display:flex;flex-direction:column;gap:10px;min-width:0;flex:1}
.bio{margin:0;line-height:1.55;font-size:16px;white-space:pre-line;overflow-wrap:anywhere}
.chips{display:flex;flex-wrap:wrap;gap:8px}
.chipx{display:inline-flex;gap:6px;align-items:center;padding:7px 14px;border-radius:999px;background:var(--rev-t);color:var(--blue);font-size:14px}
.chipx b{font-weight:600}
a.chipx:hover{background:var(--blue);color:#fff}
.picrow{display:flex;gap:24px;align-items:center}
.warn{padding:14px 16px;border-radius:14px;background:var(--peach-t);border:1px solid var(--peach);color:#5a3d06;font-size:14px;line-height:1.5;margin-bottom:12px}
/* ---- CSS-only photo viewer (:target) ---- */
.zoom{position:relative;display:block;cursor:zoom-in}
.zoomhint{position:absolute;left:14px;bottom:14px;padding:6px 12px;border-radius:999px;background:rgba(37,37,37,.7);color:#fff;font-size:13px}
.thumbs a{flex:none;border-radius:12px;display:block}
.thumbs a:hover img{outline:3px solid var(--peach)}
.lb{display:none;position:fixed;inset:0;z-index:1000;align-items:center;justify-content:center;background:rgba(10,12,16,.88);padding:56px 24px}
.lb:target{display:flex}
.lb-bg{position:absolute;inset:0;cursor:zoom-out}
.lb img{position:relative;z-index:1;width:min(94vw,1200px);height:84vh;object-fit:contain;border-radius:14px;background:transparent}
.lb-x{position:absolute;z-index:3;top:18px;right:22px;display:flex;align-items:center;gap:8px;height:46px;padding:0 18px 0 16px;border-radius:999px;background:#fff;color:#252525;font-size:20px;font-weight:700;box-shadow:0 4px 18px rgba(0,0,0,.35)}
.lb-x span{font-size:15px;font-weight:600}
.lb-x:hover{background:var(--peach)}
.lb-nav{position:absolute;z-index:3;top:50%;transform:translateY(-50%);width:52px;height:52px;border-radius:50%;background:rgba(255,255,255,.92);color:#252525;display:flex;align-items:center;justify-content:center;font-size:34px;line-height:1;padding-bottom:4px}
.lb-nav:hover{background:var(--peach)}
.lb-prev{left:20px}.lb-next{right:20px}
.lb-count{position:absolute;z-index:3;bottom:20px;left:50%;transform:translateX(-50%);color:#fff;font-size:14px;background:rgba(255,255,255,.18);padding:5px 14px;border-radius:999px}
@media(max-width:720px){.profilehead{flex-direction:column;padding:20px}.picrow{flex-direction:column;align-items:flex-start}.lb-x span{display:none}.lb-x{padding:0;width:46px;justify-content:center}}
""";

    static final String CSS = String.join("", BASE, EXTRA, PROFILE);
}
