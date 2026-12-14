// Copia los archivos de la app web a www/ para empaquetarlos en la app de Android.
import {cpSync,rmSync,mkdirSync} from 'node:fs';
const files=['index.html','vault.js','manifest.webmanifest','dmsans.woff2','fraunces.woff2','icon-192.png','icon-512.png','icon-maskable.png','img'];
rmSync('www',{recursive:true,force:true});mkdirSync('www');
for(const f of files)cpSync(f,'www/'+f,{recursive:true});
// Capacitor sin bundler: el global con registerPlugin viene de @capacitor/core
cpSync('node_modules/@capacitor/core/dist/capacitor.js','www/capacitor.js');
console.log('www listo');
