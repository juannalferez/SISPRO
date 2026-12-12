// Datos de ejemplo (luego se reemplazan por llamadas a la API de Spring Boot)
const dia=n=>{const d=new Date();d.setDate(d.getDate()+n);return d.toISOString().slice(0,10)};
const ESTADOS=["Recibido","En producción","Listo","Entregado"];
const SERVICIOS=["Corte","Impresión","Anillado","Empaque"];
// Anillos: 1 caja = 200 tiras; cada tira ("marranito") trae 6 cuadernos y 90-100 loops según el calibre.
// paso = espacio entre loops (solo existen 3:1 y 2:1).
// rinde = cuadernos básicos que alcanza a armar una caja (aprox., ya con desperdicio).
const materiales=[
 {id:"AN08N",n:"Anillo 8 mm 3:1 negro",paso:"3:1",unidad:"cajas",tirasCaja:200,loopsTira:100,rinde:1000,s:20,min:5},
 {id:"AN08N2",n:"Anillo 8 mm 2:1 negro",paso:"2:1",unidad:"cajas",tirasCaja:200,loopsTira:70,rinde:1000,s:6,min:5},
 {id:"AN16B",n:"Anillo 16 mm 2:1 blanco",paso:"2:1",unidad:"cajas",tirasCaja:200,loopsTira:90,rinde:1000,s:12,min:5},
 {id:"AN12A",n:"Anillo 12 mm 3:1 azul",paso:"3:1",unidad:"cajas",tirasCaja:200,loopsTira:95,rinde:1000,s:3,min:5},
 {id:"PAP",n:"Papel bond carta",unidad:"resmas",s:90,min:100}];
const MAT=id=>materiales.find(m=>m.id===id);
const usaAnillo=p=>p.mat&&MAT(p.mat).rinde;
const cajasNec=p=>usaAnillo(p)?p.cant/MAT(p.mat).rinde:0;
const tirasNec=p=>usaAnillo(p)?Math.ceil(cajasNec(p)*MAT(p.mat).tirasCaja):0;
const n1=x=>(Math.round(x*10)/10).toLocaleString("es-CO");
const PEDIDOS_BASE=[
 {id:101,cliente:"Juan Pérez",servicios:["Corte", "Impresión", "Anillado"],cant:500,producto:"cuadernos Sena",esp:[{k:"Anillado",v:"Lateral"},{k:"Anillo",v:"Seccionado"},{k:"Loops",v:"10"},{k:"Color",v:"Negro"}],mat:"AN08N",entrega:dia(2),estado:"En producción"},
 {id:102,cliente:"Papelería Central",servicios:["Impresión"],cant:1200,producto:"libretas carta",esp:[{k:"Portada",v:"Impresa a 2 tintas"},{k:"Interior",v:"Rayado"}],mat:null,entrega:dia(5),estado:"Recibido"},
 {id:103,cliente:"Colegio San José",servicios:["Corte", "Anillado", "Empaque"],cant:300,producto:"cuadernos Sena",esp:[{k:"Anillado",v:"Lateral"},{k:"Anillo",v:"Seccionado"},{k:"Loops",v:"10"},{k:"Color",v:"Blanco"}],mat:"AN16B",entrega:dia(1),estado:"En producción"},
 {id:104,cliente:"María Gómez",servicios:["Anillado"],cant:80,producto:"cuadernos Sena",esp:[{k:"Anillado",v:"Lateral"},{k:"Anillo",v:"Seccionado"},{k:"Loops",v:"10"},{k:"Color",v:"Negro"}],mat:"AN08N",entrega:dia(-1),estado:"Listo"},
 {id:105,cliente:"Distribuidora Andina",servicios:["Empaque"],cant:2000,producto:"cuadernos rayados",esp:[{k:"Paquetes",v:"10 unidades"},{k:"Empaque",v:"Bolsa termoencogible"}],mat:null,entrega:dia(9),estado:"Recibido"},
 {id:106,cliente:"Luis Ramírez",servicios:["Corte"],cant:50,producto:"blocs oficio",esp:[{k:"Corte",v:"A medida"},{k:"Encolado",v:"Cabecera"},{k:"Tapa",v:"Cartón"}],mat:null,entrega:dia(-4),estado:"Entregado"},
 {id:107,cliente:"Librería Norte",servicios:["Impresión", "Anillado", "Empaque"],cant:4000,producto:"cuadernos universitarios",esp:[{k:"Anillado",v:"Lateral"},{k:"Anillo",v:"Seccionado"},{k:"Loops",v:"10"},{k:"Color",v:"Azul"}],mat:"AN12A",entrega:dia(4),estado:"Recibido"}];
const TEL={"Juan Pérez":"3001112233","Papelería Central":"3002223344","Colegio San José":"3003334455","María Gómez":"3004445566","Distribuidora Andina":"3005556677","Luis Ramírez":"3006667788","Librería Norte":"3007778899"}; // teléfonos de ejemplo
PEDIDOS_BASE.forEach(p=>p.tel=TEL[p.cliente]||"");
// Guardado en el navegador (localStorage) mientras no exista el backend
const KEY="sispro_pedidos_v4";
let pedidos=PEDIDOS_BASE;
try{const g=localStorage.getItem(KEY);if(g)pedidos=JSON.parse(g)}catch(e){}
const guardar=()=>{try{localStorage.setItem(KEY,JSON.stringify(pedidos))}catch(e){}};
const restablecer=()=>{try{localStorage.removeItem(KEY)}catch(e){};location.reload()};
// Aviso por WhatsApp: abre el chat con el mensaje escrito; la persona solo pulsa enviar (sin API)
const avisarWA=p=>{const t=String(p.tel||"").replace(/\D/g,""),num=t.length===10?"57"+t:t;
 const msg=`Hola ${p.cliente}, su pedido #${p.id} (${p.cant} ${p.producto}) ya está listo para entrega.`;
 window.open("https://wa.me/"+num+"?text="+encodeURIComponent(msg),"_blank","noopener")};
const aviso=p=>p.estado==="Listo"?(p.tel?`<button class="btn sec sm" data-wa="${p.id}">Avisar al cliente</button>`:'<small>Sin teléfono</small>'):"";
const espTxt=p=>(p.esp||[]).map(e=>e.k&&e.v?e.k+": "+e.v:(e.k||e.v)).join(" · ");
const esc=t=>String(t).replace(/[&<>"]/g,c=>({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;"}[c]));
const slug=e=>e==="En producción"?"produccion":e.toLowerCase();
const fmt=f=>new Date(f+"T00:00").toLocaleDateString("es-CO",{day:"numeric",month:"short"});
const dias=f=>Math.round((new Date(f+"T00:00")-new Date(new Date().toDateString()))/864e5);
function shell(on){
 const m=[["dashboard.html","Dashboard"],["#","Clientes"],["#","Servicios"],["pedidos.html","Pedidos"],["#","Producción"],["#","Inventario"],["#","Reportes"]];
 const nav=document.getElementById("nav");
 nav.innerHTML='<div class="head"><div class="logo"><img src="img/logo.png" alt="SISPRO"></div><button type="button" class="burger" id="burger" aria-label="Abrir menú" aria-expanded="false" aria-controls="links"><span></span><span></span><span></span></button></div>'+
  '<div class="links" id="links">'+m.map(([h,t])=>
  `<a href="${h}" class="${t===on?"on":h==="#"?"off":""}" ${h==="#"?'aria-disabled="true" title="Módulo pendiente"':""}>${t}</a>`).join("")+
  '<a class="out" href="index.html">Cerrar sesión</a></div>';
 const b=document.getElementById("burger");
 b.onclick=()=>{const o=nav.classList.toggle("open");b.setAttribute("aria-expanded",o);b.setAttribute("aria-label",o?"Cerrar menú":"Abrir menú")};
}
