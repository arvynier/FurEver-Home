/*
 * FurEver Home - photo-viewer.js
 * Lightbox for the pet photos on Animal Details.
 * It reuses the overlays that the server already renders (.lb elements), so without
 * JavaScript the CSS-only :target viewer keeps working.
 */
(function () {
  'use strict';

  window.FurEver.ready(function () {
    var overlays = Array.prototype.slice.call(document.querySelectorAll('.lb'));
    if (overlays.length === 0) {
      return;
    }
    var current = -1;
    var lastFocus = null;

    function open(index) {
      if (index < 0 || index >= overlays.length) {
        return;
      }
      if (current >= 0) {
        overlays[current].classList.remove('is-open');
      }
      current = index;
      overlays[current].classList.add('is-open');
      document.body.classList.add('lb-lock');
      var close = overlays[current].querySelector('.lb-x');
      if (close) {
        close.focus();
      }
    }

    function close() {
      if (current < 0) {
        return;
      }
      overlays[current].classList.remove('is-open');
      current = -1;
      document.body.classList.remove('lb-lock');
      if (history.replaceState) {
        history.replaceState(null, '', location.pathname + location.search);
      }
      if (lastFocus) {
        lastFocus.focus();
      }
    }

    function step(delta) {
      if (current < 0 || overlays.length < 2) {
        return;
      }
      open((current + delta + overlays.length) % overlays.length);
    }

    /* Opening: any link that points to #photo-N */
    document.addEventListener('click', function (event) {
      var link = event.target.closest('a[href^="#photo-"]');
      if (link && !link.closest('.lb')) {
        event.preventDefault();
        lastFocus = link;
        open(parseInt(link.getAttribute('href').substring(7), 10));
        return;
      }
      if (current < 0) {
        return;
      }
      /* Inside the viewer: close, previous, next */
      var inside = event.target.closest('.lb');
      if (!inside) {
        return;
      }
      if (event.target.closest('.lb-x') || event.target.closest('.lb-bg')) {
        event.preventDefault();
        close();
      } else if (event.target.closest('.lb-prev')) {
        event.preventDefault();
        step(-1);
      } else if (event.target.closest('.lb-next')) {
        event.preventDefault();
        step(1);
      } else if (event.target === inside) {
        close(); /* click on the dark area around the picture */
      }
    });

    document.addEventListener('keydown', function (event) {
      if (current < 0) {
        return;
      }
      if (event.key === 'Escape') {
        close();
      } else if (event.key === 'ArrowLeft') {
        step(-1);
      } else if (event.key === 'ArrowRight') {
        step(1);
      }
    });
  });
})();
