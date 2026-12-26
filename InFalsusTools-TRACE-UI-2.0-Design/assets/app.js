/* TRACE UI 2.0 — gallery composition & lightweight preview behaviour (design draft only) */
(function () {
  var F = window.Falsus, ic = F.icon;
  function currentTheme() {
    return document.documentElement.getAttribute('data-theme') === 'light' ? 'light' : 'dark';
  }

  function applyTheme(theme) {
    theme = theme === 'light' ? 'light' : 'dark';
    document.documentElement.setAttribute('data-theme', theme);
    var lightLink = document.getElementById('themeLight');
    if (lightLink) lightLink.disabled = theme !== 'light';
    var meta = document.querySelector('meta[name="theme-color"]');
    if (meta) meta.setAttribute('content', theme === 'light' ? '#EEF0F3' : '#07090C');
    var scheme = document.querySelector('meta[name="color-scheme"]');
    if (scheme) scheme.setAttribute('content', theme === 'light' ? 'light' : 'dark');
    Array.prototype.forEach.call(document.querySelectorAll('[data-theme-set]'), function (b) {
      b.setAttribute('aria-pressed', b.getAttribute('data-theme-set') === theme ? 'true' : 'false');
    });
    var fab = document.querySelector('[data-theme-toggle]');
    if (fab) {
      var label = fab.querySelector('.theme-fab__label');
      if (label) label.textContent = theme === 'light' ? 'LIGHT' : 'DARK';
      fab.setAttribute('aria-label', theme === 'light' ? '当前为日光模式，点击切换到暗夜模式' : '当前为暗夜模式，点击切换到日光模式');
    }
  }

  function clearThemeParam() {
    try {
      if (location.search.indexOf('theme=') >= 0) {
        var url = new URL(location.href);
        url.searchParams.delete('theme');
        history.replaceState(null, '', url.href);
      }
    } catch (e) {}
  }

  function toggleTheme() {
    var next = currentTheme() === 'light' ? 'dark' : 'light';
    applyTheme(next);
    clearThemeParam();
  }

  var SCREENS = [
    {
      id: 'home', fn: 'home', en: 'HOME', title: '总览 Dashboard', group: 'CORE EXPERIENCE',
      desc: '打开工具的第一眼：当前潜力、最近一次游玩、今日专注目标与快捷入口，全部在一个屏内读完。',
      notes: [
        ['FOCUS / 视觉焦点', '14.27 是全屏唯一的大数字，红色只留给潜力与主操作；其余信息退到冷灰层级。'],
        ['STRUCTURE / 结构', '左宽右窄双栏：左侧回答“我现在怎样”，右侧回答“接下来做什么”。'],
        ['DATA / 一致性', '最近游玩与 B30 均分使用同一份示例档案，与后续屏幕保持连续。']
      ]
    },
    {
      id: 'modules', fn: 'modules', en: 'MODULES', title: '工作台 Modules', group: 'CORE EXPERIENCE',
      desc: '把工具集按玩家任务重新分组：常玩模块置前，规划中模块明确标记，每张卡片都说明输入与产出。',
      notes: [
        ['ENTRY / 入口', '卡片以封面式大标题区分模块，底部固定“打开”动作，降低在多个工具间迷路的概率。'],
        ['HONESTY / 状态', '未实现模块不隐藏、不伪装可用：琥珀色 PLANNED 标签与降低的对比度同时出现。'],
        ['RHYTHM / 节奏', '首行 3 张主卡 + 次行 5 张工具卡，常用项在首屏，长尾能力退到第二行。']
      ]
    },
    {
      id: 'potential-window', fn: 'potentialWindow', en: 'OVERLAY', title: '潜力悬浮窗 Potential Window', group: 'CORE EXPERIENCE',
      desc: '游戏之外的轻量悬浮层：不遮挡游玩区域，用一句话告诉你潜力变化与新的高光时刻。',
      notes: [
        ['LIVE / 实时', '潜力值使用等宽数字与极轻的红蓝错位，变化量用薄荷绿表示上升，一眼可读。'],
        ['SAFE AREA / 安全区', '悬浮窗设计尺寸 342 × 128，放置在屏幕右上角，避开游戏判定区与连击显示。'],
        ['AFTER DIVE / 结束态', '一局结束后切到“高光卡片”，显示本局最佳曲目与总潜力变化，可一键生成潜力图。']
      ]
    },
    {
      id: 'history', fn: 'history', en: 'HISTORY', title: '游玩记录 Play Histories', group: 'CORE EXPERIENCE',
      desc: '完整归档每一次 Dive：表格浏览、按难度与曲目筛选，右侧 Inspector 解释这次成绩如何计入潜力。',
      notes: [
        ['MASTER–DETAIL / 主从结构', '左侧表格负责扫描与定位，右侧 Inspector 负责解释；选中行用红色左边线标记。'],
        ['TRANSPARENCY / 可解释', '潜力拆解把 14.80 + 1.00 + 0.741 = 16.54 直接写出，玩家不需要猜算法。'],
        ['DENSITY / 信息密度', '行高 55px、等宽数字右对齐；时间列弱化，分数与潜力保持最高可读性。']
      ]
    },
    {
      id: 'potential-image', fn: 'potentialImage', en: 'POSTER', title: '潜力图生成 Potential Image', group: 'STUDIO',
      desc: '把 B30 与最近成绩排成可分享的档案海报。左侧负责参数与导出，右侧所见即所得。',
      notes: [
        ['STUDIO / 工作台', '输出设置、快捷操作、版式信息三张卡片固定左侧；预览占据主要面积并保持 3:4 比例。'],
        ['POSTER / 海报美术', '海报允许比工具界面更张扬：红蓝对角光、超大潜力数字、切角品牌栏，像一张可收藏的档案卡。'],
        ['EXPORT / 导出', '主操作“生成到文件”为红色，次操作“生成到剪贴板”为蓝色，底部 toast 给出文件名与尺寸。']
      ]
    },
    {
      id: 'achievements-image', fn: 'achievementsImage', en: 'GALLERY', title: '成就图生成 Achievements Image', group: 'STUDIO',
      desc: '按定数区间与难度筛选高光曲目，生成 3×4 的成就陈列海报。每一张卡片都是一次被记住的突破。',
      notes: [
        ['FILTER / 筛选', '最低 / 最高定数与四个难度多选并排，筛选结果数量实时显示在左侧第三张卡片。'],
        ['GALLERY / 陈列', '12 张曲绘卡片保持统一比例，评级角标红 / 蓝 / 薄荷三色，海报底部重复筛选条件，方便截图传播。'],
        ['CONSISTENCY / 复用', '与潜力图共享同一套 studio 栅格、输出控件与 toast 反馈，只替换海报模板。']
      ]
    },
    {
      id: 'ranking', fn: 'ranking', en: 'RANKING', title: '排行榜 Ranking', group: 'COMMUNITY',
      desc: '以曲目为中心的社区榜单：左边选曲，中间看排名，右边读懂社区定数。',
      notes: [
        ['THREE PANES / 三栏', '258 / 自适应 / 280 三栏：选曲、排名、定数解释互不打断，窄屏时可折叠右侧。'],
        ['SELF / 自己', 'AsindE 行用蓝色左边线与 YOU 标签高亮，前三名用领奖台强化竞技氛围，但不使用金色。'],
        ['DEMO / 演示', '所有昵称、分数与样本数均为演示数据；顶部常驻“非真实榜单”提示，避免误导。']
      ]
    },
    {
      id: 'data-summary', fn: 'dataSummary', en: 'INSIGHTS', title: '数据总览 Data Summary', group: 'COMMUNITY', planned: true,
      desc: '规划中的长期数据视图：潜力趋势、定数 × 单曲潜力散点、难度分布与自动洞察。',
      notes: [
        ['PLANNED / 规划中', '顶部用琥珀色“规划中 · CONCEPT”明确标注；图表数据为演示样本，不代表已实现的分析能力。'],
        ['READING / 可读性', '趋势图默认展示两条线（当前潜力与 B30 均分），右侧洞察卡把“图说明了什么”翻译成三句人话。'],
        ['DENSITY / 留白', '左列两张图、右列洞察与分布，保持一屏内看完；不为图表添加多余装饰。']
      ]
    },
    {
      id: 'input-display', fn: 'inputDisplay', en: 'INPUT', title: '按键显示 Input Display', group: 'TOOLS & TUNING', planned: true,
      desc: '规划中的按键显示覆盖层：8 键 HUD、判定文字、连击计数与点击穿透。',
      notes: [
        ['CONCEPT / 概念', '本屏为规划模块：顶部标注“规划中”，所有开关与滑块只作视觉演示，不连接真实输入。'],
        ['READABILITY / 可读性', '按下为红、长按为蓝、松开回落为冷灰；按键尺寸、不透明度与淡出延迟都可调。'],
        ['HUD / 游戏化', '底部输入流做成游戏 HUD，但保持克制：只出现判定、连击与键位，不遮挡画面中央。']
      ]
    },
    {
      id: 'game-tweak', fn: 'gameTweak', en: 'TWEAK', title: '游戏调校 Game Tweak', group: 'TOOLS & TUNING', planned: true,
      desc: '规划中的离线练习参数面板：预设、覆盖与诊断，强调安全边界与可回滚。',
      notes: [
        ['SAFETY / 安全', '概念稿顶部常驻“不会读取、修改或写入任何游戏文件”的提示；右侧安全边界说明只写配置副本、先备份。'],
        ['PRESETS / 预设', '原版体验 / 练习模式 / 演出优先三张单选卡，选中项用红色描边与实心圆点标记。'],
        ['DIAGNOSTICS / 诊断', '右侧先给出游戏检测、路径、权限与备份状态，再谈参数，让进阶用户知道自己在改什么。']
      ]
    },
    {
      id: 'terminal', fn: 'terminal', en: 'CONSOLE', title: '终端 Terminal', group: 'TOOLS & TUNING', planned: true,
      desc: '面向进阶用户的命令行工作台：左侧会话日志，右侧常用命令即点即用。',
      notes: [
        ['CONCEPT / 概念', '命令名与输出为概念示意，实际参数以项目实现为准；本设计不执行任何真实命令。'],
        ['LOG / 日志语言', '等宽字体 + 时间戳 + INFO / OK / WARN 分级着色；成功用薄荷绿，警告用琥珀，错误用红。'],
        ['DISCOVERY / 可发现性', '右侧命令面板列出高频命令与一句解释，降低必须背诵参数的负担。']
      ]
    },
    {
      id: 'settings', fn: 'settings', en: 'SETTINGS', title: '设置 Settings', group: 'SYSTEM',
      desc: '把路径、数据算法、外观、更新与备份收拢到两列卡片里，任何改动都有明确落点。',
      notes: [
        ['NAV / 分组', '左侧 198px 分类导航，红色左边线标记当前分组；底部固定配置文件与工作区信息。'],
        ['SCAN / 扫描', '两列卡片把相关内容并置：左列偏“输入与数据”，右列偏“外观、更新与备份”。'],
        ['REASSURANCE / 安心', '只读原则、最近备份与“所有更改保存在本机”同时出现，设置页不制造焦虑。']
      ]
    },
    {
      id: 'more', fn: 'more', en: 'ABOUT', title: '更多 / 关于 More & About', group: 'SYSTEM',
      desc: '关于页不只是版本号：用一句品牌主张、开源许可与隐私承诺收尾。',
      notes: [
        ['BRAND / 品牌', '左侧大卡片用切角、六边形与红蓝光晕收束整套视觉；一句“让每一次 Dive，都有迹可循”点题。'],
        ['LINKS / 链接', '右侧链接列表覆盖仓库、反馈、许可、设计系统、开发者文档与致谢，全部带图标与一句说明。'],
        ['PRIVACY / 隐私', '蓝色隐私卡明确“没有遥测、没有后台账户、没有隐藏网络请求”，并用非官方声明划清边界。']
      ]
    },
    {
      id: 'onboarding', fn: 'onboarding', en: 'ONBOARDING', title: '首次启动 Onboarding', group: 'SYSTEM',
      desc: '首次启动只需三步：选目录、起名字、同步记录。品牌红蓝在这里第一次同时出现。',
      notes: [
        ['WIZARD / 三步', '左侧步骤条清楚标出已完成 / 当前 / 未开始；当前步骤用红色编号与微光强调。'],
        ['PROFILE / 玩家名', '输入框带 @ 前缀、字符规则与可用性反馈，下方实时预览它将出现在海报上的样子。'],
        ['EXIT / 可退出', '“稍后再说”弱化但始终可见；不强制用户在一次向导里完成所有事情。']
      ]
    }
  ];

  var NAV = [
    { group: 'START', items: [
      { no: '00', label: '封面', en: 'COVER', href: '#cover' },
      { no: '01', label: '设计系统', en: 'SYSTEM', href: '#foundations' },
      { no: '02', label: '信息架构', en: 'IA', href: '#ia' }
    ] },
    { group: 'CORE EXPERIENCE', items: SCREENS.slice(0, 4).map(function (s, i) { return { no: '03.' + (i + 1), label: s.title.split(' ')[0], en: s.en, href: '#screen-' + s.id }; }) },
    { group: 'STUDIO', items: SCREENS.slice(4, 6).map(function (s, i) { return { no: '03.' + (i + 5), label: s.title.split(' ')[0], en: s.en, href: '#screen-' + s.id }; }) },
    { group: 'COMMUNITY', items: SCREENS.slice(6, 8).map(function (s, i) { return { no: '03.' + (i + 7), label: s.title.split(' ')[0], en: s.en, href: '#screen-' + s.id }; }) },
    { group: 'TOOLS & TUNING', items: SCREENS.slice(8, 11).map(function (s, i) { return { no: '03.' + (i + 9), label: s.title.split(' ')[0], en: s.en, href: '#screen-' + s.id }; }) },
    { group: 'SYSTEM', items: SCREENS.slice(11).map(function (s, i) { return { no: '03.' + (i + 12), label: s.title.split(' ')[0].replace(' / 关于', ''), en: s.en, href: '#screen-' + s.id }; }) },
    { group: 'QUALITY', items: [
      { no: '04', label: '状态与反馈', en: 'STATES', href: '#states' },
      { no: '05', label: '交付说明', en: 'HANDOFF', href: '#handoff' }
    ] }
  ];

  function screenSection(s, i) {
    var no = '03.' + (i + 1);
    var badge = s.planned ? 'PLANNED · 概念稿' : 'LIVE · 按现有能力设计';
    var html = F[s.fn]();
    return [
      '<section class="g-section screen-section" id="screen-' + s.id + '" data-screen="' + s.id + '">',
      F.secHead(no, s.en, s.title, s.desc, badge),
      '<div class="stage">',
      '<div class="stage__bar"><span class="lights"><i></i><i></i><i></i></span><span class="tag">1440 × 900</span><span>SCREEN ' + String(i + 1).padStart(2, '0') + ' / ' + s.en + '</span><span class="grow"></span><button class="expand" data-expand="' + s.id + '">' + ic('maximize') + ' FULLSCREEN PREVIEW</button></div>',
      '<div class="screen-holder">' + html + '</div>',
      '</div>',
      F.notes(s.notes),
      '</section>'
    ].join('\n');
  }

  function handoff() {
    var cols = [
      ['A.01', '设计范围 / SCOPE', [
        '14 个 1440 × 900 高保真界面：10 个按现有能力设计，4 个明确标记为规划中。',
        '一套可复用的基础规范：颜色、字体、切角、六边形、涂黑条、反馈与动效时长。',
        '状态板覆盖危险确认、成功 / 警告 / 错误 / 信息 toast、骨架屏、空状态、字段错误与 tooltip。'
      ]],
      ['A.02', '交互原则 / INTERACTION', [
        '一屏一个红色实心主按钮；危险操作使用红色实心 + 默认焦点在“取消”。',
        '悬停只做轻微提亮与描边（140ms），面板切换 220ms，数字滚动 420ms，不做夸张位移。',
        '规划中模块保留入口并显式标注；不可用功能绝不伪装成已实现。'
      ]],
      ['A.03', '实现映射 / IMPLEMENTATION', [
        '所有颜色、间距、字号来自 falsus.css 顶部的 CSS 变量，可直接映射到现有前端主题层。',
        '应用壳固定为 236px 左侧导航 + 56px 顶栏 + 主内容区；表格 / Inspector 为可复用的主从布局。',
        '海报模板由纯 HTML / CSS 构建，可替换为 Canvas 或截图导出；参数面板与 toast 可独立复用。'
      ]],
      ['A.04', '数据与边界 / BOUNDARIES', [
        '全部数字、昵称、榜单与日志均为 DEMO DATA，仅用于展示版式与信息层级。',
        '曲绘素材沿用参考设计中的游戏素材；正式发布前请确认素材使用许可。',
        '本交付为设计稿，不包含生产代码改动；游戏调校、终端等规划模块不代表已可用的真实能力。'
      ]]
    ];
    return [
      '<section class="g-section" id="handoff">',
      F.secHead('05', 'HANDOFF & BOUNDARIES', '交付说明', '这是一份只读的设计提案：没有改动任何生产代码，也没有写入游戏目录。下面说明范围、交互原则与实现映射。'),
      '<div class="board two">',
      cols.map(function (c) {
        return '<div class="panel"><div class="panel__h"><span class="id">' + c[0] + '</span><h3>' + c[1] + '</h3></div><ul class="handoff-list">' + c[2].map(function (t) { return '<li>' + t + '</li>'; }).join('') + '</ul></div>';
      }).join(''),
      '</div>',
      '</section>'
    ].join('\n');
  }

  function render() {
    var nav = NAV.map(function (g) {
      return '<div class="g-nav__group"><div class="g-nav__label"><b>/</b>' + g.group + '</div>' + g.items.map(function (it) {
        return '<a class="g-nav__item" href="' + it.href + '" data-href="' + it.href + '" title="' + it.label + '"><span class="no">' + it.no + '</span>' + it.label + '</a>';
      }).join('') + '</div>';
    }).join('');
    document.getElementById('gNav').innerHTML = nav;
    document.getElementById('brandMark').innerHTML = F.logo();

    var main = [
      F.cover(),
      F.foundations(),
      F.ia(),
      '<div class="screens-wrap">',
      SCREENS.map(screenSection).join('\n'),
      '</div>',
      F.statesBoard(),
      handoff(),
      '<footer class="g-footer"><div><b>TRACE UI 2.0</b> / IN FALSUS TOOLS UI REDESIGN PROPOSAL</div><div>DESIGN DRAFT · 2026.12 · NO PRODUCTION CODE CHANGED</div></footer>'
    ].join('\n');
    document.getElementById('gMain').innerHTML = main;
  }

  function fitScreens() {
    if (document.body.classList.contains('is-full')) return;
    Array.prototype.forEach.call(document.querySelectorAll('.screen-holder'), function (h) {
      var stage = h.parentElement;
      if (!stage) return;
      var cs = getComputedStyle(stage);
      var avail = stage.clientWidth - parseFloat(cs.paddingLeft) - parseFloat(cs.paddingRight);
      var s = Math.max(.35, Math.min(1, avail / 1440));
      h.style.setProperty('--s', s.toFixed(4));
    });
  }

  var fullId = null;
  function fitFull() {
    if (!fullId) return;
    var holder = document.querySelector('#screen-' + fullId + ' .screen-holder');
    if (!holder) return;
    var s = Math.min(1, window.innerWidth / 1440, window.innerHeight / 900);
    holder.style.setProperty('--full-s', s.toFixed(4));
  }
  function enterFull(id) {
    exitFull(true);
    var sec = document.getElementById('screen-' + id);
    if (!sec) return;
    fullId = id;
    sec.classList.add('is-target');
    document.body.classList.add('is-full');
    fitFull();
  }
  function exitFull(silent) {
    if (!fullId) return;
    var prev = document.getElementById('screen-' + fullId);
    if (prev) prev.classList.remove('is-target');
    document.body.classList.remove('is-full');
    fullId = null;
    if (!silent) fitScreens();
  }

  function updateScroll() {
    var bar = document.getElementById('progressBar');
    var doc = document.documentElement;
    var max = doc.scrollHeight - window.innerHeight;
    var p = max > 0 ? Math.max(0, Math.min(1, window.scrollY / max)) : 0;
    if (bar) bar.style.width = (p * 100).toFixed(2) + '%';
    if (document.body.classList.contains('is-full')) return;
    var links = document.querySelectorAll('.g-nav__item');
    var current = '#cover';
    Array.prototype.forEach.call(document.querySelectorAll('#cover, .g-section[id]'), function (sec) {
      if (sec.getBoundingClientRect().top <= 180) current = '#' + sec.id;
    });
    Array.prototype.forEach.call(links, function (a) {
      a.classList.toggle('is-active', a.getAttribute('data-href') === current);
    });
  }

  function bind() {
    document.addEventListener('click', function (e) {
      var themeBtn = e.target.closest('[data-theme-set]');
      if (themeBtn) {
        e.preventDefault();
        applyTheme(themeBtn.getAttribute('data-theme-set'));
        clearThemeParam();
        return;
      }
      var themeFab = e.target.closest('[data-theme-toggle]');
      if (themeFab) {
        e.preventDefault();
        toggleTheme();
        return;
      }
      var exp = e.target.closest('[data-expand]');
      if (exp) {
        e.preventDefault();
        enterFull(exp.getAttribute('data-expand'));
        return;
      }
      var goto = e.target.closest('[data-goto]');
      if (goto) {
        e.preventDefault();
        var targetId = goto.getAttribute('data-goto');
        if (document.body.classList.contains('is-full')) {
          enterFull(targetId);
        } else {
          var targetSec = document.getElementById('screen-' + targetId);
          if (targetSec) targetSec.scrollIntoView({ behavior: 'smooth', block: 'start' });
        }
        return;
      }
      var navLink = e.target.closest('.g-nav__item');
      if (navLink) {
        exitFull(true);
        return;
      }
      var seg = e.target.closest('.seg button');
      if (seg && !seg.disabled) {
        var parent = seg.parentElement;
        Array.prototype.forEach.call(parent.querySelectorAll('button'), function (b) { b.classList.remove('is-on'); });
        seg.classList.add('is-on');
        return;
      }
      var sw = e.target.closest('.switch');
      if (sw) { sw.classList.toggle('is-on'); return; }
      var preset = e.target.closest('.preset');
      if (preset) {
        Array.prototype.forEach.call(preset.parentElement.querySelectorAll('.preset'), function (p) { p.classList.remove('is-on'); });
        preset.classList.add('is-on');
        return;
      }
      var tc = e.target.closest('.toggle-chip');
      if (tc) { tc.classList.toggle('is-on'); return; }
      var sn = e.target.closest('.set-nav a');
      if (sn) {
        Array.prototype.forEach.call(sn.parentElement.querySelectorAll('a'), function (a) { a.classList.remove('is-on'); });
        sn.classList.add('is-on');
        return;
      }
      var tb = e.target.closest('.term-bar .tb');
      if (tb && tb.textContent.indexOf('CLEAR') >= 0) {
        var term = tb.closest('.term-main');
        if (term) {
          var body = term.querySelector('.term-body');
          if (body) body.innerHTML = '<div class="tline gap"><span class="tm">17:14:10</span><span class="lv info">INFO</span><span class="mod">console</span><span class="msg">screen cleared · demo session continues</span></div>';
        }
      }
    });

    document.addEventListener('keydown', function (e) {
      if (e.key === 'Escape') exitFull(false);
    });

    var ticking = false;
    window.addEventListener('scroll', function () {
      if (ticking) return;
      ticking = true;
      window.requestAnimationFrame(function () { updateScroll(); ticking = false; });
    }, { passive: true });
    window.addEventListener('resize', function () { fitScreens(); fitFull(); });
  }

  function init() {
    render();
    applyTheme(currentTheme());
    bind();
    fitScreens();
    updateScroll();
    window.setTimeout(function () { fitScreens(); updateScroll(); }, 120);
  }

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);
  else init();
})();
