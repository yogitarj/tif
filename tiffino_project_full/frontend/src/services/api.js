const API = process.env.REACT_APP_API_URL || 'http://localhost:8080/api';

export async function getFoods(){
  const res = await fetch(API + '/foods');
  if(!res.ok) throw new Error('Network error');
  return res.json();
}
