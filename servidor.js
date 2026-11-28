// Abre a arena em http://localhost:8765 (o Ollama aceita pedidos vindos de localhost)
const http = require('http'), fs = require('fs'), path = require('path');
const arquivo = path.join(__dirname, 'arena.html');
http.createServer((req, res) => {
  res.writeHead(200, { 'Content-Type': 'text/html; charset=utf-8' });
  fs.createReadStream(arquivo).pipe(res);
}).listen(8765, '127.0.0.1', () => console.log('Arena aberta em http://localhost:8765  (feche esta janela para parar)'));
