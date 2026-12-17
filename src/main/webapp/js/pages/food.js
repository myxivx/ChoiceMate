import { withLoading, showSnackbar, renderRecommendations } from '../common/ui.js';
import { apiPost } from '../common/api.js';

const $ = id => document.getElementById(id);
const formEl = $('formSec');
const resultEl = $('resultSec');
const wrapEl = $('resultWrap');
const fuEl = $('followUp');
const btnRecommend = $('btnRecommend');

if (!formEl || !resultEl || !wrapEl || !fuEl || !btnRecommend) {
  console.error('[food] 필수 DOM 요소를 찾지 못했습니다.', { formEl, resultEl, wrapEl, fuEl, btnRecommend });
} else {
  const chips = Array.from(document.querySelectorAll('#cuisineChips .btn[data-val]'));
  chips.forEach(btn => {
    btn.addEventListener('click', () => btn.classList.toggle('btn-primary'));
  });

  const parseMulti = value => (value || '').split(',').map(x => x.trim()).filter(Boolean);

  const collectCuisines = () => {
    const preset = chips.filter(btn => btn.classList.contains('btn-primary')).map(btn => btn.dataset.val);
    const custom = parseMulti($('cuisineCustom').value);
    return Array.from(new Set([...preset, ...custom]));
  };

  const collectPeople = () => {
    const selected = $('peopleSel').value ? Number($('peopleSel').value) : null;
    const custom = $('peopleCustom').value ? Number($('peopleCustom').value) : null;
    return custom || selected || null;
  };

  btnRecommend.addEventListener('click', async () => {
    const mood = $('mood').value.trim();
    if (!mood) {
      showSnackbar('상황/기분을 입력해주세요.');
      $('mood').focus();
      return;
    }

    const payload = {
      mood,
      cuisine: collectCuisines().join(', '),
      exclude: $('exclude').value || '',
      people: collectPeople()
    };

    await withLoading(formEl, async () => {
      try {
        const res = await apiPost('/api/food/recommend', payload);
        const items = res?.data?.recommendations || [];
        resultEl.style.display = 'block';
        renderRecommendations(wrapEl, items);
        fuEl.style.display = 'block';
        resultEl.scrollIntoView({ behavior: 'smooth' });
      } catch (e) {
        console.error(e);
        showSnackbar('추천 중 오류가 발생했어요. 서버 실행 상태를 확인해주세요.');
      }
    });
  });

  $('btnNearby')?.addEventListener('click', () => {
    showSnackbar('근처 맛집 기능은 추후 개발 예정입니다.');
  });

  $('btnSkip')?.addEventListener('click', () => showSnackbar('다음에 도와드릴게요!'));
}
