/*
 * FurEver Home - animal-filters.js
 * Live search and filtering for the animal lists (Browse, My listings).
 * It only hides or shows the cards that the server already sent. Nothing is fetched,
 * and the normal "Apply filters" form still works with the server when JavaScript is off.
 */
(function () {
  'use strict';

  window.FurEver.ready(function () {
    var form = document.querySelector('[data-live-filter]');
    var list = document.querySelector('[data-card-list]');
    if (!form || !list) {
      return;
    }
    var cards = Array.prototype.slice.call(list.querySelectorAll('[data-card]'));
    var empty = document.querySelector('[data-empty]');
    var count = document.querySelector('[data-count]');
    var noun = count ? (count.getAttribute('data-noun') || 'animal') : 'animal';

    function radioValue(name) {
      var picked = form.querySelector('input[name="' + name + '"]:checked');
      return picked ? picked.value : '';
    }

    function apply() {
      var queryField = form.querySelector('input[name="q"]');
      var query = queryField ? queryField.value.trim().toLowerCase() : '';
      var type = radioValue('type');
      var listing = radioValue('listing');
      var statusField = form.querySelector('select[name="status"]');
      var status = statusField ? statusField.value : '';
      var vaccField = form.querySelector('input[name="vacc"]');
      var spayField = form.querySelector('input[name="spay"]');
      var vaccOnly = vaccField && vaccField.checked;
      var spayOnly = spayField && spayField.checked;

      var shown = 0;
      cards.forEach(function (card) {
        var ok = true;
        if (query && (card.getAttribute('data-search') || '').indexOf(query) === -1) { ok = false; }
        if (type && card.getAttribute('data-type') !== type) { ok = false; }
        if (listing && card.getAttribute('data-listing') !== listing) { ok = false; }
        if (status && card.getAttribute('data-status') !== status) { ok = false; }
        if (vaccOnly && card.getAttribute('data-vacc') !== 'true') { ok = false; }
        if (spayOnly && card.getAttribute('data-spay') !== 'true') { ok = false; }
        card.hidden = !ok;
        if (ok) { shown++; }
      });

      if (count) {
        count.textContent = shown + ' ' + noun + (shown === 1 ? '' : 's') + ' shown';
      }
      if (empty && cards.length > 0) {
        empty.hidden = shown !== 0;
      }
    }

    form.addEventListener('input', apply);
    form.addEventListener('change', apply);
    form.addEventListener('reset', function () {
      window.setTimeout(apply, 0);
    });

    /* "Clear" resets the fields on the page instead of reloading. */
    var clear = form.querySelector('[data-clear]');
    if (clear) {
      clear.addEventListener('click', function (event) {
        event.preventDefault();
        form.reset();
        Array.prototype.forEach.call(form.elements, function (el) {
          if (el.type === 'text' || el.type === 'search') { el.value = ''; }
          if (el.type === 'checkbox') { el.checked = false; }
          if (el.type === 'radio') { el.checked = el.value === ''; }
          if (el.tagName === 'SELECT') { el.value = ''; }
        });
        apply();
      });
    }

    /* Pressing Enter in the search box should not reload the page when JavaScript is on. */
    form.addEventListener('submit', function (event) {
      var active = document.activeElement;
      if (active && active.name === 'q') {
        event.preventDefault();
      }
    });

    apply();
  });
})();
