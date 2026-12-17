import { withLoading, renderRecommendations, showSnackbar } from '../common/ui.js';
import { apiPost } from '../common/api.js';

const $ = id => document.getElementById(id);
const formEl = $('placeForm');
const resultEl = $('placeResult');
const wrapEl = $('placeWrap');
const btnPlace = $('btnPlace');

if (!formEl || !resultEl || !wrapEl || !btnPlace) {
  console.error('[place] 필수 DOM 요소를 찾지 못했습니다.', { formEl, resultEl, wrapEl, btnPlace });
} else {
  const chips = Array.from(document.querySelectorAll('#ptypeChips .btn[data-val]'));
  chips.forEach(btn => {
    btn.addEventListener('click', () => btn.classList.toggle('btn-primary'));
  });

  const parseMulti = value => (value || '').split(',').map(t => t.trim()).filter(Boolean);
  const collectTypes = () => {
    const preset = chips.filter(btn => btn.classList.contains('btn-primary')).map(btn => btn.dataset.val);
    const custom = parseMulti($('ptypeCustom').value);
    return Array.from(new Set([...preset, ...custom]));
  };

  const collectPurpose = () => ($('purposeCustom').value.trim() || $('purposeSel').value).trim();

  btnPlace.addEventListener('click', async () => {
    const payload = {
      purpose: collectPurpose(),
      atmosphere: $('atmosphere').value,
      placeType: collectTypes().join(', '),
      location: $('location').value || '서울'
    };

    await withLoading(formEl, async () => {
      try {
        const res = await apiPost('/api/place/recommend', payload);
        const items = res?.data?.recommendations || [];
        resultEl.style.display = 'block';
        renderRecommendations(wrapEl, items);
        resultEl.scrollIntoView({ behavior: 'smooth' });
      } catch (e) {
        console.error(e);
        showSnackbar('장소 추천 중 오류가 발생했어요. 서버 실행 상태를 확인해주세요.');
      }
    });
  });
}
