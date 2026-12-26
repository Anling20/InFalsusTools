/* TRACE UI 2.0 — Responsive Lab behaviour (design draft only) */
(function () {
  'use strict';

  var F = window.Falsus || {};
  var ic = F.icon || function () { return ''; };
  var logo = F.logo || function () { return ''; };
  var $ = function (id) { return document.getElementById(id); };

  var SCREENS = [
    { id: 'home', fn: 'home', cn: '总览', en: 'HOME', title: '总览 Dashboard' },
    { id: 'modules', fn: 'modules', cn: '工作台', en: 'MODULES', title: '工作台 Modules' },
    { id: 'potential-window', fn: 'potentialWindow', cn: '潜力悬浮窗', en: 'OVERLAY', title: '潜力悬浮窗 Potential Window' },
    { id: 'history', fn: 'history', cn: '游玩记录', en: 'HISTORY', title: '游玩记录 Play Histories' },
    { id: 'potential-image', fn: 'potentialImage', cn: '潜力图', en: 'POSTER', title: '潜力图生成 Potential Image' },
    { id: 'achievements-image', fn: 'achievementsImage', cn: '成就图', en: 'GALLERY', title: '成就图生成 Achievements Image' },
    { id: 'ranking', fn: 'ranking', cn: '排行榜', en: 'RANKING', title: '排行榜 Ranking' },
    { id: 'data-summary', fn: 'dataSummary', cn: '数据总览', en: 'INSIGHTS', title: '数据总览 Data Summary' },
    { id: 'input-display', fn: 'inputDisplay', cn: '按键显示', en: 'INPUT', title: '按键显示 Input Display' },
    { id: 'game-tweak', fn: 'gameTweak', cn: '游戏调校', en: 'TWEAK', title: '游戏调校 Game Tweak' },
    { id: 'terminal', fn: 'terminal', cn: '终端', en: 'CONSOLE', title: '终端 Terminal' },
    { id: 'settings', fn: 'settings', cn: '设置', en: 'SETTINGS', title: '设置 Settings' },
    { id: 'more', fn: 'more', cn: '更多 / 关于', en: 'ABOUT', title: '更多 / 关于 More & About' },
    { id: 'onboarding', fn: 'onboarding', cn: '首次启动', en: 'ONBOARDING', title: '首次启动 Onboarding' }
  ];
  SCREENS.forEach(function (s, i) { s.no = ('0' + (i + 1)).slice(-2); });
  var SCREEN_BY_ID = {};
  SCREENS.forEach(function (s) { SCREEN_BY_ID[s.id] = s; });

  var DEVICES = [
    { id: '1440', w: 1440, h: 900, name: 'WIDE', cn: '宽屏', note: '完整侧栏 236px · 三栏看板' },
    { id: '1280', w: 1280, h: 800, name: 'COMPACT', cn: '紧凑桌面', note: '侧栏 208px · 边距降一级' },
    { id: '1024', w: 1024, h: 768, name: 'TABLET', cn: '平板横屏', note: '76px 图标轨道 · 主区单列' },
    { id: '768', w: 768, h: 1024, name: 'TABLET', cn: '平板竖屏', note: '76px 图标轨道 · 主区单列' },
    { id: '390', w: 390, h: 844, name: 'MOBILE', cn: '手机', note: '底部 4 Tab + 更多抽屉' }
  ];
  var DEVICE_BY_ID = {};
  DEVICES.forEach(function (d) { DEVICE_BY_ID[d.id] = d; });

  var GALLERY_SIZES = [
    { id: '390', w: 390, h: 844, cn: '手机' },
    { id: '768', w: 768, h: 1024, cn: '平板竖屏' },
    { id: '1024', w: 1024, h: 768, cn: '平板横屏' }
  ];
  var GALLERY_BY_ID = {};
  GALLERY_SIZES.forEach(function (d) { GALLERY_BY_ID[d.id] = d; });

  var stageScroll = $('rvStageScroll');
  var scaler = $('rvScaler');
  var device = $('rvDevice');
  var screenSelect = $('rvScreenSelect');
  var deviceTabs = $('rvDeviceTabs');
  var galleryDevices = $('rvGalleryDevices');
  var galleryNote = $('rvGalleryNote');
  var thumbGrid = $('rvThumbGrid');
  var workbench = $('rvWorkbench');
  var metaBp = $('rvMetaBreakpoint');
  var metaDims = $('rvMetaDims');
  var metaScale = $('rvMetaScale');
  var metaNote = $('rvMetaNote');
  var zoomLabel = $('rvZoomLabel');
  var fitBtn = $('rvFit');
  var fullBtn = $('rvFull');

  if (!stageScroll || !scaler || !device || !F.appShell) return;

  var query = new URLSearchParams(location.search);
  var currentScreen = SCREEN_BY_ID[query.get('screen')] ? query.get('screen') : 'home';
  var currentDeviceId = DEVICE_BY_ID[query.get('size')] ? query.get('size') : '1280';
  var currentGallerySize = GALLERY_BY_ID[query.get('grid')] ? query.get('grid') : '390';
  var fitMode = true;
  var manualScale = 1;
  var lastScale = 1;
  var zoomMin = 0.25;
  var zoomMax = 1.5;

  function prefersReducedMotion() {
    try { return window.matchMedia('(prefers-reduced-motion: reduce)').matches; } catch (e) { return false; }
  }

  function screenHTML(meta) {
    var fn = F[meta.fn];
    if (typeof fn !== 'function') {
      return '<div style="display:grid;place-items:center;width:100%;height:100%;font-family:monospace;color:#8b95a5">PREVIEW UNAVAILABLE / ' + meta.id + '</div>';
    }
    try { return fn(); } catch (e) {
      if (window.console) console.error('[Responsive Lab] screen render failed: ' + meta.id, e);
      return '<div style="display:grid;place-items:center;width:100%;height:100%;font-family:monospace;color:#8b95a5">PREVIEW ERROR / ' + meta.id + '</div>';
    }
  }

  /* ------------------------------------------------------------------ theme */
  function syncThemeButtons() {
    var theme = document.documentElement.getAttribute('data-theme') === 'light' ? 'light' : 'dark';
    Array.prototype.forEach.call(document.querySelectorAll('[data-rv-theme]'), function (b) {
      b.setAttribute('aria-pressed', b.getAttribute('data-rv-theme') === theme ? 'true' : 'false');
    });
    if (device) {
      Array.prototype.forEach.call(device.querySelectorAll('[data-theme-set]'), function (b) {
        b.setAttribute('aria-pressed', b.getAttribute('data-theme-set') === theme ? 'true' : 'false');
      });
    }
  }

  function applyTheme(theme, clearParam) {
    theme = theme === 'light' ? 'light' : 'dark';
    document.documentElement.setAttribute('data-theme', theme);
    var lightLink = $('lightLink');
    if (lightLink) lightLink.disabled = theme !== 'light';
    var meta = document.querySelector('meta[name="theme-color"]');
    if (meta) meta.setAttribute('content', theme === 'light' ? '#EEF0F3' : '#06080B');
    syncThemeButtons();
    if (clearParam) clearThemeParam();
  }

  function clearThemeParam() {
    try {
      var url = new URL(location.href);
      if (url.searchParams.has('theme')) {
        url.searchParams.delete('theme');
        history.replaceState(null, '', url.href);
      }
    } catch (e) {}
  }

  /* --------------------------------------------------------------- URL sync */
  function syncURL() {
    try {
      var url = new URL(location.href);
      if (currentScreen === 'home') url.searchParams.delete('screen'); else url.searchParams.set('screen', currentScreen);
      if (currentDeviceId === '1280') url.searchParams.delete('size'); else url.searchParams.set('size', currentDeviceId);
      if (currentGallerySize === '390') url.searchParams.delete('grid'); else url.searchParams.set('grid', currentGallerySize);
      if (url.href !== location.href) history.replaceState(null, '', url.href);
    } catch (e) {}
  }

  /* ------------------------------------------------------------------ scale */
  function computeFitScale(dev) {
    var cs = window.getComputedStyle(stageScroll);
    var padX = (parseFloat(cs.paddingLeft) || 0) + (parseFloat(cs.paddingRight) || 0);
    var padY = (parseFloat(cs.paddingTop) || 0) + (parseFloat(cs.paddingBottom) || 0);
    var availW = Math.max(120, stageScroll.clientWidth - padX - 2);
    var availH = Math.max(120, stageScroll.clientHeight - padY - 2);
    return Math.max(0.2, Math.min(1, availW / dev.w, availH / dev.h));
  }

  function applyScale() {
    var dev = DEVICE_BY_ID[currentDeviceId];
    var scale;
    if (fitMode) {
      scale = computeFitScale(dev);
      lastScale = scale;
    } else {
      scale = manualScale;
      lastScale = scale;
    }
    scaler.style.setProperty('--rv-scale', scale.toFixed(4));
    var pct = Math.round(scale * 100) + '%';
    if (zoomLabel) zoomLabel.textContent = pct;
    if (metaScale) metaScale.textContent = pct;
    if (fitBtn) {
      fitBtn.classList.toggle('is-on', fitMode);
      fitBtn.setAttribute('aria-pressed', fitMode ? 'true' : 'false');
    }
  }

  function layoutLater() {
    if (layoutLater._raf) cancelAnimationFrame(layoutLater._raf);
    layoutLater._raf = requestAnimationFrame(function () {
      layoutLater._raf = 0;
      if (fitMode) applyScale();
      layoutThumbs();
    });
  }

  function zoomBy(delta) {
    var base = fitMode ? lastScale : manualScale;
    fitMode = false;
    manualScale = Math.max(zoomMin, Math.min(zoomMax, Math.round((base + delta) * 100) / 100));
    applyScale();
  }

  /* --------------------------------------------------------------- meta data */
  function updateMeta() {
    var dev = DEVICE_BY_ID[currentDeviceId];
    var bp = dev.w >= 1440 ? 'WIDE' : dev.w >= 1101 ? 'COMPACT' : dev.w >= 761 ? 'TABLET' : 'MOBILE';
    if (metaBp) metaBp.textContent = bp;
    if (metaDims) metaDims.textContent = dev.w + ' × ' + dev.h;
    if (metaNote) metaNote.textContent = dev.note;
    if (device) device.setAttribute('aria-label', SCREEN_BY_ID[currentScreen].cn + ' · ' + dev.w + ' × ' + dev.h);
  }

  /* ------------------------------------------------------------------ sheet */
  function enhanceSheet() {
    var panel = device.querySelector('.ar-mobile-sheet__panel');
    var arTheme = device.querySelector('.ar-foot .ar-theme');
    if (!panel || !arTheme || panel.querySelector('.ar-mobile-sheet__theme')) return;
    var wrap = document.createElement('div');
    wrap.className = 'ar-mobile-sheet__theme';
    wrap.innerHTML = '<div class="ar-mobile-label">APPEARANCE / ' + (document.documentElement.getAttribute('data-lang') === 'en' ? 'THEME' : '界面配色') + '</div>' + arTheme.outerHTML;
    panel.appendChild(wrap);
  }

  function closeSheet(silent) {
    var open = device.querySelector('.ar-mobile-sheet:not([hidden])');
    if (!open) return;
    open.hidden = true;
    var more = device.querySelector('[data-more-open]');
    if (more) more.setAttribute('aria-expanded', 'false');
    document.body.classList.remove('rv-sheet-open');
    if (!silent) {
      var trigger = device.querySelector('[data-more-open]');
      if (trigger) trigger.focus();
    }
  }

  function openSheet(trigger) {
    var sheet = device.querySelector('[data-mobile-sheet]');
    if (!sheet) return;
    sheet.hidden = false;
    if (trigger) trigger.setAttribute('aria-expanded', 'true');
    document.body.classList.add('rv-sheet-open');
    var close = sheet.querySelector('[data-more-close]');
    if (close) close.focus();
  }

  /* --------------------------------------------------------------- rendering */
  function syncThumbSelection() {
    Array.prototype.forEach.call(document.querySelectorAll('.rv-thumb'), function (card) {
      card.classList.toggle('is-current', card.getAttribute('data-thumb-screen') === currentScreen);
    });
  }

  function renderCurrentScreenIntoDevice() {
    var meta = SCREEN_BY_ID[currentScreen];
    closeSheet(true);
    device.innerHTML = screenHTML(meta);
    device.setAttribute('data-screen-id', currentScreen);
    enhanceSheet();
    syncThemeButtons();
    updateMeta();
  }

  function selectScreen(id, opts) {
    opts = opts || {};
    if (!SCREEN_BY_ID[id]) id = 'home';
    currentScreen = id;
    if (screenSelect) screenSelect.value = id;
    renderCurrentScreenIntoDevice();
    syncThumbSelection();
    if (opts.scroll) {
      workbench.scrollIntoView({ behavior: prefersReducedMotion() ? 'auto' : 'smooth', block: 'start' });
    }
    if (!opts.noURL) syncURL();
  }

  function renderDeviceTabs() {
    if (!deviceTabs) return;
    deviceTabs.innerHTML = DEVICES.map(function (d) {
      return '<button type="button" data-device="' + d.id + '" title="' + d.w + ' × ' + d.h + ' · ' + d.cn + '" aria-pressed="' + (d.id === currentDeviceId ? 'true' : 'false') + '" class="' + (d.id === currentDeviceId ? 'is-on' : '') + '">' + d.w + ' <i>' + d.name + '</i></button>';
    }).join('');
  }

  function selectDevice(id, opts) {
    opts = opts || {};
    if (!DEVICE_BY_ID[id]) id = '1280';
    currentDeviceId = id;
    var dev = DEVICE_BY_ID[id];
    scaler.style.setProperty('--rv-w', dev.w + 'px');
    scaler.style.setProperty('--rv-h', dev.h + 'px');
    Array.prototype.forEach.call(document.querySelectorAll('#rvDeviceTabs [data-device]'), function (b) {
      var on = b.getAttribute('data-device') === id;
      b.classList.toggle('is-on', on);
      b.setAttribute('aria-pressed', on ? 'true' : 'false');
    });
    renderCurrentScreenIntoDevice();
    updateMeta();
    applyScale();
    if (stageScroll) stageScroll.scrollTo(0, 0);
    if (!opts.noURL) syncURL();
  }

  function renderGallerySizeTabs() {
    if (!galleryDevices) return;
    galleryDevices.innerHTML = GALLERY_SIZES.map(function (d) {
      return '<button type="button" data-gallery-device="' + d.id + '" aria-pressed="' + (d.id === currentGallerySize ? 'true' : 'false') + '" class="' + (d.id === currentGallerySize ? 'is-on' : '') + '">' + d.w + ' <i>' + (d.id === '390' ? 'PHONE' : d.id === '768' ? 'PORTRAIT' : 'LANDSCAPE') + '</i></button>';
    }).join('');
  }

  function layoutThumbs() {
    if (!thumbGrid) return;
    var gd = GALLERY_BY_ID[currentGallerySize];
    Array.prototype.forEach.call(thumbGrid.querySelectorAll('.rv-thumb'), function (card) {
      var vp = card.querySelector('.rv-thumb__viewport');
      if (!vp) return;
      var scale = vp.clientWidth / gd.w;
      card.style.setProperty('--thumb-scale', scale.toFixed(5));
    });
  }

  function renderGallery() {
    if (!thumbGrid) return;
    var gd = GALLERY_BY_ID[currentGallerySize];
    if (galleryNote) galleryNote.textContent = gd.w + ' × ' + gd.h + ' · ' + gd.cn;
    thumbGrid.innerHTML = SCREENS.map(function (s) {
      return '<article class="rv-thumb' + (s.id === currentScreen ? ' is-current' : '') + '" role="button" tabindex="0" data-thumb-screen="' + s.id + '" aria-label="打开 ' + s.cn + ' · ' + gd.w + ' × ' + gd.h + '">' +
        '<div class="rv-thumb__viewport" style="--thumb-aspect:' + gd.w + ' / ' + gd.h + '"><div class="rv-device" inert aria-hidden="true" style="--rv-w:' + gd.w + 'px;--rv-h:' + gd.h + 'px">' + screenHTML(s) + '</div></div>' +
        '<div class="rv-thumb__meta"><span class="rv-thumb__no">' + s.no + '</span><b>' + s.cn + '</b><span class="rv-thumb__en">' + s.en + '</span><span class="rv-thumb__arrow">↗</span></div>' +
        '</article>';
    }).join('');
    layoutLater();
  }

  function loadThumb(id) {
    if (!SCREEN_BY_ID[id]) return;
    var gd = GALLERY_BY_ID[currentGallerySize];
    currentScreen = id;
    if (screenSelect) screenSelect.value = id;
    selectDevice(gd.id, { noURL: true });
    syncThumbSelection();
    syncURL();
    workbench.scrollIntoView({ behavior: prefersReducedMotion() ? 'auto' : 'smooth', block: 'start' });
  }

  /* ------------------------------------------------------------------ events */
  if (screenSelect) {
    screenSelect.innerHTML = SCREENS.map(function (s) {
      return '<option value="' + s.id + '">' + s.no + ' · ' + s.title + '</option>';
    }).join('');
    screenSelect.value = currentScreen;
    screenSelect.addEventListener('change', function () { selectScreen(screenSelect.value, { noURL: false }); });
  }

  var prevBtn = $('rvPrevScreen');
  var nextBtn = $('rvNextScreen');
  if (prevBtn) prevBtn.addEventListener('click', function () {
    var i = SCREENS.findIndex(function (s) { return s.id === currentScreen; });
    selectScreen(SCREENS[(i - 1 + SCREENS.length) % SCREENS.length].id, { noURL: false });
  });
  if (nextBtn) nextBtn.addEventListener('click', function () {
    var i = SCREENS.findIndex(function (s) { return s.id === currentScreen; });
    selectScreen(SCREENS[(i + 1) % SCREENS.length].id, { noURL: false });
  });

  if (deviceTabs) deviceTabs.addEventListener('click', function (e) {
    var b = e.target.closest('[data-device]');
    if (!b) return;
    selectDevice(b.getAttribute('data-device'), { noURL: false });
  });
  if (galleryDevices) galleryDevices.addEventListener('click', function (e) {
    var b = e.target.closest('[data-gallery-device]');
    if (!b) return;
    currentGallerySize = b.getAttribute('data-gallery-device');
    renderGallerySizeTabs();
    renderGallery();
    syncURL();
  });

  if (fitBtn) fitBtn.addEventListener('click', function () {
    fitMode = true;
    manualScale = lastScale;
    applyScale();
  });
  var zoomOut = $('rvZoomOut');
  var zoomIn = $('rvZoomIn');
  if (zoomOut) zoomOut.addEventListener('click', function () { zoomBy(-0.1); });
  if (zoomIn) zoomIn.addEventListener('click', function () { zoomBy(0.1); });
  var resetBtn = $('rvReset');
  if (resetBtn) resetBtn.addEventListener('click', function () {
    fitMode = true;
    manualScale = 1;
    closeSheet(true);
    applyScale();
    stageScroll.scrollTo(0, 0);
  });
  if (fullBtn) fullBtn.addEventListener('click', function () {
    if (document.fullscreenElement === stageScroll) {
      if (document.exitFullscreen) document.exitFullscreen();
    } else if (stageScroll.requestFullscreen) {
      stageScroll.requestFullscreen().catch(function () {});
    }
  });
  document.addEventListener('fullscreenchange', function () {
    var on = document.fullscreenElement === stageScroll;
    if (fullBtn) {
      fullBtn.classList.toggle('is-on', on);
      fullBtn.setAttribute('title', on ? '退出全屏' : '全屏预览');
    }
    layoutLater();
    setTimeout(layoutLater, 80);
  });

  Array.prototype.forEach.call(document.querySelectorAll('[data-rv-theme]'), function (b) {
    b.addEventListener('click', function () {
      applyTheme(b.getAttribute('data-rv-theme'), true);
    });
  });

  device.addEventListener('click', function (e) {
    var moreOpen = e.target.closest('[data-more-open]');
    if (moreOpen && device.contains(moreOpen)) { e.preventDefault(); openSheet(moreOpen); return; }
    var moreClose = e.target.closest('[data-more-close]');
    if (moreClose && device.contains(moreClose)) { e.preventDefault(); closeSheet(); return; }
    var themeBtn = e.target.closest('[data-theme-set]');
    if (themeBtn && device.contains(themeBtn)) {
      e.preventDefault();
      applyTheme(themeBtn.getAttribute('data-theme-set'), true);
      return;
    }
    var goto = e.target.closest('[data-goto]');
    if (goto && device.contains(goto)) {
      e.preventDefault();
      selectScreen(goto.getAttribute('data-goto'), { noURL: false });
      return;
    }
    var sheet = e.target.closest('[data-mobile-sheet]');
    if (sheet && e.target === sheet) closeSheet();
    var a = e.target.closest('a[href="#"]');
    if (a && device.contains(a)) e.preventDefault();
  });

  document.addEventListener('keydown', function (e) {
    if (e.key === 'Escape' || e.key === 'Esc') closeSheet();
  });
  window.addEventListener('resize', layoutLater);
  window.addEventListener('load', layoutLater);
  if (document.fonts && document.fonts.ready) { try { document.fonts.ready.then(layoutLater); } catch (e) {} }
  if (window.ResizeObserver) {
    try { new ResizeObserver(layoutLater).observe(thumbGrid); } catch (e) {}
  }

  if (thumbGrid) {
    thumbGrid.addEventListener('click', function (e) {
      var card = e.target.closest('.rv-thumb');
      if (!card) return;
      loadThumb(card.getAttribute('data-thumb-screen'));
    });
    thumbGrid.addEventListener('keydown', function (e) {
      if (e.key !== 'Enter' && e.key !== ' ' && e.key !== 'Spacebar') return;
      var card = e.target.closest('.rv-thumb');
      if (!card) return;
      e.preventDefault();
      loadThumb(card.getAttribute('data-thumb-screen'));
    });
  }

  /* ------------------------------------------------------------------- init */
  var logoBox = $('rvLogo');
  if (logoBox) logoBox.innerHTML = logo('');
  var topDark = document.querySelector('[data-rv-theme="dark"]');
  var topLight = document.querySelector('[data-rv-theme="light"]');
  if (topDark) topDark.innerHTML = ic('moon') + '<span>DARK</span>';
  if (topLight) topLight.innerHTML = ic('sun') + '<span>LIGHT</span>';

  renderDeviceTabs();
  renderGallerySizeTabs();
  applyTheme(document.documentElement.getAttribute('data-theme') === 'light' ? 'light' : 'dark', false);
  selectDevice(currentDeviceId, { noURL: true });
  renderGallery();
  syncThumbSelection();
  layoutLater();
})();
