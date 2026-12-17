import { showSnackbar } from '../common/ui.js';

const wheel = document.getElementById('wheel');
const inputs = document.getElementById('inputs');
const countBtn = document.getElementById('count');
const inc = document.getElementById('inc');
const dec = document.getElementById('dec');
const spinBtn = document.getElementById('spin');
let spinning=false;
let N=6;

function setCount(n){
  N = Math.min(8, Math.max(2, n));
  countBtn.textContent = `${N}개`;
  renderInputs();
  renderWheel(getItems());
}
function renderInputs(){
  inputs.innerHTML='';
  for(let i=0;i<N;i++){
    const inp = document.createElement('input');
    inp.className='input';
    inp.placeholder = `옵션${i+1}`;
    inp.dataset.idx = i;
    inputs.appendChild(inp);
  }
}
function getItems(){
  return Array.from(inputs.querySelectorAll('input'))
    .map(i=>i.value.trim()).filter(Boolean);
}
function renderWheel(items){
  wheel.innerHTML='';
  const n = Math.max(N, items.length || N);
  const deg = 360/n;
  for(let i=0;i<n;i++){
    const txt = items[i] || `옵션${i+1}`;
    const el = document.createElement('div');
    el.className='slice';
    const color = i%2? 'rgba(91,140,255,.25)' : 'rgba(34,197,94,.25)';
    // 각 슬라이스를 동일 크기 부채꼴처럼 보이게 배경 처리
    el.style.background=`conic-gradient(${color} 0 ${deg}deg, transparent ${deg}deg 360deg)`;
    el.style.transform=`rotate(${i*deg}deg)`;
    const label = document.createElement('span');
    // 라벨을 원의 반지름 40% 지점에 배치하고, 텍스트가 위를 보도록 역회전
    const radius = 0.40; // 40% 지점
    const angle = deg/2; // 슬라이스 중앙각
    label.style.position='absolute';
    label.style.left='50%';
    label.style.top='50%';
    label.style.transform = `rotate(${angle}deg) translate(${radius*150}px) rotate(${-angle}deg) translate(-50%,-50%)`;
    label.textContent = txt;
    el.appendChild(label);
    wheel.appendChild(el);
  }
}
inc.addEventListener('click', ()=> setCount(N+1));
dec.addEventListener('click', ()=> setCount(N-1));
inputs.addEventListener('input', ()=> renderWheel(getItems()));

spinBtn.addEventListener('click', ()=>{
  if(spinning) return;
  const items = getItems();
  if(items.length<2){ showSnackbar('최소 2개 이상 입력해주세요.'); return; }
  spinning = true;
  const total = 360*8 + Math.floor(Math.random()*360);
  wheel.style.transition='transform 3.2s cubic-bezier(.17,.89,.32,1.28)';
  wheel.style.transform=`rotate(${total}deg)`;
  setTimeout(()=>{
    wheel.style.transition=''; wheel.style.transform='';
    const deg = total % 360;
    const idx = Math.floor(((360 - deg) % 360) / (360/N));
    const pick = items[idx % items.length];
    document.getElementById('result').innerHTML = `<div class="btn btn-secondary">결과: ${pick}</div>`;
    spinning=false;
  }, 3300);
});
setCount(N);
