package adoption.web;

/* The CSS of the website. Served at /css/furever.css */
final class Styles {
    private Styles() {}

    static final String CSS = """
:root{--bg:#FFFFFF;--ink:#252525;--muted:#6B7280;--line:#E9EAEC;--edge:rgba(107,114,128,.45);--blue:#2A5793;--peach:#FFBD59;--gray:#E9EAEC;--ok-t:#E3F3E7;--ok-ink:#1E6B3A;--pend-t:#FFF1D6;--pend-ink:#6B470A;--rev-t:#E3ECF8;--red:#A23A2A;--red-t:#F8E3DE;--red-ink:#86291C}
*{box-sizing:border-box}
body{margin:0;font-family:-apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;color:var(--ink);background:var(--bg)}
a{color:inherit;text-decoration:none}
button,input,select,textarea{font-family:inherit;color:var(--ink)}
.scr{position:relative;display:flex;flex-direction:column;background:var(--bg);overflow:hidden;font-size:15px;line-height:1.45}
.safe{height:44px;flex:none}
.body{flex:1;min-height:0;padding:0 20px;display:flex;flex-direction:column;gap:16px;overflow:hidden}
.row{display:flex;align-items:center}.col{display:flex;flex-direction:column}
.g4{gap:4px}.g6{gap:6px}.g8{gap:8px}.g12{gap:12px}.g16{gap:16px}.g20{gap:20px}.g24{gap:24px}
.sb{justify-content:space-between}.jc{justify-content:center}.ae{align-items:flex-end}.as{align-items:flex-start}.f1{flex:1;min-width:0}.wrap{flex-wrap:wrap}.tc{text-align:center}.none{flex:none}
.h1{font:700 28px/1.2 -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;margin:0}.h2{font:600 22px/1.25 -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;margin:0}.h3{font:600 17px/1.3 -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;margin:0}.h4{font:600 15px/1.3 -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;margin:0}
.sm{font-size:13px;color:var(--muted)}.m{color:var(--muted)}.b{font-weight:600}.lbl{font-size:13px;font-weight:600;color:var(--ink)}
.cap{font-size:12px;font-weight:600;text-transform:uppercase;letter-spacing:.08em;color:var(--muted)}
.ic{width:24px;height:24px;fill:none;stroke:currentColor;stroke-width:1.8;stroke-linecap:round;stroke-linejoin:round;flex:none}.ic16{width:16px;height:16px}.ic20{width:20px;height:20px}
.btn{height:52px;border-radius:26px;display:flex;align-items:center;justify-content:center;gap:8px;font:600 16px -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;border:1.5px solid transparent;padding:0 24px;cursor:pointer;background:none;white-space:nowrap}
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
.chip{height:40px;padding:0 16px;border-radius:20px;background:#fff;border:1.5px solid var(--edge);font:600 14px -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;display:inline-flex;align-items:center;gap:6px;white-space:nowrap;flex:none}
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
.av{width:44px;height:44px;border-radius:50%;background:var(--gray);color:var(--blue);font:700 15px -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;display:flex;align-items:center;justify-content:center;border:2px solid var(--blue);flex:none}
.av.lg{width:88px;height:88px;font-size:30px}.av.sm{width:40px;height:40px;font-size:14px}
.iconbtn{width:44px;height:44px;border-radius:22px;background:#fff;border:1px solid var(--line);display:flex;align-items:center;justify-content:center;position:relative;flex:none;color:var(--ink)}
.badge{position:absolute;top:-2px;right:-2px;min-width:18px;height:18px;border-radius:9px;background:var(--peach);color:var(--ink);font-size:11px;font-weight:700;display:flex;align-items:center;justify-content:center;padding:0 4px}
.appbar{height:56px;display:flex;align-items:center;gap:8px;padding:0 16px;flex:none}
.appbar .ttl{flex:1;font:600 18px -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;text-align:center;margin:0}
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
.seg a{flex:1;height:38px;border-radius:19px;display:flex;align-items:center;justify-content:center;font:600 14px -apple-system,BlinkMacSystemFont,'SF Pro Text','SF Pro Display','Helvetica Neue',Arial,sans-serif;color:var(--muted)}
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
.logo{display:flex;align-items:center;gap:10px;font:700 20px -apple-system,BlinkMacSystemFont,'SF Pro Display','Helvetica Neue',Arial,sans-serif;color:var(--blue);white-space:nowrap}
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
.pagehead h1{margin:0;font:700 32px/1.2 -apple-system,BlinkMacSystemFont,'SF Pro Display','Helvetica Neue',Arial,sans-serif}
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
.split .bigname{margin:0;font:700 46px/1.1 -apple-system,BlinkMacSystemFont,'SF Pro Display','Helvetica Neue',Arial,sans-serif}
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
""";
}
