// Client-side search/filter for clubs page
document.addEventListener('DOMContentLoaded', function () {
  const input = document.querySelector('#club-search');
  if (!input) return;

  const cards = Array.from(document.querySelectorAll('.club-card-wrapper'));
  const noResults = document.querySelector('#no-results');

  function normalize(s) {
    return (s || '').toString().trim().toLowerCase();
  }

  function filter(query) {
    const q = normalize(query);
    let visibleCount = 0;
    cards.forEach(card => {
      const name = normalize(card.getAttribute('data-name'));
      if (name.includes(q)) {
        card.classList.remove('hidden');
        visibleCount++;
      } else {
        card.classList.add('hidden');
      }
    });
    if (noResults) noResults.style.display = visibleCount === 0 ? 'block' : 'none';
  }

  // simple debounce
  let timer = null;
  input.addEventListener('input', function (e) {
    clearTimeout(timer);
    timer = setTimeout(() => filter(e.target.value), 150);
  });

  // fallback images: if an image fails to load, replace with placeholder
  document.addEventListener('error', function (ev) {
    const el = ev.target;
    if (el.tagName === 'IMG' && el.classList.contains('club-logo')) {
      el.src = 'https://via.placeholder.com/600x300?text=No+Logo';
      el.classList.add('img-error');
    }
  }, true);

});


// Preview and admin media modal logic
document.addEventListener('DOMContentLoaded', function () {
  // preview for player-edit and club-edit
  function setupPreview(fileInputSelector, previewImgSelector) {
    const input = document.querySelector(fileInputSelector);
    const preview = document.querySelector(previewImgSelector);
    if (!input || !preview) return;
    input.addEventListener('change', function (e) {
      const file = e.target.files && e.target.files[0];
      if (!file) {
        // clear preview
        preview.src = preview.getAttribute('data-default') || preview.src;
        return;
      }
      const reader = new FileReader();
      reader.onload = function (ev) {
        preview.src = ev.target.result;
      };
      reader.readAsDataURL(file);
    });
  }
  setupPreview('input[name="photoFile"]', 'img[alt="Player photo"]');
  setupPreview('input[name="logoFile"]', 'img[alt="Логотип"]');

  // admin media delete modal
  const modal = document.getElementById('mediaDeleteModal');
  if (modal) {
    let currentForm = null;
    document.querySelectorAll('.media-delete-btn').forEach(btn => {
      btn.addEventListener('click', function (e) {
        e.preventDefault();
        const type = btn.getAttribute('data-type');
        const filename = btn.getAttribute('data-filename');
        const modalTitle = modal.querySelector('.modal-title');
        const modalBody = modal.querySelector('.modal-body');
        modalTitle.textContent = 'Удалить файл?';
        modalBody.textContent = `Вы уверены, что хотите удалить ${filename} (${type})? Это действие необратимо.`;
        // set hidden inputs in confirm form
        currentForm = modal.querySelector('form');
        currentForm.querySelector('input[name="type"]').value = type;
        currentForm.querySelector('input[name="filename"]').value = filename;
        // show bootstrap modal
        const bsModal = new bootstrap.Modal(modal);
        bsModal.show();
      });
    });
  }

});

