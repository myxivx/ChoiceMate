const baseByScript = (() => {
  // /choicemate 컨텍스트로 고정
  const ctx = '/choicemate';
  const origin = location.origin;
  return origin + ctx;
})();

export async function apiPost(path, data){
  const res = await fetch(`${baseByScript}${path}`,{
    method:'POST',
    headers:{'Content-Type':'application/json'},
    body: JSON.stringify(data)
  });
  if(!res.ok){
    const text = await res.text().catch(()=> '');
    throw new Error(`API ${path} 실패: ${res.status} ${text}`);
  }
  return res.json();
}
export async function apiGet(path, params){
  const qs = params ? '?' + new URLSearchParams(params).toString() : '';
  const res = await fetch(`${baseByScript}${path}${qs}`);
  if(!res.ok) throw new Error(`API ${path} 실패: ${res.status}`);
  return res.json();
}
