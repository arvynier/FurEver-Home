/*
 * FurEver Home - navigation.js
 * Profile dropdown, mobile menu, expandable guide sections and confirm dialogs.
 */
(function () {
  'use strict';

  window.FurEver.ready(function () {
    /* ---- Profile dropdown (a <details> element: works without JavaScript too) ---- */
    var menus = document.querySelectorAll('details.who-menu');
    document.addEventListener('click', function (event) {
      menus.forEach(function (menu) {
        if (menu.open && !menu.contains(event.target)) { menu.open = false; }
      });
    });
    document.addEventListener('keydown', function (event) {
      if (event.key === 'Escape') {
        menus.forEach(function (menu) { menu.open = false; });
      }
    });

    /* ---- Mobile menu ---- */
    var burger = document.querySelector('[data-nav-toggle]');
    var nav = document.querySelector('.menu');
    if (burger && nav) {
      burger.addEventListener('click', function () {
        var open = nav.classList.toggle('open');
        burger.setAttribute('aria-expanded', open ? 'true' : 'false');
      });
    }

    /* ---- Expand / collapse all (Care guide) ---- */
    document.querySelectorAll('[data-toggle-all]').forEach(function (button) {
      button.addEventListener('click', function () {
        var sections = document.querySelectorAll('details.fold');
        var anyClosed = Array.prototype.some.call(sections, function (d) { return !d.open; });
        sections.forEach(function (d) { d.open = anyClosed; });
        button.textContent = anyClosed ? 'Collapse all' : 'Expand all';
      });
    });

    /* ---- Confirm dialogs (native confirm) ---- */
    function csrfToken() {
      var field = document.querySelector('input[name="_csrf"]');
      return field ? field.value : '';
    }

    document.addEventListener('click', function (event) {
      var el = event.target.closest('[data-confirm]');
      if (!el || el.tagName !== 'A') {
        return;
      }
      event.preventDefault();
      if (!window.confirm(el.getAttribute('data-confirm'))) {
        return;
      }
      /* Same endpoint and same fields as the server's own confirmation page, sent as a POST. */
      var action = el.getAttribute('data-post');
      if (!action) {
        window.location.href = el.href;
        return;
      }
      var form = document.createElement('form');
      form.method = 'post';
      form.action = action;
      var params = new URLSearchParams(el.getAttribute('data-fields') || '');
      params.append('_csrf', csrfToken());
      params.forEach(function (value, key) {
        var input = document.createElement('input');
        input.type = 'hidden';
        input.name = key;
        input.value = value;
        form.appendChild(input);
      });
      document.body.appendChild(form);
      form.submit();
    });

    /* Forms that carry data-confirm (e.g. log out of a destructive action) */
    document.addEventListener('submit', function (event) {
      var form = event.target;
      if (form.hasAttribute && form.hasAttribute('data-confirm') && !window.confirm(form.getAttribute('data-confirm'))) {
        event.preventDefault();
      }
    });
  });
})();
