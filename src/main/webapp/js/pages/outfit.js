import { withLoading, renderRecommendations, showSnackbar } from '../common/ui.js';
import { apiPost } from '../common/api.js';

const $ = id => document.getElementById(id);
const formEl = $('outfitForm');
const resultEl = $('outfitResult');
const wrapEl = $('outfitWrap');
const btnOutfit = $('btnOutfit');

if (!formEl || !resultEl || !wrapEl || !btnOutfit) {
  console.error('[outfit] 필수 DOM 요소를 찾지 못했습니다.', { formEl, resultEl, wrapEl, btnOutfit });
} else {
  const chips = Array.from(document.querySelectorAll('#styleChips .btn[data-val]'));
  chips.forEach(btn => {
    btn.addEventListener('click', () => btn.classList.toggle('btn-primary'));
  });

  const parseMulti = value => (value || '').split(',').map(t => t.trim()).filter(Boolean);
  const collectStyles = () => {
    const preset = chips.filter(btn => btn.classList.contains('btn-primary')).map(btn => btn.dataset.val);
    const custom = parseMulti($('styleCustom').value);
    return Array.from(new Set([...preset, ...custom]));
  };

  const hint = $('weatherHint');
  if (hint) hint.textContent = '현재는 기본 날씨값으로 추천합니다. 날씨 API 연동은 다음 단계에서 고도화합니다.';

  btnOutfit.addEventListener('click', async () => {
    const payload = {
      temperature: 20,
      weather: 'sunny',
      occasion: $('occasion').value,
      style: collectStyles().join(', ')
    };

    await withLoading(formEl, async () => {
      try {
        const res = await apiPost('/api/outfit/recommend', payload);
        const items = res?.data?.items || [];
        resultEl.style.display = 'block';
        renderRecommendations(wrapEl, items);
        resultEl.scrollIntoView({ behavior: 'smooth' });
      } catch (e) {
        console.error(e);
        showSnackbar('코디 추천 중 오류가 발생했어요. 서버 실행 상태를 확인해주세요.');
      }
    });
  });
}
