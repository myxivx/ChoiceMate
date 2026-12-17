export function showSnackbar(msg, timeout = 2200) {
  let bar = document.querySelector('.snackbar');
  if (!bar) {
    bar = document.createElement('div');
    bar.className = 'snackbar';
    document.body.appendChild(bar);
  }
  bar.textContent = msg;
  bar.classList.add('show');
  setTimeout(() => bar.classList.remove('show'), timeout);
}

export function withLoading(container, fn) {
  let loader = container.querySelector('.loader');
  if (!loader) {
    loader = document.createElement('div');
    loader.className = 'loader';
    loader.innerHTML = '<div class="spinner"></div>';
    container.appendChild(loader);
  }
  loader.classList.add('show');
  return Promise.resolve(fn()).finally(() => loader.classList.remove('show'));
}

export function renderRecommendations(container, items) {
  const list = document.createElement('div');
  list.className = 'rec-list';

  if (!Array.isArray(items) || items.length === 0) {
    container.innerHTML = '<div class="helper">추천 결과가 없습니다.</div>';
    return;
  }

  items.forEach((it) => {
    const card = document.createElement('div');
    card.className = 'card rec-card';

    const title = it.name || it.title || '추천';
    const tagsHtml = Array.isArray(it.tags)
      ? `<div class="rec-tags">${it.tags.map(t => `<span class="tag">#${escapeHtml(t)}</span>`).join('')}</div>`
      : '';

    card.innerHTML = `
      <div class="rec-emoji">${escapeHtml(it.emoji || '✨')}</div>
      <div>
        <div class="rec-title">${escapeHtml(title)}</div>
        ${it.category ? `<div class="helper">${escapeHtml(it.category)}</div>` : ''}
        ${it.reason ? `<div class="rec-reason">${escapeHtml(it.reason)}</div>` : ''}
        ${tagsHtml}
        ${it.estimatedPrice ? `<div class="helper">예상가격: ${escapeHtml(it.estimatedPrice)}</div>` : ''}
      </div>`;
    list.appendChild(card);
  });

  container.innerHTML = '';
  container.appendChild(list);
}

export function escapeHtml(value) {
  return String(value ?? '')
    .replaceAll('&', '&amp;')
    .replaceAll('<', '&lt;')
    .replaceAll('>', '&gt;')
    .replaceAll('"', '&quot;')
    .replaceAll("'", '&#039;');
}

// 네이버 지도/검색 연동은 추후 개발로 보류합니다.
export function naverSearchUrl(query) {
  const q = encodeURIComponent(String(query || '').trim());
  return `https://search.naver.com/search.naver?query=${q}`;
}
