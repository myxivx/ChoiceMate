const KEY = 'choicemate:lastInputs';
export function saveForm(page, data){
  const all = JSON.parse(localStorage.getItem(KEY) || '{}');
  all[page] = data; localStorage.setItem(KEY, JSON.stringify(all));
}
export function loadForm(page){
  const all = JSON.parse(localStorage.getItem(KEY) || '{}');
  return all[page] || null;
}
