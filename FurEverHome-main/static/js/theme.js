/* FurEver Home: light / dark theme.
   Loaded in <head> (not deferred) so the saved theme is set before the page paints, which avoids a flash of the wrong theme.
   Only the harmless preference "light" or "dark" is stored in localStorage. */
(function () {
  "use strict";
  var KEY = "furever-theme";
  var root = document.documentElement;

  function stored() {
    try {
      var v = window.localStorage.getItem(KEY);
      return v === "dark" || v === "light" ? v : null;
    } catch (e) { return null; }
  }
  function save(t) {
    try { window.localStorage.setItem(KEY, t); } catch (e) { /* storage blocked: theme just won't persist */ }
  }
  function system() {
    try {
      return window.matchMedia && window.matchMedia("(prefers-color-scheme: dark)").matches ? "dark" : "light";
    } catch (e) { return "light"; }
  }
  function apply(t) {
    root.setAttribute("data-theme", t);
    root.classList.add("th-on");
    var buttons = document.querySelectorAll("[data-theme-toggle]");
    for (var i = 0; i < buttons.length; i++) {
      buttons[i].setAttribute("aria-pressed", t === "dark" ? "true" : "false");
      buttons[i].setAttribute("title", t === "dark" ? "Dark mode on. Switch to light mode" : "Light mode on. Switch to dark mode");
    }
  }

  apply(stored() || system());

  document.addEventListener("DOMContentLoaded", function () { apply(root.getAttribute("data-theme") || "light"); });

  document.addEventListener("click", function (e) {
    var b = e.target && e.target.closest ? e.target.closest("[data-theme-toggle]") : null;
    if (!b) { return; }
    var next = root.getAttribute("data-theme") === "dark" ? "light" : "dark";
    apply(next);
    save(next);
  });

  /* Keep other open tabs in step, and follow the system setting until the user picks a theme. */
  window.addEventListener("storage", function (e) {
    if (e.key === KEY && (e.newValue === "dark" || e.newValue === "light")) { apply(e.newValue); }
  });
  try {
    var mq = window.matchMedia("(prefers-color-scheme: dark)");
    var onChange = function () { if (!stored()) { apply(system()); } };
    if (mq.addEventListener) { mq.addEventListener("change", onChange); }
  } catch (e) { /* older browsers */ }
})();
