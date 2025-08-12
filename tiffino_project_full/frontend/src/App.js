import React, {useEffect, useState} from 'react';
import { getFoods } from './services/api';

export default function App(){
  const [foods, setFoods] = useState([]);
  useEffect(()=>{ getFoods().then(f=>setFoods(f)).catch(e=>console.error(e)); },[]);
  return (
    <div style={{padding:20}}>
      <h1>Tiffino - Home Food Delivery</h1>
      <ul>
        {foods.map(it=>(
          <li key={it.id}>{it.name} - ₹{it.price} <div style={{fontSize:12}}>{it.description}</div></li>
        ))}
      </ul>
    </div>
  );
}
