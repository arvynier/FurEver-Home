/*
 * FurEver Home - form-validation.js
 * Friendly, instant feedback on forms. This is only a convenience: the Java server
 * validates everything again, and the forms still submit normally without JavaScript.
 */
(function () {
  'use strict';

  function messageBox(field) {
    var box = field.parentNode.querySelector('.fv-msg');
    if (!box) {
      box = document.createElement('div');
      box.className = 'fv-msg';
      box.setAttribute('role', 'alert');
      field.parentNode.appendChild(box);
    }
    return box;
  }

  function show(field, text) {
    var box = messageBox(field);
    box.textContent = text;
    field.classList.add('err');
  }

  function clear(field) {
    var box = field.parentNode.querySelector('.fv-msg');
    if (box) { box.textContent = ''; }
    field.classList.remove('err');
  }

  function check(field) {
    var value = field.value.trim();
    if (field.required && value === '') {
      show(field, 'This field is required.');
      return false;
    }
    if (value !== '' && field.type === 'email' && !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(value)) {
      show(field, 'Please enter a valid email address.');
      return false;
    }
    var max = parseInt(field.getAttribute('maxlength') || field.getAttribute('data-maxlength') || '0', 10);
    if (max > 0 && field.value.length > max) {
      show(field, 'Please use ' + max + ' characters or fewer.');
      return false;
    }
    if (field.name === 'confirm') {
      var pw = field.form.querySelector('input[name="password"]');
      if (pw && field.value !== pw.value) {
        show(field, 'The passwords do not match.');
        return false;
      }
    }
    clear(field);
    return true;
  }

  window.FurEver.ready(function () {
    /* Required markers on labels */
    document.querySelectorAll('form[data-validate] [required]').forEach(function (field) {
      var label = field.id ? document.querySelector('label[for="' + field.id + '"]') : null;
      if (label && !label.querySelector('.req')) {
        var star = document.createElement('span');
        star.className = 'req';
        star.setAttribute('aria-hidden', 'true');
        star.textContent = ' *';
        label.appendChild(star);
      }
    });

    /* Character counters */
    document.querySelectorAll('[data-maxlength]').forEach(function (field) {
      var max = parseInt(field.getAttribute('data-maxlength'), 10);
      var counter = document.createElement('div');
      counter.className = 'counter';
      field.parentNode.appendChild(counter);
      function update() {
        var left = max - field.value.length;
        counter.textContent = field.value.length + ' / ' + max;
        counter.classList.toggle('over', left < 0);
      }
      field.addEventListener('input', update);
      update();
    });

    document.querySelectorAll('form[data-validate]').forEach(function (form) {
      form.setAttribute('novalidate', 'novalidate');
      var fields = Array.prototype.slice.call(form.querySelectorAll('input, textarea, select'))
        .filter(function (f) { return f.type !== 'hidden' && f.type !== 'file' && f.type !== 'radio' && f.type !== 'checkbox'; });

      fields.forEach(function (field) {
        field.addEventListener('blur', function () { check(field); });
        field.addEventListener('input', function () {
          if (field.classList.contains('err')) { check(field); }
        });
      });

      form.addEventListener('submit', function (event) {
        var firstBad = null;
        fields.forEach(function (field) {
          if (!check(field) && !firstBad) { firstBad = field; }
        });
        /* radio groups that are required */
        form.querySelectorAll('.choice').forEach(function (group) {
          var any = group.querySelector('input[type="radio"]');
          if (any && any.required && !group.querySelector('input:checked')) {
            if (!firstBad) { firstBad = any; }
          }
        });
        if (firstBad) {
          event.preventDefault();
          firstBad.focus();
        }
      });
    });
  });
})();
