/* TRACE UI 2.0 — planned modules, settings, about, onboarding, state board */
(function () {
  var F = window.Falsus, ic = F.icon;
  var planned = '<span class="chip chip--amber"><i></i>规划中 · CONCEPT</span>';

  /* --------------------------------------------------------------- GAME TWEAK */
  F.gameTweak = function () {
    var body = [
      '<div class="page-head"><div><div class="kicker">TOOLS <span>/ 游戏调校 · 规划中</span></div><h1>游戏调校 <small>GAME TWEAK</small></h1><div class="sub">把常用练习参数集中到一个面板：预设、覆盖与诊断。所有改动先写备份，再应用到游戏配置。</div></div><div class="page-actions">' + planned + '</div></div>',
      '<div class="concept-banner">' + ic('alert') + '<div><b>概念稿 · 未实现</b>本屏仅展示 Game Tweak 的交互与视觉方案。当前版本不会读取、修改或写入任何游戏文件。</div></div>',
      '<div class="tweak-grid">',
      '<div class="tweak-panel">',
      '<div class="preset-row">',
      '<div class="preset"><span class="radio"></span>' + ic('gamepad') + '<b>原版体验</b><span>不覆盖任何参数，保持游戏默认演出与手感。</span></div>',
      '<div class="preset is-on"><span class="radio"></span>' + ic('target') + '<b>练习模式</b><span>0.75× 速度、判定偏移 +12ms，适合拆段攻克。</span></div>',
      '<div class="preset"><span class="radio"></span>' + ic('sparkles') + '<b>演出优先</b><span>高亮背景与音符，保留完整判定反馈。</span></div>',
      '</div>',
      '<div class="card__h"><div class="card__title">参数覆盖 <span class="en">OVERRIDES</span></div><span class="demo-tag"><i></i>NOT APPLIED</span></div>',
      '<div class="set-cols">',
      '<div><div class="field"><label>游玩速度 <span>SPEED</span></label><div class="select"><span class="val">0.75×（练习）</span>' + ic('chevronDown') + '</div></div><div class="field"><label>判定偏移 <span>OFFSET</span></label><div class="input"><input type="text" value="+12 ms" aria-label="判定偏移"></div><div class="hint">正值表示判定整体后移，范围 −100 ~ +100 ms</div></div></div>',
      '<div><div class="field"><label>音符大小 <span>NOTE SIZE</span></label><div class="select"><span class="val">100%（标准）</span>' + ic('chevronDown') + '</div></div><div class="field"><label>背景亮度 <span>BRIGHTNESS</span></label><div class="slider"><i style="width:70%"></i><b style="left:70%"></b></div><div class="slider-meta"><span>较暗</span><span>70%</span><span>原始</span></div></div></div>',
      '</div>',
      '<div class="rule" style="height:1px;background:var(--line-1);margin:4px 0 2px"></div>',
      '<div class="switch-row"><div><div class="t">镜像模式</div><div class="d">左右翻转音符轨道，不改变谱面判定</div></div><div class="switch"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">隐藏判定文字</div><div class="d">只保留打击特效，适合录制纯净手元</div></div><div class="switch is-on"><i></i></div></div>',
      '<div class="switch-row"><div><div class="t">自动播放（Auto Play）</div><div class="d">仅用于预览谱面，不记录成绩</div></div><div class="switch"><i></i></div></div>',
      '<div class="tweak-actions"><button class="btn btn--ghost">' + ic('rotate') + ' 恢复默认</button><button class="btn">' + ic('save') + ' 另存为预设</button><button class="btn btn--primary">' + ic('check') + ' 应用（示意）</button></div>',
      '</div>',
      '<div class="tweak-side">',
      '<div class="diag"><div class="card__h"><div class="card__title">环境诊断 <span class="en">DIAGNOSTICS</span></div><span class="demo-tag"><i></i>DEMO</span></div>',
      '<div class="diag-row"><span>游戏检测 / Game detected</span><b class="ok">✓ InFalsus</b></div>',
      '<div class="diag-row"><span>安装目录 / Install path</span><b>D:\\Games\\InFalsus</b></div>',
      '<div class="diag-row"><span>版本 / Version</span><b>v1.0.4</b></div>',
      '<div class="diag-row"><span>配置文件 / Config</span><b class="ok">✓ 可读取</b></div>',
      '<div class="diag-row"><span>写入权限 / Writable</span><b class="ok">✓ 可写（副本）</b></div>',
      '<div class="diag-row"><span>最近备份 / Backup</span><b>2026.12.25 16:40</b></div></div>',
      '<div class="tweak-panel" style="flex:1"><div class="card__h"><div class="card__title">安全边界 <span class="en">SAFETY RULES</span></div>' + ic('shield') + '</div>',
      '<div class="algo-note" style="margin-top:0">' + ic('shield') + '<div><b>永不修改游戏本体。</b>只写入配置副本；应用前自动创建带时间戳的备份，随时可以一键回滚。</div></div>',
      '<div class="algo-note">' + ic('alert') + '<div><b>在线游戏请勿使用。</b>练习参数可能违反游戏服务条款；本功能定位为离线练习与演出调试。</div></div>',
      '<div class="algo-note">' + ic('info') + '<div><b>当前状态：仅概念展示。</b>不会实际应用任何参数；实现前会先完成兼容性与安全评审。</div></div>',
      '<div class="tweak-actions"><button class="btn btn--ghost btn--block">' + ic('folder') + ' 打开配置目录（示意）</button></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('game-tweak', 'game-tweak', '<span>TOOLS</span><b>/</b><span>游戏调校</span>', body);
  };

  /* ------------------------------------------------------------------ TERMINAL */
  F.terminal = function () {
    var lines = [
      ['17:14:02', 'info', 'session', 'InFalsus Tools <b>2.0.0</b> · local console (demo session)'],
      ['17:14:02', 'ok', 'profile', 'loaded profile <b>AsindE</b> · region local'],
      ['17:14:02', 'info', 'archive', 'cache ready: <b>1,284</b> dives / <b>318</b> tracks'],
      ['17:14:03', '', '', ''],
      ['17:14:03', 'ok', '›', '<b>tools list</b>'],
      ['17:14:03', 'info', 'modules', 'potential · history · poster · ranking · insights · input · tweak'],
      ['17:14:03', 'info', 'modules', 'status: <u>live</u> potential, history, poster, ranking · <em>planned</em> insights, input, tweak'],
      ['17:14:05', '', '', ''],
      ['17:14:05', 'ok', '›', '<b>potential image --user AsindE --scale 2</b>'],
      ['17:14:05', 'info', 'render', 'collecting B30 + R10 samples … 40 / 40'],
      ['17:14:06', 'info', 'render', 'layout <u>archive-card</u> 3:4 · canvas <b>2160 × 2880</b>'],
      ['17:14:07', 'ok', 'export', 'saved <b>potential_AsindE_2x.png</b> <span style="color:#3DDC97">(1.8 MB · 1.4s)</span>'],
      ['17:14:08', '', '', ''],
      ['17:14:08', 'ok', '›', '<b>history sync</b>'],
      ['17:14:08', 'warn', 'history', 'cache older than 7 days · reading snapshot <b>local-demo</b>'],
      ['17:14:09', 'ok', 'history', 'synced <b>12</b> new dives · potential <b>14.27</b> <span style="color:#3DDC97">(+0.0800)</span>'],
      ['17:14:09', 'info', 'hint', 'type <b>help</b> for commands · ↑ history · Tab complete']
    ];
    var body = [
      '<div class="page-head"><div><div class="kicker">CONSOLE <span>/ 终端</span></div><h1>终端 <small>TERMINAL</small></h1><div class="sub">直接运行 InFalsus Tools 命令，适合脚本化与批量操作。常用命令就在右侧，不必记住参数。</div></div><div class="page-actions"><span class="demo-tag"><i></i>DEMO SESSION · 不执行真实命令</span></div></div>',
      '<div class="term-grid">',
      '<div class="term-main"><div class="term-bar"><span class="dots"><i></i><i></i><i></i></span><span class="t">INFALSUS-TOOLS — POWERSHELL</span><span class="grow"></span><span class="tb is-on">' + ic('terminal') + ' LOCAL</span><span class="tb">' + ic('copy') + ' COPY</span><span class="tb">CLEAR</span></div>',
      '<div class="term-body">' + lines.map(function (l) {
        if (!l[1]) return '<div class="tline gap"><span class="tm">' + l[0] + '</span></div>';
        return '<div class="tline"><span class="tm">' + l[0] + '</span><span class="lv ' + l[1] + '">' + l[1].toUpperCase() + '</span><span class="mod">' + l[2] + '</span><span class="msg">' + l[3] + '</span></div>';
      }).join('') + '</div>',
      '<div class="term-prompt"><span class="ps"><b>PS</b> D:\\InFalsusTools&gt;</span><span class="cmd">potential image --user AsindE --scale 2</span><span class="caret"></span><span class="hint">ENTER RUN · TAB COMPLETE · ↑ HISTORY</span></div></div>',
      '<div class="term-side">',
      '<div class="cmd-panel"><div class="ch"><h3>常用命令</h3><span class="demo-tag"><i></i>COMMANDS</span></div>',
      '<div class="cmd-item"><code>tools list</code><span>列出全部工具模块与当前可用状态</span></div>',
      '<div class="cmd-item"><code>history sync</code><span>同步本地游玩记录并刷新潜力</span></div>',
      '<div class="cmd-item"><code>potential image --scale 2</code><span>生成潜力图到文件（默认 2×）</span></div>',
      '<div class="cmd-item"><code>achievements image --min 13 --max 15</code><span>按定数区间生成 3×4 成就图</span></div>',
      '<div class="cmd-item"><code>rank upload --user &lt;name&gt;</code><span>上传当前成绩到社区排行榜</span></div>',
      '<div class="cmd-item"><code>config get game.path</code><span>查看当前游戏目录配置</span></div>',
      '<div class="cmd-item"><code>cache clear --older 30d</code><span>清理 30 天前的缓存文件</span></div>',
      '<div class="cmd-item"><code>help</code><span>查看全部命令与参数说明</span></div>',
      '</div>',
      '<div class="term-note"><b>' + ic('alert') + '命令为概念示意</b>实际命令名与参数以项目实现为准。本设计稿不会执行任何真实命令，也不会读写你的游戏数据。</div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('terminal', 'terminal', '<span>TOOLS</span><b>/</b><span>终端</span>', body);
  };

  /* ------------------------------------------------------------------ SETTINGS */
  F.settings = function () {
    var body = [
      '<div class="page-head"><div><div class="kicker">SYSTEM <span>/ 设置</span></div><h1>设置 <small>SETTINGS</small></h1><div class="sub">管理游戏路径、数据来源、更新与外观。所有改动本地生效，并提供一键恢复默认。</div></div><div class="page-actions"><span class="demo-tag"><i></i>LOCAL CONFIG · DEMO</span></div></div>',
      '<div class="settings-grid">',
      '<div class="set-nav"><div class="lbl">SECTIONS</div>',
      '<a class="is-on">' + ic('monitor') + ' 通用与外观</a><a>' + ic('gamepad') + ' 游戏与路径</a><a>' + ic('database') + ' 数据与算法</a><a>' + ic('refresh') + ' 更新</a><a>' + ic('shield') + ' 备份与恢复</a><a>' + ic('terminal') + ' 终端</a>',
      '<div class="set-foot"><b>CONFIG FILE</b><br>local.json<br>last saved 17:12<br><br><b>WORKSPACE</b><br>D:\\InFalsusTools</div></div>',
      '<div class="set-content">',
      '<div class="set-cols">',
      '<div class="set-card"><div class="card__h"><div class="card__title">游戏与路径 <span class="en">GAME &amp; PATHS</span></div>' + ic('folder') + '</div>',
      '<div class="field"><label>游戏安装目录 <span>GAME DIRECTORY</span></label><div class="path-field"><div class="input">D:\\Games\\InFalsus</div><button class="btn btn--sm">' + ic('folder') + ' 浏览</button></div></div>',
      '<div class="field"><label>数据缓存目录 <span>CACHE DIRECTORY</span></label><div class="path-field"><div class="input">%APPDATA%\\InFalsusTools\\cache</div><button class="btn btn--sm">' + ic('folder') + ' 浏览</button></div></div>',
      '<div class="algo-note">' + ic('shield') + '<div><b>只读原则：</b>工具不会修改游戏本体，只读取曲绘、谱面元数据与本地成绩缓存。</div></div></div>',
      '<div class="set-card"><div class="card__h"><div class="card__title">外观 <span class="en">APPEARANCE</span></div>' + ic('monitor') + '</div>',
      '<div class="field"><label>界面主题 <span>THEME</span></label><div class="select"><span class="val"><span class="theme-only-dark">Ink &amp; Signal（深色 · 默认）</span><span class="theme-only-light">Daylight Proof（浅色）</span></span>' + ic('chevronDown') + '</div></div>',
      '<div class="field"><label>界面语言 <span>LANGUAGE</span></label><div class="select"><span class="val">简体中文 / 跟随系统</span>' + ic('chevronDown') + '</div></div>',
      '<div class="switch-row" style="padding:10px 0 8px"><div><div class="t">减少动效</div><div class="d">关闭背景网格呼吸与数字滚动</div></div><div class="switch"><i></i></div></div>',
      '<div class="update-box">' + ic('check') + '<div><b>已是最新版本 v2.0.0</b><span>2026.12.20 检查 · 更新通道 stable</span></div><button class="btn btn--sm">' + ic('refresh') + ' 检查更新</button></div></div>',
      '</div>',
      '<div class="set-cols">',
      '<div class="set-card"><div class="card__h"><div class="card__title">数据与算法 <span class="en">DATA &amp; ALGORITHM</span></div>' + ic('cpu') + '</div>',
      '<div class="field"><label>潜力算法 <span>POTENTIAL ALGORITHM</span></label><div class="select"><span class="val">In Falsus Tools（默认）</span>' + ic('chevronDown') + '</div><div class="hint">与项目当前算法一致；切换前会先预览历史记录的重算差异</div></div>',
      '<div class="field"><label>成绩样本 <span>SAMPLE WINDOW</span></label><div class="select"><span class="val">B30 + 最近 10 次（R10）</span>' + ic('chevronDown') + '</div></div>',
      '<div class="switch-row" style="padding:10px 0 0"><div><div class="t">自动同步本地记录</div><div class="d">每次启动时读取新增的游玩记录</div></div><div class="switch is-on"><i></i></div></div></div>',
      '<div class="set-card"><div class="card__h"><div class="card__title">备份与恢复 <span class="en">BACKUP</span></div>' + ic('database') + '</div>',
      '<div class="field"><label>自动备份 <span>AUTO BACKUP</span></label><div class="select"><span class="val">每次启动 + 应用改动前</span>' + ic('chevronDown') + '</div></div>',
      '<div class="field"><label>备份目录 <span>BACKUP FOLDER</span></label><div class="path-field"><div class="input">D:\\InFalsusTools\\backups</div><button class="btn btn--sm">' + ic('folder') + ' 浏览</button></div></div>',
      '<div class="update-box">' + ic('check') + '<div><b>最近备份 2026.12.25 16:40</b><span>3 个文件 · 12.4 MB · 保留最近 10 份</span></div><button class="btn btn--sm">' + ic('rotate') + ' 恢复…</button></div></div>',
      '</div>',
      '<div class="settings-bottom"><div class="s"><i></i>所有更改保存在本机 <b>· 自动保存已开启</b></div><div class="actions"><button class="btn btn--ghost btn--sm">' + ic('rotate') + ' 恢复默认</button><button class="btn btn--primary btn--sm">' + ic('check') + ' 保存设置</button></div></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('settings', 'settings', '<span>SYSTEM</span><b>/</b><span>设置</span>', body);
  };

  /* ---------------------------------------------------------------------- MORE */
  F.more = function () {
    var links = [
      ['github', 'GitHub 仓库', '源代码、发布记录与贡献指南', 'github.com/InFalsusTools'],
      ['alert', '问题反馈', '报告 Bug、提交功能建议', 'issues · feature requests'],
      ['file', '开源许可', 'MIT License · 第三方许可清单', 'licenses · third-party notices'],
      ['sparkles', '设计系统', 'TRACE UI 2.0 · 颜色、字体与组件规范', 'design tokens · guidelines'],
      ['terminal', '开发者文档', 'API、CLI 参数与本地数据格式', 'docs · api reference'],
      ['heart', '致谢名单', '贡献者、曲绘作者与社区测试玩家', 'contributors · special thanks']
    ];
    var body = [
      '<div class="page-head"><div><div class="kicker">ABOUT <span>/ 更多</span></div><h1>更多 <small>MORE &amp; ABOUT</small></h1><div class="sub">关于 InFalsus Tools、开源许可与社区入口。工具不是官方产品，也不隶属于游戏发行方。</div></div><div class="page-actions"><span class="chip chip--mint"><i></i>OPEN SOURCE</span><span class="demo-tag"><i></i>DESIGN CONCEPT 2.0</span></div></div>',
      '<div class="more-grid">',
      '<div class="about-hero">',
      '<div class="brandbig">' + F.logo() + '<div><div class="n">IN FALSUS <b>TOOLS</b></div><div class="s">TRACE UI / DESIGN CONCEPT 2.0</div></div></div>',
      '<div class="verline"><span class="v">Version 2.0.0</span><span class="chip chip--sm chip--red">INK &amp; SIGNAL</span><span class="chip chip--sm">LOCAL-FIRST</span></div>',
      '<div class="motto">让每一次 Dive，<br>都有<em>迹</em>可循。</div>',
      '<div class="desc">In Falsus Tools 是面向 In Falsus 玩家的本地工具集：潜力计算、成绩归档、海报生成与社区定数，都在一个安静、迅速、可掌控的桌面界面里完成。</div>',
      '<div class="tagline"><span class="chip chip--sm">本地优先</span><span class="chip chip--sm">开源透明</span><span class="chip chip--sm">非官方工具</span><span class="chip chip--sm">不修改游戏本体</span></div>',
      '<div class="about-foot"><div class="cp">© 2026 INFALSUS TOOLS CONTRIBUTORS<br>NOT AFFILIATED WITH THE GAME PUBLISHER</div><button class="btn btn--sm">' + ic('github') + ' 查看源代码 ' + ic('arrowUpRight') + '</button></div>',
      '</div>',
      '<div class="more-side">',
      '<div class="link-panel" style="flex:1"><div class="card__h"><div class="card__title">链接与许可 <span class="en">LINKS &amp; LICENSES</span></div><span class="demo-tag"><i></i>DEMO LINKS</span></div>',
      links.map(function (l) {
        return '<div class="more-link"><div class="ico">' + ic(l[0]) + '</div><div class="txt"><b>' + l[1] + '</b><span>' + l[2] + ' · ' + l[3] + '</span></div><span class="arr">' + ic('arrowUpRight') + '</span></div>';
      }).join(''),
      '</div>',
      '<div class="privacy-card"><div class="t">' + ic('shield') + '你的数据，留在你的电脑里</div><p>游玩记录、曲绘与生成的图片默认只保存在本机；只有在你主动点击“上传”时，成绩才会离开设备。没有遥测，没有后台账户，也没有隐藏的网络请求。</p></div>',
      '</div></div>'
    ].join('\n');
    return F.appShell('more', 'more', '<span>SYSTEM</span><b>/</b><span>更多 / 关于</span>', body);
  };

  /* ----------------------------------------------------------------- ONBOARDING */
  F.onboarding = function () {
    return [
      '<div class="app-screen onboarding" data-screen="onboarding">',
      '<div class="onboard">',
      '<div class="ob-top"><div class="ob-brand">' + F.logo() + '<div><div class="n">IN FALSUS <b>TOOLS</b></div><div class="s">TRACE UI / FIRST RUN</div></div></div><div class="r">FIRST RUN SETUP · STEP 02 OF 03</div></div>',
      '<div class="ob-body">',
      '<div class="ob-steps"><div class="k">QUICK START / 快速开始</div><h1>先认识一下，<br><em>Diver。</em></h1><div class="lead">三步完成初始化。我们只读取需要的信息：不登录、不上传、不改动游戏本体。</div>',
      '<div class="step-list">',
      '<div class="step-item done"><span class="no">' + ic('check') + '</span><div><b>选择游戏目录</b><span>D:\\Games\\InFalsus · 已验证</span></div></div>',
      '<div class="step-item on"><span class="no">02</span><div><b>设置玩家名</b><span>用于海报与排行榜展示 · 可随时修改</span></div></div>',
      '<div class="step-item"><span class="no">03</span><div><b>同步游玩记录</b><span>读取本地缓存，生成第一份潜力报告</span></div></div>',
      '</div></div>',
      '<div class="ob-card"><div class="ch"><span class="t">PROFILE SETUP / 玩家档案</span><span class="n">02 / 03</span></div><h2>给自己一个名字</h2><div class="sub">它会出现在生成的潜力图、成就图以及排行榜上。你随时可以在设置里修改。</div>',
      '<div class="field"><label>玩家名 <span>PLAYER NAME</span></label><div class="input"><span class="prefix">@</span><input type="text" value="AsindE" aria-label="玩家名" readonly></div><div class="hint-row"><span>3–16 个字符 · 支持字母、数字、下划线与中文</span><b>✓ 可用</b></div></div>',
      '<div class="ob-preview"><div class="av">A</div><div class="txt"><b>AsindE</b><span>LOCAL PROFILE · NOT UPLOADED</span></div><span class="tag">PREVIEW</span></div>',
      '<div class="ob-actions"><a class="skip">稍后再说 →</a><div class="row gap8"><button class="btn btn--ghost btn--sm">' + ic('arrowLeft') + ' 返回</button><button class="btn btn--primary btn--sm">继续 · 同步记录 ' + ic('arrowRight') + '</button></div></div>',
      '</div></div>',
      '<div class="ob-foot"><span>TRACE UI 2.0 / ONBOARDING</span><span>ESC 退出 · ENTER 下一步</span></div>',
      '</div></div>'
    ].join('\n');
  };

  /* ------------------------------------------------------------- STATES BOARD */
  F.statesBoard = function () {
    return [
      '<section class="g-section" id="states">',
      F.secHead('04', 'STATES & FEEDBACK', '状态与反馈', '界面不只存在于顺利的时刻。危险操作必须先确认，进度必须被看见，错误必须说清楚“发生了什么、可以怎么做”。'),
      '<div class="state-board">',
      '<div class="state-panel"><div class="ph"><span class="t">DANGER / 破坏性操作</span><span class="tag">CONFIRM FIRST</span></div>',
      '<div class="dialog-demo"><div class="dh"><div class="ico">' + ic('trash') + '</div><div><h4>清空本地游玩记录？</h4><span class="en">DESTRUCTIVE ACTION · CANNOT BE UNDONE</span></div></div>',
      '<p>将删除本机缓存的 <b>1,284 条游玩记录</b> 与已生成的海报索引。此操作不可撤销，但不会影响游戏本体与云端已上传的成绩。</p>',
      '<div class="impact">WILL REMOVE<br>· history.cache · 1,284 dives<br>· poster-index.json · 12 posters<br><span>KEEP / 游戏本体、设置、已上传成绩</span></div>',
      '<div class="da"><button class="btn btn--ghost btn--sm cancel-focus">取消（默认焦点）</button><button class="btn btn--danger btn--sm">' + ic('trash') + ' 确认清空</button></div></div>',
      '<div class="sec-notes" style="grid-template-columns:1fr;margin-top:12px"><div class="note-card"><div class="k">SAFE DEFAULT</div><div class="v">取消是默认焦点，确认按钮使用危险色且与取消保持间距；影响范围在按钮上方逐条列出。</div></div></div></div>',
      '<div class="state-panel"><div class="ph"><span class="t">SYSTEM / 状态反馈</span><span class="tag">LIVE REGION</span></div><div class="state-stack">',
      '<div class="toast-demo">' + ic('check') + '<div><b>潜力图已生成到文件</b><span>potential_AsindE_2x.png · 2160 × 2880 · 1.8s</span></div></div>',
      '<div class="toast-demo warn">' + ic('alert') + '<div><b>社区数据为演示样本</b><span>当前显示 1,284 条模拟记录，不代表真实榜单。</span></div></div>',
      '<div class="toast-demo err">' + ic('alert') + '<div><b>无法读取游戏缓存目录</b><span>请检查路径，或在设置中手动选择目录后重试。</span></div></div>',
      '<div class="toast-demo info">' + ic('refresh') + '<div><b>本地记录已同步</b><span>新增 12 条记录 · 刚刚</span></div></div>',
      '<div class="mini-ui"><div class="lbl">SKELETON / 加载骨架</div><div class="skeleton w2"></div><div class="skeleton w4"></div><div class="skeleton w1"></div><div class="skeleton w3"></div></div>',
      '</div></div>',
      '<div class="state-panel"><div class="ph"><span class="t">RESILIENCE / 加载 · 空 · 错误</span><span class="tag">EVERY STATE</span></div><div class="state-stack">',
      '<div class="error-banner">' + ic('alert') + '<div><b>无法连接到社区服务</b><span>排行榜与社区定数暂时不可用，已切换为离线缓存。</span></div><button class="btn btn--sm">重试</button></div>',
      '<div class="mini-ui"><div class="lbl">EMPTY / 空状态</div><div style="display:flex;align-items:center;gap:10px"><div style="width:32px;height:32px;border:1px solid var(--line-2);display:flex;align-items:center;justify-content:center;color:var(--text-4)">' + ic('history') + '</div><div><b style="display:block;font-size:11.5px;font-weight:400;color:var(--text-2)">还没有游玩记录</b><span style="display:block;font-size:10px;color:var(--text-4);margin-top:2px">完成一次 Dive 后会自动出现在这里。</span></div></div></div>',
      '<div class="inline-field-demo"><label style="font-size:10px;color:var(--text-3)">玩家名 <span style="font-family:var(--font-mono);font-size:7px;color:var(--text-4);letter-spacing:.1em">PLAYER NAME</span></label><div class="input" style="border-color:var(--red-line)"><input type="text" value="A!" aria-label="错误示例" readonly></div><span class="err">✕ 至少 3 个字符，且不能包含特殊符号</span></div>',
      '<div class="tooltip-demo"><span class="target">' + ic('help') + '</span><span class="bubble">定数由社区样本校准，不代表官方数值</span></div>',
      '<div class="state-legend"><span class="chip chip--sm">默认</span><span class="chip chip--sm">悬停</span><span class="chip chip--sm">聚焦</span><span class="chip chip--sm">按下</span><span class="chip chip--sm">禁用</span><span class="chip chip--sm chip--mint">成功</span><span class="chip chip--sm chip--amber">警告</span><span class="chip chip--sm chip--red">错误</span></div>',
      '</div></div>',
      '</div>',
      '</section>'
    ].join('\n');
  };
})();
