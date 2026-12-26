/* TRACE UI 2.0 — history, poster studios, ranking, insights, input display */
(function () {
  var F = window.Falsus, ic = F.icon, IMG = F.IMG;

  /* ----------------------------------------------------------- PLAY HISTORIES */
  F.history = function () {
    var rows = F.track.slice(0, 9);
    var body = [
      '<div class="page-head"><div><div class="kicker">ARCHIVE <span>/ 游玩记录</span></div><h1>游玩记录 <small>PLAY HISTORIES</small></h1><div class="sub">每一次 Dive 都被完整归档：分数、判定、单曲潜力与它如何改变总潜力，都能在这里回看。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO DATA</span><button class="btn btn--sm">' + ic('refresh') + ' 刷新记录</button></div></div>',
      '<div class="stat-row">',
      '<div class="mini-stat red"><div class="ic-box">' + ic('history') + '</div><div><div class="l">TOTAL DIVES / 总游玩</div><div class="v">1,284 <small>+12 今日</small></div></div></div>',
      '<div class="mini-stat blue"><div class="ic-box">' + ic('star') + '</div><div><div class="l">BEST POTENTIAL / 最高潜力</div><div class="v">16.54 <small>Trajectory of Hope</small></div></div></div>',
      '<div class="mini-stat mint"><div class="ic-box">' + ic('activity') + '</div><div><div class="l">AVERAGE B30 / 近 7 日</div><div class="v">14.31 <small>+0.04</small></div></div></div>',
      '<div class="mini-stat"><div class="ic-box">' + ic('database') + '</div><div><div class="l">ARCHIVE STATUS / 归档</div><div class="v">实时 <small>本地缓存 · 2 分钟前同步</small></div></div></div>',
      '</div>',
      '<div class="hist-grid">',
      '<div class="hist-panel">',
      '<div class="hist-tools"><div class="input">' + ic('search') + '<input type="text" placeholder="搜索曲名 / 艺人…" aria-label="搜索游玩记录"></div><div class="seg"><button class="is-on">全部</button><button>Forbidden</button><button>Ultimate</button><button>Evolved</button></div><div class="select"><span class="val">排序：最近游玩</span>' + ic('chevronDown') + '</div></div>',
      '<div class="hist-table"><div class="hrow head"><span>#</span><span>曲目 / TRACK</span><span>难度</span><span class="num">SCORE</span><span>GRADE</span><span class="pot">PTT</span><span class="time">TIME</span></div>',
      rows.map(function (t, i) {
        return '<div class="hrow body' + (i === 0 ? ' is-sel' : '') + '"><span class="idx">' + String(i + 1).padStart(2, '0') + '</span><div class="song"><img class="cover-img" src="' + IMG + t.file + '.png" alt=""><div style="min-width:0"><b>' + t.title + '</b><span>' + t.artist + ' · const ' + t.c.toFixed(2) + '</span></div></div>' + F.diff(t.diff) + '<span class="num">' + t.score + '</span>' + F.grade(t.grade) + '<span class="pot">' + t.pot + '</span><span class="time">' + t.when + '</span></div>';
      }).join(''),
      '</div>',
      '<div class="hist-foot"><span>SHOWING 01–09 OF 1,284 RECORDS</span><div class="pages"><span>‹</span><span class="is-on">1</span><span>2</span><span>3</span><span>…</span><span>143</span><span>›</span></div></div>',
      '</div>',
      '<div class="inspector">',
      '<div class="ins-head"><div class="t"><b>//</b> DIVE INSPECTOR / 单次详情</div><span class="x">' + ic('x') + '</span></div>',
      '<div class="ins-body">',
      '<div class="ins-hero"><img class="cover-img" src="' + IMG + 'trajectoryofhope.png" alt=""><div><div class="t">Trajectory of Hope</div><div class="a">Nhato · 2026.12.25 17:14</div><div class="chips">' + F.diff('forbidden') + '<span class="chip">CONST 14.80</span><span class="grade">EX+</span></div></div></div>',
      '<div class="ins-pot"><div><div class="lab">SINGLE POTENTIAL / 单曲潜力</div><div class="n">16<small>.54</small></div></div><div class="side"><span class="d">' + ic('arrowUp') + ' +0.0800</span><div class="s">本次总潜力变化</div></div></div>',
      '<div class="ins-section"><div class="card__h"><div class="card__title">判定明细 <span class="en">JUDGEMENT</span></div><span class="demo-tag"><i></i>DEMO</span></div>',
      '<div class="judge-grid"><div class="judge-row red"><span class="k"><i></i>PERFECT</span><span class="v">1,204</span></div><div class="judge-row blue"><span class="k"><i></i>GREAT</span><span class="v">38</span></div><div class="judge-row mint"><span class="k"><i></i>GOOD</span><span class="v">0</span></div><div class="judge-row amber"><span class="k"><i></i>MISS</span><span class="v">0</span></div><div class="judge-row"><span class="k"><i></i>MAX COMBO</span><span class="v">1,242</span></div><div class="judge-row"><span class="k"><i></i>ACCURACY</span><span class="v">99.48%</span></div></div></div>',
      '<div class="ins-section"><div class="card__h"><div class="card__title">潜力拆解 <span class="en">HOW IT ADDS UP</span></div></div>',
      '<div class="formula"><div class="f"><small>CONST</small>14.80</div><span class="op">+</span><div class="f"><small>GRADE</small>1.00</div><span class="op">+</span><div class="f"><small>SCORE / 1M</small>0.741</div><span class="op">=</span><div class="f total"><small>PTT</small>16.54</div></div>',
      '<div class="ins-meta"><span>SCORE <b>99,482,160</b></span><span>BEST UPDATE <b>刚刚</b></span></div></div>',
      '</div>',
      '<div class="ins-actions"><button class="btn btn--primary btn--sm">' + ic('image') + ' 生成潜力图</button><button class="btn btn--blue btn--sm">' + ic('copy') + ' 复制成绩</button></div>',
      '</div>',
      '</div>'
    ].join('\n');
    return F.appShell('history', 'history', '<span>TRACE</span><b>/</b><span>游玩记录</span>', body);
  };

  /* -------------------------------------------------------------- POSTER DATA */
  var ach = [
    ['trajectoryofhope', 'Trajectory of Hope', '14.80', 'FORBIDDEN', 'EX+'],
    ['cyaegha', 'Cyaegha', '14.60', 'FORBIDDEN', 'EX+'],
    ['chronomia', 'Chronomia', '14.50', 'ULTIMATE', 'EX+'],
    ['elysium', 'Elysium', '14.20', 'EVOLVED', 'EX'],
    ['alamode', 'Alamode', '14.10', 'EVOLVED', 'EX'],
    ['latentduality', 'Latent Duality', '13.90', 'ULTIMATE', 'EX'],
    ['rainshower', 'Rainshower', '13.70', 'MINIMAL', 'EX'],
    ['chronophobia', 'Chronophobia', '13.60', 'FORBIDDEN', 'EX'],
    ['worldender', 'World Ender', '13.40', 'ULTIMATE', 'EX'],
    ['vesper', 'Vesper', '13.20', 'MINIMAL', 'AA'],
    ['albedo', 'Albedo', '13.10', 'EVOLVED', 'EX'],
    ['cryogenic', 'Cryogenic', '13.00', 'FORBIDDEN', 'EX']
  ];
  var posterHead = function (kind) {
    var label = kind === 'p' ? 'POTENTIAL POSTER / B30 + R10' : 'ACHIEVEMENT POSTER / 定数区间';
    return '<div class="poster__brand"><div class="l">' + F.logo() + ' IN FALSUS TOOLS</div><div class="r">' + label + '</div></div>';
  };

  F.potentialImage = function () {
    var rows = F.track.slice(0, 10);
    var poster = [
      '<div class="poster poster--p">', '<div class="poster__bg"></div><div class="poster__in">',
      posterHead('p'),
      '<div class="poster__hero"><div class="poster__user"><small>PLAYER / POTENTIAL REPORT</small>AsindE</div><div class="poster__pot">14<small>.27</small></div></div>',
      '<div class="poster__meta"><b>B30 14.31</b> · R10 14.11<br><span class="blue">TOP 10 / BEST POTENTIAL</span></div>',
      '<div class="poster__rule"></div>',
      '<div class="poster__label"><span><b>BEST 10</b> / SELECTED DIVES</span><span>SCORE / PTT</span></div>',
      '<div class="poster__list">',
      rows.map(function (t, i) {
        return '<div class="p-row"><span class="rk' + (i < 3 ? ' top' : '') + '">' + String(i + 1).padStart(2, '0') + '</span><img class="cv" src="' + IMG + t.file + '.png" alt=""><div class="ti">' + t.title + '<small>' + t.artist.toUpperCase() + ' · ' + t.diff.toUpperCase() + '</small></div><span class="sc">' + t.score + '</span><span class="pt">' + t.pot + '</span></div>';
      }).join(''),
      '</div>',
      '<div class="poster__foot"><span><i></i>ALGORITHM / IN FALSUS TOOLS</span><b>2026.12.25 · GENERATED LOCALLY</b></div>',
      '</div></div>'
    ].join('');
    var body = [
      '<div class="page-head"><div><div class="kicker">TRACE / 02 <span>/ 潜力图</span></div><h1>潜力图生成 <small>POTENTIAL IMAGE</small></h1><div class="sub">把 B30 与最近成绩排成一张可分享的档案海报。海报是内容美术，允许比工具界面更张扬、更有色彩。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO PREVIEW</span></div></div>',
      '<div class="studio-grid">',
      '<div class="studio-side">',
      '<div class="studio-card"><div class="card__h"><div class="card__title">输出设置 <span class="en">OUTPUT</span></div></div>',
      '<div class="field"><label>画质 <span>RESOLUTION</span></label><div class="seg" style="width:100%;justify-content:space-between"><button>1×</button><button class="is-on">2×</button><button>4×</button></div></div>',
      '<div class="switch-row" style="margin-top:10px"><div><div class="t">使用新卡片</div><div class="d">开启后采用 3:4 档案卡版式；关闭则沿用经典竖版</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="hint" style="font-size:10px;color:var(--text-4);line-height:1.6;margin-top:7px">2× 输出 2160 × 2880 px · PNG · 本地生成</div></div>',
      '<div class="studio-card"><div class="card__h"><div class="card__title">快捷操作 <span class="en">EXPORT</span></div></div>',
      '<div class="studio-actions"><button class="btn btn--primary btn--block">' + ic('save') + ' 生成到文件</button><button class="btn btn--blue btn--block">' + ic('copy') + ' 生成到剪贴板</button><button class="btn btn--ghost btn--sm btn--block">' + ic('eye') + ' 预览当前版式</button></div>',
      '<div class="last-output"><i></i><span>LAST OUTPUT</span><b>potential_AsindE_2x.png</b></div></div>',
      '<div class="studio-card" style="flex:1"><div class="card__h"><div class="card__title">版式信息 <span class="en">SPEC</span></div></div>',
      '<div class="studio-meta"><span>ALGORITHM</span><b>In Falsus Tools</b></div><div class="studio-meta"><span>SAMPLE</span><b>B30 + 最近 10 次</b></div><div class="studio-meta"><span>CANVAS</span><b>3 : 4 · 2160 × 2880</b></div><div class="studio-meta"><span>FONT</span><b>Exo 2 + Mono</b></div></div>',
      '</div>',
      '<div class="preview-area">',
      '<div class="preview-bar"><span><b>PREVIEW</b> / POTENTIAL POSTER</span><div class="preview-zoom"><span>−</span><b>66%</b><span>+</span></div></div>',
      poster,
      '<div class="preview-foot"><i></i>3:4 ARCHIVE CARD · 2× EXPORT READY</div>',
      '<div class="preview-toast"><div class="toast">' + ic('check') + '<div>潜力图已生成到文件<small>potential_AsindE_2x.png · 2160 × 2880</small></div></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('potential-image', 'potential-image', '<span>TRACE</span><b>/</b><span>潜力图生成</span>', body);
  };

  F.achievementsImage = function () {
    var poster = [
      '<div class="poster poster--a">', '<div class="poster__bg"></div><div class="poster__in">',
      posterHead('a'),
      '<div class="poster__hero"><div class="poster__user"><small>PLAYER / ACHIEVEMENT ARCHIVE</small>AsindE</div><div class="poster__pot">12<small>CARDS</small></div></div>',
      '<div class="poster__meta"><b>定数 13.00 – 15.00</b><br><span class="blue">FORBIDDEN · ULTIMATE · EVOLVED · MINIMAL</span></div>',
      '<div class="poster__rule"></div>',
      '<div class="a-grid">',
      ach.map(function (a) {
        var gcls = a[4] === 'EX+' ? '' : (a[4] === 'AA' ? ' aa' : ' ex');
        return '<div class="a-card"><img src="' + IMG + a[0] + '.png" alt=""><span class="gr' + gcls + '">' + a[4] + '</span><div class="bot"><b>' + a[1] + '</b><span>CONST ' + a[2] + '<em>' + a[3] + '</em></span></div></div>';
      }).join(''),
      '</div>',
      '<div class="a-summary"><div class="t"><b>12 SELECTED</b> / CONST 13.00 – 15.00</div><div class="filters"><span>FORBIDDEN</span><span>ULTIMATE</span><span>EVOLVED</span><span>MINIMAL</span></div></div>',
      '</div></div>'
    ].join('');
    var body = [
      '<div class="page-head"><div><div class="kicker">TRACE / 03 <span>/ 成就图</span></div><h1>成就图生成 <small>ACHIEVEMENTS IMAGE</small></h1><div class="sub">按定数区间与难度筛选你的高光曲目，排成 3×4 的成就陈列海报。每一张卡片都是一次被记住的突破。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO PREVIEW</span></div></div>',
      '<div class="studio-grid">',
      '<div class="studio-side">',
      '<div class="studio-card"><div class="card__h"><div class="card__title">输出设置 <span class="en">OUTPUT</span></div></div>',
      '<div class="field"><label>画质 <span>RESOLUTION</span></label><div class="seg" style="width:100%;justify-content:space-between"><button>1×</button><button class="is-on">2×</button><button>4×</button></div></div>',
      '<div class="range-row" style="margin-top:10px"><div class="field"><label>限制最低定数</label><div class="input"><input type="text" value="13.0" aria-label="限制最低定数"></div></div><div class="field"><label>限制最高定数</label><div class="input"><input type="text" value="15.0" aria-label="限制最高定数"></div></div></div>',
      '<div class="field" style="margin-top:10px"><label>难度筛选 <span>MULTI SELECT</span></label><div class="toggle-chips"><span class="toggle-chip is-on">Forbidden</span><span class="toggle-chip is-on">Ultimate</span><span class="toggle-chip is-on blue">Evolved</span><span class="toggle-chip is-on">Minimal</span></div></div>',
      '<div class="switch-row" style="margin-top:8px;padding-bottom:0"><div><div class="t">使用新卡片</div><div class="d">3×4 陈列版式 · 自动按定数从高到低排列</div></div><div class="switch is-on"><i></i></div></div></div>',
      '<div class="studio-card"><div class="card__h"><div class="card__title">快捷操作 <span class="en">EXPORT</span></div></div>',
      '<div class="studio-actions"><button class="btn btn--primary btn--block">' + ic('save') + ' 生成到文件</button><button class="btn btn--blue btn--block">' + ic('copy') + ' 生成到剪贴板</button></div>',
      '<div class="last-output"><i></i><span>LAST OUTPUT</span><b>achievements_AsindE_2x.png</b></div></div>',
      '<div class="studio-card" style="flex:1"><div class="card__h"><div class="card__title">筛选结果 <span class="en">MATCHED</span></div></div>',
      '<div class="studio-meta"><span>MATCHED</span><b>12 张卡片</b></div><div class="studio-meta"><span>CONST RANGE</span><b>13.00 – 15.00</b></div><div class="studio-meta"><span>CANVAS</span><b>3 : 4 · 2160 × 2880</b></div></div>',
      '</div>',
      '<div class="preview-area">',
      '<div class="preview-bar"><span><b>PREVIEW</b> / ACHIEVEMENTS POSTER</span><div class="preview-zoom"><span>−</span><b>66%</b><span>+</span></div></div>',
      poster,
      '<div class="preview-foot"><i></i>3×4 GALLERY · 12 OF 48 ACHIEVEMENTS</div>',
      '<div class="preview-toast"><div class="toast">' + ic('check') + '<div>成就图已生成到文件<small>achievements_AsindE_2x.png · 2160 × 2880</small></div></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('achievements-image', 'achievements-image', '<span>TRACE</span><b>/</b><span>成就图生成</span>', body);
  };

  /* ------------------------------------------------------------------ RANKING */
  F.ranking = function () {
    var songs = F.track.slice(0, 7);
    var lb = [
      ['04', 'Rin_77', '99,780,260', '16.690', '3 小时前'],
      ['05', 'AsindE', '99,482,160', '16.541', '2 分钟前', 1],
      ['06', 'Aster', '99,420,800', '16.510', '5 小时前'],
      ['07', 'N0VA', '99,210,640', '16.405', '昨天'],
      ['08', 'Hoshino', '99,050,900', '16.325', '昨天'],
      ['09', 'Kuro_9', '98,960,300', '16.280', '2 天前'],
      ['10', 'Yuki', '98,880,000', '16.210', '3 天前']
    ];
    var hist = [18, 26, 38, 55, 72, 88, 68, 45, 30, 20, 12];
    var body = [
      '<div class="page-head"><div><div class="kicker">COMMUNITY <span>/ 排行榜</span></div><h1>排行榜 <small>RANKING</small></h1><div class="sub">看看同一首曲子，别人打出了怎样的轨迹。搜索曲目、查看单曲榜，再决定是否上传自己的成绩。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO DATA · 非真实榜单</span></div></div>',
      '<div class="rank-grid">',
      '<div class="rank-col"><div class="song-panel">',
      '<div class="ph"><div class="t">选择曲目 <span>318 TRACKS</span></div><div class="input">' + ic('search') + '<input type="text" placeholder="搜索曲名 / 艺人…" aria-label="搜索排行榜曲目"></div></div>',
      '<div class="song-list">',
      songs.map(function (t, i) {
        return '<div class="song-item' + (i === 0 ? ' is-on' : '') + '"><img class="cover-img" src="' + IMG + t.file + '.png" alt=""><div class="txt"><b>' + t.title + '</b><span>' + t.artist.toUpperCase() + ' · ' + t.diff.toUpperCase() + '</span></div><span class="cst">' + t.c.toFixed(2) + '</span></div>';
      }).join(''),
      '</div>',
      '<div class="song-foot"><span>SELECTED / 01</span><span>更新于 2 分钟前</span></div></div></div>',
      '<div class="rank-main">',
      '<div class="rank-song-head"><img class="cover-img" src="' + IMG + 'trajectoryofhope.png" alt=""><div class="txt"><div class="k">NOW VIEWING / 当前曲目</div><h2>Trajectory of Hope</h2><div class="a">Nhato · Forbidden · 定数 14.80</div></div><div class="seg"><button class="is-on">Forbidden</button><button>Ultimate</button><button>Evolved</button><button>Minimal</button></div></div>',
      '<div class="podium">',
      '<div class="podium-card second"><span class="rk">02</span><div class="medal">K</div><b>Kirisame</b><div class="sc">100,284,900</div><div class="pt">16.900</div></div>',
      '<div class="podium-card first"><span class="rk">01</span><div class="medal">L</div><b>Lumen_04</b><div class="sc">100,612,480</div><div class="pt">16.900</div></div>',
      '<div class="podium-card third"><span class="rk">03</span><div class="medal">M</div><b>MonoChrome</b><div class="sc">99,920,180</div><div class="pt">16.760</div></div>',
      '</div>',
      '<div class="lb-panel"><div class="lb-head"><div class="t">完整排名 <span>LEADERBOARD</span></div><div class="info">更新于 2 分钟前 · 共 1,284 位玩家</div></div>',
      '<div class="lb-row head"><span>RANK</span><span>PLAYER</span><span class="sc" style="text-align:right">SCORE</span><span class="pt" style="text-align:right;font-family:var(--font-mono);font-size:7px;color:var(--text-4)">PTT</span><span class="tm" style="font-family:var(--font-mono);font-size:7px;color:var(--text-4)">TIME</span></div>',
      lb.map(function (r) {
        return '<div class="lb-row' + (r[5] ? ' self' : '') + '"><span class="r">' + r[0] + '</span><div class="u"><span class="av">' + r[1][0] + '</span><b>' + r[1] + '</b>' + (r[5] ? '<span class="self-tag">YOU</span>' : '') + '</div><span class="sc">' + r[2] + '</span><span class="pt">' + r[3] + '</span><span class="tm">' + r[4] + '</span></div>';
      }).join(''),
      '</div></div>',
      '<div class="const-panel">',
      '<div class="ph"><span class="k">COMMUNITY CONSTANT</span><span class="demo-tag"><i></i>DEMO</span></div>',
      '<div class="const-big"><b>14.82</b><span>社区定数 / AVG</span></div>',
      '<div class="const-desc">由玩家上传的成绩共同校准的定数估计。样本越多，单曲定数越接近社区共识；它不代表官方定数。</div>',
      '<div class="hist-box"><div class="k"><span>样本分布 / 玩家提交的定数</span><span>N = 1,284</span></div><div class="histogram">',
      hist.map(function (h, i) {
        return '<i class="' + (i === 5 ? 'hot' : '') + '" style="height:' + h + '%">' + (i === 5 ? '<span>峰值 14.80</span>' : '') + (i === 1 ? '<em>14.4</em>' : i === 3 ? '<em>14.6</em>' : i === 5 ? '<em>14.8</em>' : i === 7 ? '<em>15.0</em>' : i === 9 ? '<em>15.2</em>' : '') + '</i>';
      }).join(''),
      '</div></div>',
      '<div class="const-stats"><div class="const-stat"><div class="l">AVERAGE / 平均定数</div><div class="v">14.82</div></div><div class="const-stat"><div class="l">MEDIAN / 中位数</div><div class="v">14.80</div></div><div class="const-stat"><div class="l">STD DEV / 标准差</div><div class="v">±0.14</div></div><div class="const-stat"><div class="l">SAMPLES / 样本数</div><div class="v">1,284 <small>份</small></div></div></div>',
      '<div class="const-cta"><button class="btn btn--primary btn--block">' + ic('upload') + ' 上传我的数据</button><div class="hint">上传前需设置用户名 · 当前将以 <b>AsindE</b> 公开显示</div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('ranking', 'ranking', '<span>COMMUNITY</span><b>/</b><span>排行榜</span>', body);
  };

  /* -------------------------------------------------------------- DATA SUMMARY */
  function pts(vals, min, max, L, R, T, B) {
    return vals.map(function (v, i) { return [L + (R - L) * i / (vals.length - 1), B - (v - min) / (max - min) * (B - T)]; });
  }
  function poly(p) { return p.map(function (q) { return q[0].toFixed(1) + ',' + q[1].toFixed(1); }).join(' '); }
  F.dataSummary = function () {
    var trend = [13.82, 13.88, 13.91, 13.96, 14.01, 14.05, 14.02, 14.09, 14.12, 14.10, 14.16, 14.21, 14.24, 14.27];
    var b30 = [13.90, 13.94, 13.98, 14.02, 14.06, 14.10, 14.08, 14.14, 14.18, 14.17, 14.21, 14.24, 14.27, 14.31];
    var p1 = pts(trend, 13.8, 14.4, 46, 618, 22, 168);
    var p2 = pts(b30, 13.8, 14.4, 46, 618, 22, 168);
    var months = ['7月', '8月', '9月', '10月', '11月', '12月'];
    var trendSvg = [
      '<svg class="chart" viewBox="0 0 640 200" preserveAspectRatio="none" aria-label="潜力趋势示意">',
      '<defs><linearGradient id="tf" x1="0" y1="0" x2="0" y2="1"><stop stop-color="#FF3B4E" stop-opacity=".3"/><stop offset="1" stop-color="#FF3B4E" stop-opacity="0"/></linearGradient></defs>',
      [13.8, 13.95, 14.1, 14.25, 14.4].map(function (v) { var y = 168 - (v - 13.8) / 0.6 * 146; return '<line x1="46" y1="' + y + '" x2="626" y2="' + y + '" stroke="rgba(236,240,246,.07)"/><text x="4" y="' + (y + 3) + '" font-family="Consolas,monospace" font-size="7.5" fill="#5E6A7A">' + v.toFixed(2) + '</text>'; }).join(''),
      '<polygon points="' + poly(p1) + ' 618,168 46,168" fill="url(#tf)"/>',
      '<polyline points="' + poly(p2) + '" fill="none" stroke="#3E8BFF" stroke-width="1.4" stroke-dasharray="4 4" opacity=".8"/>',
      '<polyline points="' + poly(p1) + '" fill="none" stroke="#FF3B4E" stroke-width="2"/>',
      p1.map(function (q, i) { return (i === p1.length - 1 || i % 4 === 0) ? '<circle cx="' + q[0] + '" cy="' + q[1] + '" r="' + (i === p1.length - 1 ? 4 : 2.2) + '" fill="#FF3B4E" stroke="#0C1016" stroke-width="1.5"/>' : ''; }).join(''),
      '<rect x="512" y="6" width="116" height="34" fill="#11161F" stroke="rgba(236,240,246,.18)"/>',
      '<text x="522" y="20" font-family="Consolas,monospace" font-size="7" fill="#8A96A8" letter-spacing="1">DEC / CURRENT</text>',
      '<text x="522" y="33" font-family="Exo 2,Segoe UI,sans-serif" font-size="13" fill="#F2F3EF">14.27</text><text x="566" y="33" font-family="Consolas,monospace" font-size="8" fill="#3DDC97">+0.42</text>',
      months.map(function (m, i) { var x = 46 + (618 - 46) * i / 5; return '<text x="' + x + '" y="190" text-anchor="' + (i === 0 ? 'start' : i === 5 ? 'end' : 'middle') + '" font-family="Consolas,monospace" font-size="7.5" fill="#5E6A7A">' + m + '</text>'; }).join(''),
      '</svg>'
    ].join('');

    var sc = F.track.slice(0, 10).map(function (t) {
      var x = 46 + (t.c - 13.0) / 2.0 * 580;
      var y = 132 - (parseFloat(t.pot) - 13.0) / 4.0 * 110;
      var col = t.diff === 'forbidden' ? '#FF3B4E' : (t.diff === 'evolved' ? '#3E8BFF' : (t.diff === 'ultimate' ? '#FF6273' : '#8A96A8'));
      return '<circle cx="' + x.toFixed(1) + '" cy="' + y.toFixed(1) + '" r="' + (t.diff === 'forbidden' ? 4.5 : 3.5) + '" fill="' + col + '" fill-opacity=".85" stroke="#0C1016" stroke-width="1.2"/>';
    }).join('');
    var scatterSvg = [
      '<svg class="chart" viewBox="0 0 640 160" preserveAspectRatio="none" aria-label="定数与单曲潜力散点示意">',
      '<defs><linearGradient id="sf" x1="0" y1="0" x2="1" y2="0"><stop stop-color="#FF3B4E" stop-opacity=".25"/><stop offset="1" stop-color="#FF3B4E" stop-opacity="0"/></linearGradient></defs>',
      '<polygon points="46,132 626,132 626,84 46,114" fill="url(#sf)"/>',
      '<line x1="46" y1="132" x2="626" y2="132" stroke="rgba(236,240,246,.2)"/><line x1="46" y1="22" x2="46" y2="132" stroke="rgba(236,240,246,.2)"/>',
      [13.0, 13.5, 14.0, 14.5, 15.0].map(function (v) { var x = 46 + (v - 13) / 2 * 580; return '<line x1="' + x + '" y1="22" x2="' + x + '" y2="132" stroke="rgba(236,240,246,.06)"/><text x="' + x + '" y="148" text-anchor="middle" font-family="Consolas,monospace" font-size="7.5" fill="#5E6A7A">' + v.toFixed(1) + '</text>'; }).join(''),
      [13, 14, 15, 16, 17].map(function (v) { var y = 132 - (v - 13) / 4 * 110; return '<text x="40" y="' + (y + 3) + '" text-anchor="end" font-family="Consolas,monospace" font-size="7.5" fill="#5E6A7A">' + v + '</text>'; }).join(''),
      '<path d="M46 114 626 84" stroke="rgba(62,139,255,.55)" stroke-dasharray="4 4"/>',
      sc,
      '<text x="594" y="44" font-family="Consolas,monospace" font-size="7" fill="#73ABFF">TREND +1.5</text>',
      '</svg>'
    ].join('');

    var body = [
      '<div class="page-head"><div><div class="kicker">INSIGHTS <span>/ 数据总览 · 规划中</span></div><h1>数据总览 <small>DATA SUMMARY</small></h1><div class="sub">把长期记录汇成趋势、分布与洞察，回答那个最重要的问题：我到底在进步吗？</div></div><div class="page-actions"><span class="chip chip--amber">规划中 · CONCEPT</span><span class="demo-tag"><i></i>DEMO DATA</span></div></div>',
      '<div class="stat-row">',
      '<div class="mini-stat red"><div class="ic-box">' + ic('activity') + '</div><div><div class="l">CURRENT POTENTIAL</div><div class="v">14.27 <small>近 30 天 +0.42</small></div></div></div>',
      '<div class="mini-stat blue"><div class="ic-box">' + ic('target') + '</div><div><div class="l">B30 AVERAGE</div><div class="v">14.31 <small>近 7 天 +0.04</small></div></div></div>',
      '<div class="mini-stat mint"><div class="ic-box">' + ic('history') + '</div><div><div class="l">TOTAL DIVES</div><div class="v">1,284 <small>平均每天 6.2 次</small></div></div></div>',
      '<div class="mini-stat"><div class="ic-box">' + ic('star') + '</div><div><div class="l">BEST SINGLE</div><div class="v">16.54 <small>Trajectory of Hope</small></div></div></div>',
      '</div>',
      '<div class="ds-grid">',
      '<div class="ds-col">',
      '<div class="chart-card trend-card"><div class="ch"><h3>潜力趋势 <span>POTENTIAL OVER TIME</span></h3><div class="legend"><span><i></i>当前潜力</span><span><i class="b"></i>B30 均分</span></div></div>' + trendSvg + '</div>',
      '<div class="chart-card scatter-card"><div class="ch"><h3>定数 × 单曲潜力 <span>CONST vs PTT</span></h3><div class="legend"><span><i></i>Forbidden</span><span><i class="b"></i>Evolved</span></div></div>' + scatterSvg + '</div>',
      '</div>',
      '<div class="ds-col">',
      '<div class="insight-card"><div class="ih"><h3>轨迹洞察 <span style="font-family:var(--font-mono);font-size:8px;color:var(--text-4);letter-spacing:.12em;font-weight:400">INSIGHTS</span></h3><span class="demo-tag"><i></i>DEMO</span></div>',
      '<div class="insight-item"><div class="ico mint">' + ic('shield') + '</div><div><b>Forbidden 是最稳的难度</b><span>B30 中 14 首来自 Forbidden，平均单曲潜力最高，失误率最低。</span></div></div>',
      '<div class="insight-item"><div class="ico">' + ic('zap') + '</div><div><b>Evolved 仍有 0.18 的提升空间</b><span>3 首 Evolved 曲目低于同定数均值，优先练习收益最大。</span></div></div>',
      '<div class="insight-item"><div class="ico red">' + ic('activity') + '</div><div><b>最近 7 天上升 +0.14</b><span>连续 5 天有新成绩入账，R10 正在快速追赶 B30。</span></div></div></div>',
      '<div class="dist-card"><div class="ch"><h3>难度分布 <span style="font-family:var(--font-mono);font-size:8px;color:var(--text-4);letter-spacing:.12em;font-weight:400">BY B30</span></h3></div>',
      '<div class="dist-row"><div class="top"><span>Forbidden</span><span>14 首 · 46.7%</span></div><div class="track"><i style="width:46.7%"></i></div></div>',
      '<div class="dist-row"><div class="top"><span>Ultimate</span><span>9 首 · 30.0%</span></div><div class="track"><i style="width:30%"></i></div></div>',
      '<div class="dist-row"><div class="top"><span>Evolved</span><span>5 首 · 16.7%</span></div><div class="track"><i style="width:16.7%"></i></div></div>',
      '<div class="dist-row"><div class="top"><span>Minimal</span><span>2 首 · 6.6%</span></div><div class="track"><i style="width:6.6%"></i></div></div>',
      '<div class="ds-foot"><span>WINDOW / 近 180 天</span><span>SOURCE / 本地 1,284 条记录</span><span>概念提案 · 非已实现功能</span></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('data-summary', 'data-summary', '<span>COMMUNITY</span><b>/</b><span>数据总览</span>', body);
  };

  /* -------------------------------------------------------------- INPUT DISPLAY */
  F.inputDisplay = function () {
    var keys = ['A', 'S', 'D', 'F', 'J', 'K', 'L', ';'];
    var body = [
      '<div class="page-head"><div><div class="kicker">INPUT <span>/ 按键显示 · 规划中</span></div><h1>按键显示 <small>INPUT DISPLAY</small></h1><div class="sub">让每一次敲击被看见。在画面下方以游戏化 HUD 显示按键、判定与连击，支持多种布局与点击穿透。</div></div><div class="page-actions"><span class="chip chip--amber">规划中 · CONCEPT</span><span class="demo-tag"><i></i>DEMO PREVIEW</span></div></div>',
      '<div class="input-grid">',
      '<div class="studio-side">',
      '<div class="studio-card"><div class="card__h"><div class="card__title">布局与显示 <span class="en">LAYOUT</span></div></div>',
      '<div class="field"><label>键位布局 <span>KEY LAYOUT</span></label><div class="seg" style="width:100%;justify-content:space-between"><button>4 键</button><button>6 键</button><button class="is-on">8 键</button></div></div>',
      '<div class="field"><label>触发显示 <span>TRIGGER</span></label><div class="seg" style="width:100%;justify-content:space-between"><button class="is-on">全部</button><button>仅按下</button><button>仅长按</button></div></div></div>',
      '<div class="studio-card"><div class="card__h"><div class="card__title">显示选项 <span class="en">OPTIONS</span></div></div>',
      '<div class="switch-row"><div><div class="t">显示判定结果</div><div class="d">在按键上方短暂弹出 PERFECT / GREAT</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">显示连击数</div><div class="d">右侧显示当前 COMBO 计数</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">点击穿透</div><div class="d">不拦截鼠标与触控，覆盖层只读</div></div><div class="switch is-on"><i></i></div></div></div>',
      '<div class="studio-card"><div class="card__h"><div class="card__title">外观微调 <span class="en">APPEARANCE</span></div></div>',
      '<div class="f-label">按键尺寸 <span>58 px</span></div><div class="slider"><i style="width:58%"></i><b style="left:58%"></b></div>',
      '<div class="f-label" style="margin-top:11px">背景不透明度 <span>86%</span></div><div class="slider"><i style="width:86%"></i><b style="left:86%"></b></div>',
      '<div class="f-label" style="margin-top:11px">淡出延迟 <span>300 ms</span></div><div class="slider"><i style="width:45%"></i><b style="left:45%"></b></div></div>',
      '<div class="studio-card" style="flex:1"><div class="card__h"><div class="card__title">键位预览 <span class="en">KEY MAP</span></div></div><div class="studio-meta"><span>LAYOUT</span><b>8 KEYS · 自定义</b></div><div class="studio-meta"><span>ACTIVE</span><b>F / J · 长按 K</b></div><button class="btn btn--primary btn--block btn--sm" style="margin-top:8px">' + ic('play') + ' 测试按键</button></div>',
      '</div>',
      '<div class="pw-right">',
      '<div class="input-preview" style="flex:1">',
      '<div class="stage-tag"><i></i>LIVE INPUT <b>/ 实时按键示意</b></div><div class="stage-sub">CONCEPT PREVIEW · 键位可自定义</div>',
      '<div class="input-feedback"><div class="judge"><small>JUDGEMENT</small>PERFECT</div><div class="combo">COMBO <b>128</b></div></div>',
      '<div class="key-hud"><div class="kh"><div class="l"><i></i>INPUT STREAM / 8K LAYOUT</div><div class="r">FPS 60 · LATENCY 4ms</div></div>',
      '<div class="keys">' + keys.map(function (k, i) {
        var cls = i === 3 ? ' is-down' : (i === 4 ? ' is-down blue' : '');
        return '<div class="key' + cls + '"><span class="tick">K' + (i + 1) + '</span>' + k + '</div>';
      }).join('') + '</div></div>',
      '</div>',
      '<div class="input-legend"><div class="lg"><span class="keycap red">DOWN</span><div class="txt"><b>按下</b><span>KEY DOWN · 红</span></div></div><div class="lg"><span class="keycap">UP</span><div class="txt"><b>松开</b><span>KEY UP · 回落</span></div></div><div class="lg"><span class="keycap blue">HOLD</span><div class="txt"><b>长按</b><span>HOLD · 蓝</span></div></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('input-display', 'input-display', '<span>TOOLS</span><b>/</b><span>按键显示</span>', body);
  };
})();
