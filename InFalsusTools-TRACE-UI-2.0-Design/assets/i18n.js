/* TRACE UI 2.0 — English preview layer (design draft only)
   English is a URL-only preview mode: ?lang=en. It never persists a choice. */
(function () {
  var D = window.FalsusI18nData;
  if (!D) return;
  var root = document.documentElement;
  var active = root.getAttribute('data-lang') === 'en';
  var ATTRS = ['aria-label', 'placeholder', 'title', 'alt', 'data-tooltip'];
  var SKIP = 'script,style,noscript,textarea,[data-no-i18n]';

  function skipped(el) {
    return !!(el && el.closest && el.closest(SKIP));
  }

  function translateText(node) {
    var v = node.nodeValue;
    if (!v || !/[\u3400-\u9fff]/.test(v)) return false;
    var m = v.match(/^(\s*)([\s\S]*?)(\s*)$/);
    var key = m[2];
    var next = D.map[key];
    if (!next || next === key) return false;
    var out = m[1] + next + m[3];
    if (out === v) return false;
    node.nodeValue = out;
    return true;
  }

  function translateAttrs(el) {
    if (!el || el.nodeType !== 1 || skipped(el)) return false;
    var changed = false;
    ATTRS.forEach(function (name) {
      if (!el.hasAttribute(name)) return;
      var v = el.getAttribute(name);
      if (!v) return;
      var key = v.trim();
      var next = D.map[key];
      if (next && next !== key) {
        el.setAttribute(name, next);
        changed = true;
      }
    });
    return changed;
  }

  function translateTree(node) {
    if (!node) return false;
    if (node.nodeType === 3) return translateText(node);
    if (node.nodeType !== 1 && node.nodeType !== 9 && node.nodeType !== 11) return false;
    var changed = false;
    if (node.nodeType === 1) {
      if (node.matches && node.matches(SKIP)) return false;
      changed = translateAttrs(node) || changed;
      if (node.tagName === 'INPUT' && /^(button|submit|reset)$/i.test(node.type || '')) {
        var val = node.value;
        if (val && D.map[val.trim()]) { node.value = D.map[val.trim()]; changed = true; }
      }
    }
    var kids = node.childNodes;
    for (var i = 0; i < kids.length; i++) changed = translateTree(kids[i]) || changed;
    return changed;
  }

  function updateLangUI() {
    var current = active ? 'en' : 'zh';
    Array.prototype.forEach.call(document.querySelectorAll('[data-lang-set]'), function (b) {
      b.setAttribute('aria-pressed', b.getAttribute('data-lang-set') === current ? 'true' : 'false');
    });
    var fab = document.querySelector('[data-lang-toggle]');
    if (fab) {
      fab.textContent = active ? '中文' : 'EN';
      fab.setAttribute('aria-label', active ? 'Switch to Chinese' : 'Switch to English');
    }
  }

  function setLang(lang) {
    try {
      var url = new URL(location.href);
      if (lang === 'en') url.searchParams.set('lang', 'en');
      else url.searchParams.delete('lang');
      if (root.getAttribute('data-theme') === 'light') url.searchParams.set('theme', 'light');
      else url.searchParams.delete('theme');
      location.href = url.href;
    } catch (e) {
      location.search = lang === 'en' ? '?lang=en' : '';
    }
  }

  document.addEventListener('click', function (e) {
    var btn = e.target.closest && e.target.closest('[data-lang-set]');
    if (btn) {
      e.preventDefault();
      setLang(btn.getAttribute('data-lang-set'));
      return;
    }
    var fab = e.target.closest && e.target.closest('[data-lang-toggle]');
    if (fab) {
      e.preventDefault();
      setLang(active ? 'zh' : 'en');
    }
  });

  function init() {
    updateLangUI();
    if (!active) return;
    root.lang = 'en';
    document.title = D.title;
    var meta = document.querySelector('meta[name="description"]');
    if (meta) meta.setAttribute('content', D.description);
    translateTree(document.body);

    var busy = false;
    var mo = new MutationObserver(function (mutations) {
      if (busy) return;
      busy = true;
      mutations.forEach(function (m) {
        if (m.type === 'childList') {
          Array.prototype.forEach.call(m.addedNodes, function (n) { translateTree(n); });
        } else if (m.type === 'characterData') {
          translateText(m.target);
        } else if (m.type === 'attributes') {
          translateAttrs(m.target);
        }
      });
      busy = false;
      mo.takeRecords();
    });
    mo.observe(document.body, {
      childList: true, subtree: true, characterData: true,
      attributes: true, attributeFilter: ATTRS
    });
  }

  if (document.readyState === 'loading') document.addEventListener('DOMContentLoaded', init);
  else init();
})();
