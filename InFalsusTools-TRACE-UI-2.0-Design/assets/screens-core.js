/* TRACE UI 2.0 — cover, design system, IA, overview screens */
(function () {
  var F = window.Falsus;
  var ic = F.icon, logo = F.logo;
  var IMG = './assets/img/';
  F.IMG = IMG;

  F.diff = function (d) {
    var map = { forbidden: 'FORBIDDEN', ultimate: 'ULTIMATE', evolved: 'EVOLVED', minimal: 'MINIMAL' };
    return '<span class="diff diff--' + d + '">' + map[d] + '</span>';
  };
  F.grade = function (g) {
    var cls = g === 'EX+' ? '' : (g === 'AA' ? ' grade--aa' : '');
    return '<span class="grade' + cls + '">' + g + '</span>';
  };
  F.track = [
    { file: 'trajectoryofhope', title: 'Trajectory of Hope', artist: 'Nhato', diff: 'forbidden', c: 14.8, score: '99,482,160', pot: '16.5412', grade: 'EX+', when: '刚刚' },
    { file: 'cyaegha', title: 'Cyaegha', artist: 'USAO', diff: 'forbidden', c: 14.6, score: '99,214,800', pot: '16.2070', grade: 'EX+', when: '12 分钟前' },
    { file: 'chronomia', title: 'Chronomia', artist: 'Lime', diff: 'ultimate', c: 14.5, score: '98,941,200', pot: '15.9710', grade: 'EX+', when: '今天 16:20' },
    { file: 'elysium', title: 'Elysium', artist: 'Zekk', diff: 'evolved', c: 14.2, score: '98,730,100', pot: '15.5650', grade: 'EX', when: '今天 15:42' },
    { file: 'alamode', title: 'Alamode', artist: 'RiraN', diff: 'evolved', c: 14.1, score: '98,412,600', pot: '15.3060', grade: 'EX', when: '今天 14:08' },
    { file: 'latentduality', title: 'Latent Duality', artist: 'Feryquitous', diff: 'ultimate', c: 13.9, score: '97,860,000', pot: '14.8530', grade: 'EX', when: '昨天 22:31' },
    { file: 'rainshower', title: 'Rainshower', artist: 'void (Mournfinale)', diff: 'minimal', c: 13.7, score: '97,520,000', pot: '14.5400', grade: 'EX', when: '昨天 21:05' },
    { file: 'chronophobia', title: 'Chronophobia', artist: '3R2', diff: 'forbidden', c: 13.6, score: '96,980,000', pot: '14.2600', grade: 'EX', when: '昨天 20:14' },
    { file: 'worldender', title: 'World Ender', artist: 'Sakuzyo', diff: 'ultimate', c: 13.4, score: '96,720,400', pot: '13.9400', grade: 'EX', when: '12-23 19:40' },
    { file: 'vesper', title: 'Vesper', artist: 'xi', diff: 'minimal', c: 13.2, score: '96,410,000', pot: '13.6200', grade: 'AA', when: '12-23 18:12' }
  ];

  /* ------------------------------------------------------------------ COVER */
  F.cover = function () {
    var bars = [34, 48, 40, 62, 55, 74, 58, 82, 70, 92, 66, 80, 56, 88, 72, 96, 64, 84, 76, 90, 68, 98, 78, 86];
    return [
      '<section class="cover" id="cover">',
      '<div class="cover__grid"></div><div class="cover__glow"></div>',
      '<svg class="cover__beam" viewBox="0 0 520 900" fill="none" preserveAspectRatio="none"><path d="M380 0 90 900M450 0 260 900M520 0 420 900" stroke="rgba(62,139,255,.1)" stroke-width="1"/><path d="M410 0 160 900" stroke="rgba(255,59,78,.16)" stroke-width="1"/></svg>',
      '<div class="cover__top"><span>IN FALSUS TOOLS <b>/</b> UI REDESIGN PROPOSAL</span><span>DESIGN SYSTEM <b>TRACE 2.0</b> · 2026.12</span></div>',
      '<div class="cover__body">',
      '<div class="cover__copy">',
      '<div class="cover__eyebrow"><i></i> PLAYER GROWTH OS · NOT A RESKIN</div>',
      '<h1 class="cover__title"><span class="l1">TRACE</span><span class="l2">UI <em>2.0</em></span></h1>',
      '<div class="cover__sub"><h2>轨迹终端</h2><span class="rule"></span><span>THE TRACE INTERFACE</span></div>',
      '<p class="cover__desc">为 <b>In Falsus Tools</b> 重新设计的整套界面。从“工具集合”进化为<b>玩家成长仪表</b>：把每一次 Dive 的输入、判定与潜力，读成一条清晰、可追踪的轨迹。</p>',
      '<div class="cover__tags"><span class="chip chip--red"><i></i>RED / BLUE DUALITY</span><span class="chip">TELEMETRY LANGUAGE</span><span class="chip chip--blue"><span class="theme-only-dark">LOW-LIGHT GLASS</span><span class="theme-only-light">PAPER-WHITE GLASS</span></span><span class="chip chip--mint">PLAYER FIRST</span></div>',
      '<div class="cover__cta"><a href="#foundations">' + ic('layers') + ' 进入设计系统</a><a href="#ia">' + ic('grid') + ' 查看信息架构</a><a href="#screen-home">' + ic('monitor') + ' 浏览 14 屏</a></div>',
      '</div>',
      '<div class="cover__art">',
      '<svg class="prism" viewBox="0 0 560 520" fill="none">',
      '<defs><linearGradient id="cpg" x1="0" y1="0" x2="1" y2="1"><stop stop-color="#FF3B4E"/><stop offset="1" stop-color="#3E8BFF"/></linearGradient><linearGradient id="cpr" x1="0" y1="1" x2="1" y2="0"><stop stop-color="#FF3B4E" stop-opacity="0"/><stop offset="1" stop-color="#FF3B4E" stop-opacity=".5"/></linearGradient></defs>',
      '<g opacity=".8"><path d="M272 36 474 152v232L272 500 70 384V152L272 36Z" stroke="url(#cpg)" stroke-width="1.2"/><path d="M272 84 430 176v184L272 452 114 360V176L272 84Z" stroke="rgba(236,240,246,.2)" stroke-width="1"/><path d="M272 134 388 201v134L272 402 156 335V201L272 134Z" stroke="rgba(255,59,78,.35)" stroke-width="1"/></g>',
      '<g stroke="rgba(236,240,246,.07)" stroke-width="1"><path d="M0 260h560M280 0v520M120 120l320 280M440 120 120 400"/></g>',
      '<path d="M0 388 272 232 560 396" stroke="url(#cpg)" stroke-width="1.5"/><path d="M0 404 272 248 560 412" stroke="url(#cpr)" stroke-width="1"/>',
      '<g fill="none" stroke="url(#cpg)" stroke-width="1.2"><circle cx="272" cy="260" r="86" opacity=".55"/><circle cx="272" cy="260" r="130" opacity=".28" stroke-dasharray="3 7"/><circle cx="272" cy="260" r="182" opacity=".18"/></g>',
      '<circle cx="272" cy="260" r="5" fill="#FF3B4E"/><circle cx="272" cy="260" r="12" stroke="#FF3B4E" opacity=".45"/>',
      '<g fill="#F2F3EF"><circle cx="70" cy="384" r="3"/><circle cx="474" cy="152" r="3"/><circle cx="114" cy="176" r="2.5" fill="#3E8BFF"/><circle cx="430" cy="360" r="2.5" fill="#3E8BFF"/><circle cx="388" cy="201" r="2.5" fill="#FF3B4E"/></g>',
      '<g font-family="IBM Plex Mono,Consolas,monospace" font-size="8.5" fill="rgba(236,240,246,.42)" letter-spacing="1.4"><text x="18" y="38">TRACE NODE / 07</text><text x="392" y="498">POTENTIAL VECTOR</text><text x="18" y="498">DUALITY // RED · BLUE</text></g>',
      '<g font-family="Exo 2,Segoe UI,sans-serif" fill="rgba(242,243,239,.92)"><text x="212" y="252" font-size="10" letter-spacing="3.5" fill="rgba(236,240,246,.55)">IN FALSUS</text><text x="196" y="286" font-size="33" letter-spacing="2">TRACE UI</text></g>',
      '<g font-family="IBM Plex Mono,Consolas,monospace" font-size="7.5" fill="rgba(236,240,246,.5)" letter-spacing="1.6"><text x="224" y="308">PLAYER GROWTH TERMINAL</text></g>',
      '</svg>',
      '<div class="cover__badge" style="left:14px;top:48px"><i></i>LIVE OVERLAY / 342 × 128</div>',
      '<div class="cover__badge b2" style="left:26px;top:94px">B30 + R10 / 40</div>',
      '<div class="cover__badge b3" style="right:32px;top:64px">LOCAL-FIRST ARCHIVE</div>',
      '<div class="cover__spec"><div class="k"><span>POTENTIAL / DEMO</span><b>LIVE ●</b></div><div class="v">14.27<small>+0.0800</small></div><div class="bars">' + bars.map(function (h) { return '<i style="height:' + h + '%"></i>'; }).join('') + '</div><div class="foot"><span>B30 14.31</span><span>R10 14.11</span><span>SYNCED</span></div></div>',
      '</div></div>',
      '<div class="cover__foot">',
      '<div class="cover__stat"><div class="n">14<small>SCREENS</small></div><div class="l">HIGH-FIDELITY SCREENS / 14 个完整界面</div></div>',
      '<div class="cover__stat"><div class="n">10<small>LIVE</small></div><div class="l">DESIGNED FOR TODAY / 按现有能力设计</div></div>',
      '<div class="cover__stat"><div class="n">04<small>CONCEPT</small></div><div class="l">PLANNED SURFACES / 四个规划模块</div></div>',
      '<div class="cover__stat"><div class="n">01<small>SYSTEM</small></div><div class="l">ONE DESIGN LANGUAGE / 一套设计语言</div></div>',
      '</div>',
      '<div class="cover__scroll"><span>SCROLL TO EXPLORE</span><span>↓</span></div>',
      '</section>'
    ].join('\n');
  };

  /* ------------------------------------------------------------- FOUNDATIONS */
  F.foundations = function () {
    var swatches = [
      { token: 'bg', dark: '#06080B', light: '#EEF0F3', dl: 'BG / VOID', ll: 'BG / PAPER' },
      { token: 'surface', dark: '#0C1016', light: '#F8F9FB', dl: 'SURFACE / 01', ll: 'SURFACE / 01' },
      { token: 'surface-2', dark: '#11161E', light: '#FFFFFF', dl: 'SURFACE / 02', ll: 'SURFACE / 02' },
      { token: 'surface-4', dark: '#1F2835', light: '#E4E9EF', dl: 'SURFACE / 04', ll: 'SURFACE / 04' },
      { token: 'red', dark: '#FF3B4E', light: '#D01F38', dl: 'RED / PRIMARY', ll: 'RED / PRIMARY' },
      { token: 'blue', dark: '#3E8BFF', light: '#1F5FD6', dl: 'BLUE / INFO', ll: 'BLUE / INFO' },
      { token: 'mint', dark: '#3DDC97', light: '#0B7A53', dl: 'MINT / SUCCESS', ll: 'MINT / SUCCESS' },
      { token: 'amber', dark: '#FFB224', light: '#A35A00', dl: 'AMBER / WARNING', ll: 'AMBER / WARNING' }
    ];
    return [
      '<section class="g-section" id="foundations">',
      F.secHead('01', 'DESIGN FOUNDATIONS', '设计系统', '先定义语言，再画界面。所有模块共享同一套颜色、字体、切角与反馈规则。'),
      '<div class="board two">',
      '<div class="panel"><div class="panel__h"><span class="id">A.01</span><h3>色彩 / Color Tokens</h3><span class="en"><span class="theme-only-dark">DARK FIRST · SEMANTIC</span><span class="theme-only-light">DAYLIGHT PROOF · SEMANTIC</span></span></div>',
      '<div class="swatch-grid">' + swatches.map(function (s) { return '<div class="swatch"><i style="background:var(--' + s.token + ')"></i><b data-dark="' + s.dl + '" data-light="' + s.ll + '"></b><span data-dark="' + s.dark + '" data-light="' + s.light + '"></span></div>'; }).join('') + '</div>',
      '<p style="margin-top:12px"><b style="color:var(--red);font-weight:400">60 / 30 / 10 原则：</b><span class="theme-only-dark">60% 近黑底色与留白，30% 冷灰表面与细描边，10% 红蓝强调。红只给“当前 / 主操作 / 最佳”，蓝只给“信息 / 链接 / 预测”，薄荷绿只确认成功，琥珀只提示实验性。</span><span class="theme-only-light">60% 晨雾纸面与留白，30% 纯白表面与浅蓝灰细描边，10% 深红与深蓝强调。红只给“当前 / 主操作 / 最佳”，蓝只给“信息 / 链接 / 预测”，深绿只确认成功，深琥珀只提示实验性。</span></p></div>',
      '<div class="panel"><div class="panel__h"><span class="id">A.02</span><h3>字体 / Typography</h3><span class="en">EXO 2 · NOTO SANS · MONO</span></div>',
      '<div class="type-row"><div class="sample type-d">14.27 <span style="font-size:22px;color:var(--text-2)">PTT</span></div><div class="meta">EXO 2 / DISPLAY / 88</div></div>',
      '<div class="type-row"><div class="sample type-h1">游玩记录 <span style="font-size:12px;color:var(--text-3);font-weight:400">PLAY HISTORIES</span></div><div class="meta">NOTO SANS / H1 / 28 BOLD</div></div>',
      '<div class="type-row"><div class="sample type-body">为每一次 Dive 留下可读的轨迹。</div><div class="meta">NOTO SANS / BODY / 14</div></div>',
      '<div class="type-row"><div class="sample type-mono">B30 14.31 · R10 14.11 · Δ +0.0800</div><div class="meta">MONO / DATA / 11</div></div>',
      '<p style="margin-top:6px">数字永远是主角：潜力值用 Exo 2 大字号并带极轻的红蓝错位，分数、定数、时间用等宽字体并开启 tabular-nums。</p></div>',
      '</div>',
      '<div class="board two" style="margin-top:14px">',
      '<div class="panel"><div class="panel__h"><span class="id">A.03</span><h3>形状与母题 / Motif</h3><span class="en">CUT · HEX · REDACT · GLITCH</span></div>',
      '<div class="motif-row">',
      '<div class="motif"><div class="lbl">01 / CUT CORNER 切角</div><div class="demo"><div class="cutdemo">PLAYABLE / LIVE</div></div></div>',
      '<div class="motif"><div class="lbl">02 / REDACTION 涂黑条</div><div class="demo"><div class="redact"><i></i><i></i><i></i></div></div></div>',
      '<div class="motif"><div class="lbl">03 / CHROMATIC SHIFT 错位</div><div class="demo"><div class="glitch">14.27</div></div></div>',
      '<div class="motif"><div class="lbl">04 / HEX NODE 六边形</div><div class="demo"><div class="hex"></div></div></div>',
      '</div><p style="margin-top:11px">切角只出现在主容器、主按钮与对话框，半径统一 8px；涂黑条只用于标题与关键数值的“档案感”；六边形仅作图标底与装饰节点，不滥用。</p></div>',
      '<div class="panel"><div class="panel__h"><span class="id">A.04</span><h3>反馈与层级 / Interaction</h3><span class="en">ONE SCREEN · ONE RED LINE</span></div>',
      '<div class="comp-row"><button class="btn btn--primary">生成潜力图 ' + ic('arrowRight') + '</button><button class="btn btn--blue">' + ic('upload') + ' 上传数据</button><button class="btn">刷新记录 ' + ic('refresh') + '</button><button class="btn btn--ghost">取消</button></div>',
      '<div class="comp-row" style="margin-top:10px"><span class="chip chip--red"><i></i>LIVE</span><span class="chip chip--blue">BETA</span><span class="chip chip--mint"><i></i>SYNCED</span><span class="chip chip--amber">PLANNED</span><span class="chip">DEMO</span></div>',
      '<div class="comp-row" style="margin-top:10px"><span class="diff diff--forbidden">FORBIDDEN</span><span class="diff diff--ultimate">ULTIMATE</span><span class="diff diff--evolved">EVOLVED</span><span class="diff diff--minimal">MINIMAL</span><span class="grade">EX+</span><span class="grade grade--ex">EX</span><span class="grade grade--aa">AA</span></div>',
      '<div class="rule"></div><div class="token-list">',
      '<div class="token-row"><b>间距 SPACING</b><span class="demo">4 · 8 · 12 · 16 · 24 · 32 · 40</span><span class="val">4PT GRID</span></div>',
      '<div class="token-row"><b>圆角 RADIUS</b><span class="demo">输入框 2px · 卡片 0 · 对话框切角 12px</span><span class="val">R 2 / 0 / 12</span></div>',
      '<div class="token-row"><b>动效 MOTION</b><span class="demo">悬停 140ms · 面板 220ms · 数字滚动 420ms</span><span class="val">EASE-OUT</span></div>',
      '</div><p style="margin-top:8px">主按钮一屏只出现一个红色实心按钮；红色下划线永远标记“当前”；悬停只做轻微提亮与描边，不做夸张位移。</p></div>',
      '</div>',
      '</section>'
    ].join('\n');
  };

  /* ---------------------------------------------------------------- IA BOARD */
  F.ia = function () {
    var cols = [
      ['OVERVIEW / 总览', [['home', '总览 Dashboard', 1, 0], ['modules', '工作台 Modules', 0, 0]]],
      ['CORE LOOP / 核心循环', [['potential-window', '潜力悬浮窗', 0, 0], ['history', '游玩记录', 0, 0], ['onboarding', '首次启动', 0, 0]]],
      ['STUDIO / 记录与表达', [['potential-image', '潜力图生成', 0, 0], ['achievements-image', '成就图生成', 0, 0]]],
      ['COMMUNITY / 社区', [['ranking', '排行榜', 0, 0], ['data-summary', '数据总览', 0, 1]]],
      ['INPUT & TUNING / 规划', [['input-display', '按键显示', 0, 1], ['game-tweak', '游戏调校', 0, 1], ['terminal', '终端', 0, 1]]],
      ['SYSTEM / 系统', [['settings', '设置', 0, 0], ['more', '更多 / 关于', 0, 0]]]
    ];
    return [
      '<section class="g-section" id="ia">',
      F.secHead('02', 'INFORMATION ARCHITECTURE', '信息架构', '按玩家真实动线重组：查看状态 → 回看记录 → 生成分享 → 对照社区 → 调整工具。未实现模块保留入口并明确标记“规划中”。'),
      '<div class="ia-wrap">',
      '<div class="ia">',
      '<div class="ia-root"><div class="hub"><i></i>IN FALSUS TOOLS / TRACE 2.0</div></div>',
      cols.map(function (c) {
        return '<div class="ia-col"><div class="ia-group"><div class="gt"><i></i>' + c[0] + '</div>' + c[1].map(function (n) {
          return '<div class="ia-node' + (n[2] ? ' is-core' : '') + (n[3] ? ' soon' : '') + '" style="margin-bottom:5px">' + ic(n[0] === 'modules' ? 'layers' : n[0] === 'potential-window' ? 'window' : n[0] === 'potential-image' ? 'image' : n[0] === 'achievements-image' ? 'trophy' : n[0] === 'data-summary' ? 'chart' : n[0] === 'input-display' ? 'keyboard' : n[0] === 'game-tweak' ? 'sliders' : n[0] === 'terminal' ? 'terminal' : n[0] === 'settings' ? 'settings' : n[0] === 'more' ? 'info' : n[0] === 'onboarding' ? 'sparkles' : n[0]) + '<span>' + n[1] + '</span>' + (n[3] ? '<span class="s"></span>' : '') + '</div>';
        }).join('') + '</div></div>';
      }).join(''),
      '</div>',
      '<div class="ia-flow"><b>核心动线</b><span class="arr">→</span><span>游戏结束</span><span class="arr">→</span><span>悬浮窗读到新潜力</span><span class="arr">→</span><span>游玩记录自动归档</span><span class="arr">→</span><span>生成潜力图 / 成就图</span><span class="arr">→</span><span>上传并对照社区定数</span><span class="arr">→</span><span>回到总览看长期曲线</span></div>',
      '</div>',
      '<div class="board three" style="margin-top:14px">',
      '<div class="panel"><div class="panel__h"><span class="id">IA.01</span><h3>玩家视角，而非代码模块</h3></div><p>导航不按源码包名排列，而按“我现在想做什么”分组：看状态、查记录、出图、比社区、调工具、改设置。高频三项常驻最上方。</p></div>',
      '<div class="panel"><div class="panel__h"><span class="id">IA.02</span><h3>诚实标注可用性</h3></div><p>已可用模块正常展示；DataSummary、InputDisplay、GameTweak、Terminal 在本次提案中属于未来能力，界面带琥珀“规划中”标记，不把概念当既成事实。</p></div>',
      '<div class="panel"><div class="panel__h"><span class="id">IA.03</span><h3>一条轨迹贯穿全局</h3></div><p>总览、记录、悬浮窗、海报、排行榜都使用同一组红蓝轴与同一份潜力数据，用户在任意入口看到的 14.27 都指向同一个自己。</p></div>',
      '</div></section>'
    ].join('\n');
  };

  /* --------------------------------------------------------------- APP SHELL */
  var NAV = [
    ['OVERVIEW', [['home', '总览', 'HOME'], ['modules', '工作台', 'WORKSPACE']]],
    ['TRACE / 轨迹', [['potential-window', '潜力悬浮窗', 'OVERLAY'], ['history', '游玩记录', 'HISTORY'], ['potential-image', '潜力图', 'POSTER'], ['achievements-image', '成就图', 'POSTER'], ['ranking', '排行榜', 'RANKING'], ['data-summary', '数据总览', 'INSIGHTS', 1]]],
    ['TOOLS / 工具', [['input-display', '按键显示', 'INPUT', 1], ['game-tweak', '游戏调校', 'TWEAK', 1], ['terminal', '终端', 'CONSOLE', 1]]],
    ['SYSTEM / 系统', [['settings', '设置', 'SETTINGS'], ['more', '更多 / 关于', 'ABOUT']]]
  ];
  F.appShell = function (id, active, crumb, body, opts) {
    opts = opts || {};
    var nav = NAV.map(function (g) {
      return '<div class="ar-group"><div class="ar-label"><b>//</b>' + g[0] + '</div>' + g[1].map(function (n) {
        var on = n[0] === active ? ' is-active' : '';
        var mobileTab = (n[0] === 'home' || n[0] === 'history' || n[0] === 'ranking' || n[0] === 'settings') ? ' data-mobile-tab' : '';
        return '<a class="ar-item' + on + '" href="#' + n[0] + '" data-goto="' + n[0] + '" title="' + n[1] + '" aria-label="' + n[1] + '"' + mobileTab + '>' + ic(n[0] === 'modules' ? 'layers' : n[0] === 'potential-window' ? 'window' : n[0] === 'potential-image' ? 'image' : n[0] === 'achievements-image' ? 'trophy' : n[0] === 'data-summary' ? 'chart' : n[0] === 'input-display' ? 'keyboard' : n[0] === 'game-tweak' ? 'sliders' : n[0] === 'terminal' ? 'terminal' : n[0] === 'settings' ? 'settings' : n[0] === 'more' ? 'info' : n[0]) + '<span>' + n[1] + '</span>' + (n[3] ? '<span class="soon"></span>' : '') + '</a>';
      }).join('') + '</div>';
    }).join('');
    var mobileNav = NAV.map(function (g) {
      return '<div class="ar-mobile-group"><div class="ar-mobile-label">' + g[0] + '</div>' + g[1].map(function (n) {
        var on = n[0] === active ? ' is-active' : '';
        return '<a class="ar-mobile-item' + on + '" href="#' + n[0] + '" data-goto="' + n[0] + '">' + ic(n[0] === 'modules' ? 'layers' : n[0] === 'potential-window' ? 'window' : n[0] === 'potential-image' ? 'image' : n[0] === 'achievements-image' ? 'trophy' : n[0] === 'data-summary' ? 'chart' : n[0] === 'input-display' ? 'keyboard' : n[0] === 'game-tweak' ? 'sliders' : n[0] === 'terminal' ? 'terminal' : n[0] === 'settings' ? 'settings' : n[0] === 'more' ? 'info' : n[0]) + '<span>' + n[1] + '</span>' + (n[3] ? '<span class="soon"></span>' : '') + '</a>';
      }).join('') + '</div>';
    }).join('');
    var tools = opts.noTools ? '' : '<div class="top-tools"><div class="sync"><i></i>' + (opts.syncText || '已同步 · 2 分钟前') + '</div><div class="top-search">' + ic('search') + '<span>搜索曲目、功能…</span><kbd>/</kbd></div><button class="icon-btn">' + ic('bell') + '<span class="dot"></span></button><div class="top-av">A</div></div>';
    return [
      '<div class="app-screen" data-screen="' + id + '">',
      '<aside class="app-rail">',
      '<div class="ar-brand">' + logo() + '<div><div class="n">IN FALSUS <b>TOOLS</b></div><div class="s">TRACE INTERFACE / 2.0</div></div></div>',
      '<nav class="ar-nav">' + nav + '</nav>',
      '<div class="ar-foot"><div class="ar-theme"><div class="theme-switch" role="group" aria-label="界面配色"><button type="button" data-theme-set="dark" aria-pressed="true">' + ic('moon') + '<span>DARK</span></button><button type="button" data-theme-set="light" aria-pressed="false">' + ic('sun') + '<span>LIGHT</span></button></div></div><div class="who"><div class="av">A</div><div><b>AsindE</b><span>PLAYER · ID 0417</span></div></div><div class="ver"><span><i></i>LOCAL CACHE OK</span><b>v2.0.0-alpha.1</b></div></div>',
      '<button class="ar-mobile-more" type="button" data-more-open aria-label="打开全部导航" aria-haspopup="dialog" aria-expanded="false">' + ic('grid') + '<span>更多</span></button>',
      '</aside>',
      '<div class="app-main">',
      '<header class="app-top"><div class="crumbs">' + crumb + '</div>' + tools + '</header>',
      '<div class="app-body">' + body + '</div>',
      '</div>',
      '<div class="ar-mobile-sheet" data-mobile-sheet hidden><div class="ar-mobile-sheet__panel" role="dialog" aria-modal="true" aria-label="全部导航"><div class="ar-mobile-sheet__head"><div><span>NAVIGATION</span><b>全部功能</b></div><button type="button" data-more-close aria-label="关闭导航">' + ic('x') + '</button></div><nav class="ar-mobile-sheet__nav">' + mobileNav + '</nav></div></div>',
      '</div>'
    ].join('\n');
  };
  F.secHead = function (no, en, title, desc, right) {
    return '<div class="sec-head" data-no="' + no + '"><div class="sec-index">' + no + ' <span>/ ' + en + '</span></div><div class="sec-title">' + title + ' <span class="en">' + en + '</span>' + (right ? '<span class="cnt">' + right + '</span>' : '') + '</div>' + (desc ? '<p class="sec-lead">' + desc + '</p>' : '') + '<div class="sec-rule"></div></div>';
  };
  F.notes = function (items) {
    return '<div class="sec-notes">' + items.map(function (n) { return '<div class="note-card"><div class="k">' + n[0] + '</div><div class="v">' + n[1] + '</div></div>'; }).join('') + '</div>';
  };

  /* ---------------------------------------------------------------- HOME */
  F.home = function () {
    var recents = F.track.slice(0, 5);
    var body = [
      '<div class="greet"><div><h1>晚上好，<em>AsindE</em>。</h1><div class="sub">今天也留下了一条不错的轨迹 · 最近一次游玩在 2 分钟前</div></div><div class="date">2026.12.25 / THU<br>TRACE NO. 0417 · LOCAL</div></div>',
      '<div class="home-grid">',
      '<div class="home-col">',
      '<div class="hero-pulse">',
      '<svg class="hexbg" viewBox="0 0 330 330" fill="none"><g stroke="rgba(62,139,255,.18)" stroke-width="1"><path d="M165 14 295 89v152L165 316 35 241V89L165 14Z"/><path d="M165 54 259 108v114L165 276 71 222V108L165 54Z"/><path d="M165 96 223 129v72L165 234 107 201v-72L165 96Z"/><path d="M0 165h330M165 0v330M45 80l240 170M285 80 45 250"/></g><circle cx="165" cy="165" r="52" stroke="rgba(255,59,78,.45)"/><circle cx="165" cy="165" r="4" fill="#FF3B4E"/></svg>',
      '<div class="hero-in">',
      '<div class="hero-top"><div class="hero-id"><div class="av">A</div><div><b>AsindE</b><span>IN FALSUS PROFILE · LIVE</span></div></div><span class="chip chip--red"><i></i>LIVE POTENTIAL</span></div>',
      '<div class="hero-main"><div class="hero-num"><span class="big">14</span><span class="dec">.27</span></div><div class="hero-delta"><span class="d">' + ic('arrowUp') + '0.08</span><div class="l">LAST DIVE · +0.0800</div></div><div class="hero-side"><div class="lab">CURRENT FOCUS</div><div class="txt">Trajectory of Hope <b>· Forbidden</b></div><svg class="spark" viewBox="0 0 132 34" fill="none"><path d="M0 30 10 27 20 28 30 23 40 24 50 19 60 20 70 15 80 16 90 11 100 12 110 7 122 8 132 2" stroke="#FF3B4E" stroke-width="1.6"/><path d="M0 32 10 30 20 31 30 27 40 28 50 24 60 25 70 21 80 22 90 18 100 19 110 15 122 16 132 11V34H0Z" fill="url(#spg)"/><defs><linearGradient id="spg" x1="0" y1="0" x2="0" y2="1"><stop stop-color="#FF3B4E" stop-opacity=".28"/><stop offset="1" stop-color="#FF3B4E" stop-opacity="0"/></linearGradient></defs><circle cx="132" cy="2" r="2.2" fill="#FF3B4E"/></svg></div></div>',
      '<div class="hero-cells">',
      '<div class="hero-cell"><div class="l">B30 AVERAGE <span>最佳 30 曲</span></div><div class="v">14.31 <small>均分</small></div><div class="bar"><i style="width:88%"></i></div></div>',
      '<div class="hero-cell"><div class="l">R10 AVERAGE <span>最近 10 曲</span></div><div class="v">14.11 <small>均分</small></div><div class="bar"><i style="width:72%"></i></div></div>',
      '<div class="hero-cell"><div class="l">BEST SINGLE <span>单曲最佳</span></div><div class="v">16.54 <small>Trajectory of Hope</small></div><div class="bar"><i style="width:96%"></i></div></div>',
      '</div></div></div>',
      '<div style="flex:1;min-height:0;display:flex;flex-direction:column"><div class="section-head"><h3>最近游玩 <span>RECENT DIVES</span></h3><a class="more" href="#history" data-goto="history">查看全部 ' + ic('arrowRight') + '</a></div>',
      '<div class="recent-card">',
      recents.map(function (t, i) {
        return '<div class="recent-row' + (i === 0 ? ' is-new' : '') + '"><img class="cover-img" src="' + IMG + t.file + '.png" alt=""><div style="min-width:0"><div class="t">' + t.title + '</div><div class="a">' + t.artist + '</div></div>' + F.diff(t.diff) + '<div class="score">' + t.score + '</div>' + F.grade(t.grade) + '<div class="pt">' + t.pot + '</div><div class="when">' + t.when + '</div></div>';
      }).join(''),
      '</div></div>',
      '</div>',
      '<div class="home-col">',
      '<div class="side-pulse"><div class="top"><span class="mono-label">TRACE INSIGHT / 轨迹洞察</span><span class="demo-tag"><i></i>DEMO</span></div>',
      '<div class="lead">你的 <b>B30 稳定在 14.31</b>，最近 7 天潜力 <b>+0.14</b>。Forbidden 是你最稳的难度，Evolved 还有明显的提分空间。</div>',
      '<div class="focus-box"><div class="bar"></div><div class="t">TODAY\'S FOCUS / 今日建议</div><div class="v">把 R10 中 13.60 的 Chronophobia 换成 13.90+ 的曲目，预计可让最近潜力再 +0.04。</div></div>',
      '<div class="cta"><a class="btn btn--primary" href="#potential-image" data-goto="potential-image">' + ic('image') + ' 生成潜力图</a><a class="btn btn--blue" href="#ranking" data-goto="ranking">' + ic('trophy') + ' 排行榜</a></div></div>',
      '<div style="flex:1;min-height:0;display:flex;flex-direction:column"><div class="section-head"><h3>快捷入口 <span>QUICK ACCESS</span></h3></div>',
      '<div class="quick-grid">',
      '<a class="quick live" href="#potential-window" data-goto="potential-window">' + ic('window') + '<span class="arr">' + ic('arrowUpRight') + '</span><div><b>潜力悬浮窗</b><span>OVERLAY · ON</span></div></a>',
      '<a class="quick" href="#history" data-goto="history">' + ic('history') + '<span class="arr">' + ic('arrowUpRight') + '</span><div><b>游玩记录</b><span>1,284 ENTRIES</span></div></a>',
      '<a class="quick" href="#achievements-image" data-goto="achievements-image">' + ic('trophy') + '<span class="arr">' + ic('arrowUpRight') + '</span><div><b>成就图</b><span>EXPORT POSTER</span></div></a>',
      '<a class="quick" href="#modules" data-goto="modules">' + ic('layers') + '<span class="arr">' + ic('arrowUpRight') + '</span><div><b>全部模块</b><span>8 MODULES</span></div></a>',
      '</div>',
      '<div class="data-strip"><span><i></i>数据已同步 <b>2 分钟前</b></span><span>1,284 条记录 · 本地缓存</span><span>v2.0.0-alpha.1</span></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('home', 'home', '<span>OVERVIEW</span><b>/</b><span>总览</span>', body);
  };

  /* ---------------------------------------------------------------- MODULES */
  F.modules = function () {
    var mods = [
      ['potential-window', '潜力悬浮窗', 'POTENTIAL OVERLAY', 'window', '在游戏画面上实时显示当前潜力值、变化量与单曲成绩。默认停靠右上，可拖动、双击收起。', '可用 · LIVE', 'featured', '0'],
      ['potential-image', '潜力图生成', 'POTENTIAL IMAGE', 'image', '把 B30 与最近 10 次成绩排成一张可分享的海报，支持 1× / 2× / 4× 画质。', '可用 · STUDIO', '', '0'],
      ['achievements-image', '成就图生成', 'ACHIEVEMENTS IMAGE', 'trophy', '按定数区间与难度筛选成就，生成 3×4 陈列海报，记录你打下的每一个 EX。', '可用 · STUDIO', '', '0'],
      ['history', '游玩记录', 'PLAY HISTORIES', 'history', '搜索、筛选并回看每一次 Dive 的分数、判定与潜力拆解，让进步有迹可循。', '可用 · ARCHIVE', '', '0'],
      ['ranking', '排行榜', 'RANKING', 'trophy', '查看单曲榜单、上传自己的成绩，并用社区样本校准定数，对照自己的位置。', '可用 · COMMUNITY', '', '0'],
      ['data-summary', '数据总览', 'DATA SUMMARY', 'chart', '把长期记录汇成趋势曲线、难度分布与提升洞察，回答“我到底在进步吗”。', '规划中 · INSIGHTS', 'soon', '1'],
      ['input-display', '按键显示', 'INPUT DISPLAY', 'keyboard', '在画面下方显示按键、判定与连击，支持多种键位布局与点击穿透。', '规划中 · INPUT', 'soon', '1'],
      ['game-tweak', '游戏调校', 'GAME TWEAK', 'sliders', '集中管理帧率、垂直同步、进程优先级等启动参数，提供可回退的预设。', '规划中 · TWEAK', 'soon', '1']
    ];
    var body = [
      '<div class="page-head"><div><div class="kicker">WORKSPACE <span>/ 工作台</span></div><h1>所有工具，一条轨迹 <small>ALL MODULES</small></h1><div class="sub">八个模块围绕同一次游玩体验协同工作：悬浮窗读成绩，记录做归档，出图负责表达，社区负责对照。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO DATA</span></div></div>',
      '<div class="modules-top"><div class="seg"><button class="is-on">全部 8</button><button>可用 5</button><button>规划中 3</button></div><div class="summary"><span>可用 <b>05</b></span><span>规划中 <b>03</b></span><span>核心循环 <b>04</b></span></div></div>',
      '<div class="mod-grid">',
      mods.map(function (m) {
        return '<a class="mod-card ' + m[5] + '" href="#' + m[0] + '" data-goto="' + m[0] + '"><div class="corner"></div><div class="mod-top"><div class="mod-ic">' + ic(m[3]) + '</div>' + (m[7] === '0' ? '<span class="chip chip--mint"><i></i>AVAILABLE</span>' : '<span class="chip chip--amber">PLANNED</span>') + '</div><h3>' + m[1] + '</h3><div class="en">' + m[2] + '</div><p>' + m[4] + '</p><div class="mod-foot"><span class="go">' + (m[7] === '0' ? '打开模块' : '查看概念') + ' ' + ic('arrowRight') + '</span><span class="meta">' + m[5] + '</span></div></a>';
      }).join(''),
      '</div>',
      '<div class="modules-bottom"><div class="recent-use">' + ic('clock') + ' 最近使用：<b>潜力悬浮窗</b> · <b>潜力图生成</b> · <b>游玩记录</b></div><div class="hint">琥珀圆点 = 规划中概念 · 不声称已实现</div></div>'
    ].join('\n');
    return F.appShell('modules', 'modules', '<span>OVERVIEW</span><b>/</b><span>工作台</span>', body);
  };

  /* -------------------------------------------------------- POTENTIAL WINDOW */
  F.potentialWindow = function () {
    var body = [
      '<div class="page-head"><div><div class="kicker">TRACE / 01 <span>/ 实时悬浮窗</span></div><h1>潜力悬浮窗 <small>POTENTIAL OVERLAY</small></h1><div class="sub">游戏进行时，成绩一出现就被读到。342×128 的玻璃 HUD 只保留最重要的四件事：谁、多少、变化、单曲。</div></div><div class="page-actions"><span class="chip chip--mint"><i></i>运行中 · LIVE</span><span class="demo-tag"><i></i>DEMO</span></div></div>',
      '<div class="pw-grid">',
      '<div class="pw-left">',
      '<div class="pw-status"><div class="head"><span class="dot-live"></span><b>悬浮窗正在运行</b><span class="chip chip--red" style="margin-left:auto">LIVE</span></div><div class="desc">已检测到游戏进程与存档。完成一次游玩后，HUD 会自动刷新当前潜力并短暂高亮变化量。</div><div class="actions"><button class="btn btn--sm">' + ic('eye') + ' 显示 / 隐藏</button><button class="btn btn--sm">' + ic('refresh') + ' 刷新数据</button></div></div>',
      '<div class="pw-card"><div class="card__h"><div class="card__title">显示内容 <span class="en">VISIBILITY</span></div></div>',
      '<div class="switch-row"><div><div class="t">实时潜力值</div><div class="d">当前总潜力，保留 4 位小数</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">变化量</div><div class="d">本次游玩带来的潜力增减</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">单曲潜力与判定</div><div class="d">底部三格：分数 / 等级 / 单曲潜力</div></div><div class="switch is-on"><i></i></div></div></div>',
      '<div class="pw-card"><div class="card__h"><div class="card__title">尺寸与透明度 <span class="en">LAYOUT</span></div></div>',
      '<div class="slider-block"><div class="f-label">界面缩放 <span>100%</span></div><div class="slider"><i style="width:50%"></i><b style="left:50%"></b></div><div class="slider-meta"><span>75%</span><span><b>342 × 128</b></span><span>150%</span></div></div>',
      '<div class="slider-block"><div class="f-label">背景不透明度 <span>92%</span></div><div class="slider"><i style="width:82%"></i><b style="left:82%"></b></div><div class="slider-meta"><span>40%</span><span>毛玻璃 + 暗色底</span><span>100%</span></div></div>',
      '<div class="pw-pos"><div class="pos-cell">DEFAULT POSITION<b>右上 · TOP RIGHT</b></div><div class="pos-cell">DRAG<b>可拖动</b></div><div class="pos-cell">DOUBLE CLICK<b>收起</b></div></div></div>',
      '</div>',
      '<div class="pw-right">',
      '<div class="pw-preview"><div class="scene"></div><div class="veil"></div>',
      '<div class="scene-ui"><div class="scene-top"><span class="scene-chip">GAME SCENE / 示意背景 · 非真实截图</span><span class="scene-chip">DIVE IN PROGRESS</span></div><div class="scene-mid"><div class="t">TRAJECTORY OF HOPE</div><div class="s">FORBIDDEN · 14.80</div></div><div class="scene-bot"><span class="fake">SCORE 0000000 / COMBO 000</span><span class="fake">IN FALSUS · 示意画面</span></div></div>',
      '<div class="hud"><div class="hud-top"><div class="hud-id">' + ic('hex', 'minihex') + ' IN FALSUS TOOLS <span style="color:var(--text-4)">/ OVERLAY</span></div><div class="hud-live"><i></i>LIVE</div></div>',
      '<div class="hud-main"><img class="hud-av" src="' + IMG + 'trajectoryofhope.png" alt=""><div class="hud-name"><b>AsindE</b><span>POTENTIAL · UPDATED JUST NOW</span></div><div class="hud-val"><div class="n">14.2700</div><div class="d">' + ic('arrowUp') + ' +0.0800</div></div></div>',
      '<div class="hud-bar"><i></i><b></b></div>',
      '<div class="hud-cells"><div><div class="l">SCORE</div><div class="v">99,482,160</div></div><div><div class="l">GRADE</div><div class="v red">EX+</div></div><div><div class="l">SINGLE PTT</div><div class="v">16.5412</div></div></div></div>',
      '<div class="pw-annot"><i></i>默认右上角 · 避开游戏主判定区 · 拖动后自动记忆位置</div></div>',
      '<div class="pw-specs"><div class="pw-spec"><div class="l">WINDOW SIZE</div><div class="v"><b>342 × 128</b> px</div></div><div class="pw-spec"><div class="l">SURFACE</div><div class="v"><b>Glass 92%</b> · 1px 冷描边</div></div><div class="pw-spec"><div class="l">PRIMARY SIGNAL</div><div class="v"><b>14.2700</b> · 4 位小数</div></div><div class="pw-spec"><div class="l">UPDATE</div><div class="v"><b>实时</b> · 变化量短暂高亮</div></div></div>',
      '<div class="pw-extra"><div class="mini-state"><div class="glyph">IDLE</div><div class="txt"><b>空闲态</b><span>等待游戏进程 · 低资源占用</span></div></div><div class="mini-state"><div class="glyph" style="border-color:var(--red-line);color:var(--red)">LIVE</div><div class="txt"><b>游玩中</b><span>实时刷新 · 当前展示状态</span></div></div><div class="mini-state"><div class="glyph">NEW</div><div class="txt"><b>新成绩</b><span>变化量高亮 2.4s 后回落</span></div></div><div class="mini-state"><div class="glyph">HIDE</div><div class="txt"><b>双击收起</b><span>保留在托盘 · 可再次唤出</span></div></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('potential-window', 'potential-window', '<span>TRACE</span><b>/</b><span>潜力悬浮窗</span>', body);
  };
})();
