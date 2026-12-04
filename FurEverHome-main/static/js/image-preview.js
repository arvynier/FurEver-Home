/*
 * FurEver Home - image-preview.js
 * Shows a preview of the picture(s) chosen in a file input, and warns about a wrong file
 * type or a file that is too large. The server still checks every upload again.
 */
(function () {
  'use strict';

  var MAX_BYTES = 50 * 1024 * 1024;
  var ALLOWED = ['image/jpeg', 'image/png'];

  window.FurEver.ready(function () {
    document.querySelectorAll('input[type="file"][data-preview]').forEach(function (input) {
      var target = document.getElementById(input.getAttribute('data-preview'));
      var message = document.getElementById(input.getAttribute('data-preview') + '-msg');
      if (!target) {
        return;
      }
      var original = target.innerHTML; /* the server-rendered avatar or empty state */
      var urls = [];

      function reset() {
        urls.forEach(function (u) { URL.revokeObjectURL(u); });
        urls = [];
      }

      function say(text) {
        if (message) {
          message.textContent = text;
          message.hidden = text === '';
        }
      }

      input.addEventListener('change', function () {
        reset();
        say('');
        var files = Array.prototype.slice.call(input.files || []);
        if (files.length === 0) {
          target.innerHTML = original;
          return;
        }
        var maxFiles = parseInt(input.getAttribute('data-max-files') || '1', 10);
        if (files.length > maxFiles) {
          say('You can choose up to ' + maxFiles + ' photos.');
          input.value = '';
          target.innerHTML = original;
          return;
        }
        for (var i = 0; i < files.length; i++) {
          if (ALLOWED.indexOf(files[i].type) === -1) {
            say('"' + files[i].name + '" is not a JPG or PNG picture.');
            input.value = '';
            target.innerHTML = original;
            return;
          }
          if (files[i].size > MAX_BYTES) {
            say('"' + files[i].name + '" is larger than 50 MB.');
            input.value = '';
            target.innerHTML = original;
            return;
          }
        }
        /* Safe DOM: only create <img> elements with object URLs, no HTML strings. */
        while (target.firstChild) { target.removeChild(target.firstChild); }
        files.forEach(function (file) {
          var url = URL.createObjectURL(file);
          urls.push(url);
          var img = document.createElement('img');
          img.src = url;
          img.alt = 'Selected picture preview';
          img.className = 'prev-img';
          target.appendChild(img);
        });
      });
    });
  });
})();
