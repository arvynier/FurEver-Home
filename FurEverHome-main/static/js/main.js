/*
 * FurEver Home - main.js
 * Marks the page as "JavaScript available" so the CSS can switch on enhancements.
 * Every page works without JavaScript; these files only add convenience.
 */
(function () {
  'use strict';
  document.documentElement.classList.add('js');

  /* Small helper shared by the other files: run a function once the DOM is ready. */
  window.FurEver = window.FurEver || {};
  window.FurEver.ready = function (fn) {
    if (document.readyState === 'loading') {
      document.addEventListener('DOMContentLoaded', fn);
    } else {
      fn();
    }
  };

  /* Flash messages can be dismissed. */
  window.FurEver.ready(function () {
    document.querySelectorAll('.flash').forEach(function (flash) {
      flash.addEventListener('click', function () {
        flash.hidden = true;
      });
    });
  });
})();
