const http = require("http");
const os = require("os");

const servidor = http.createServer((req, res) => {
  console.log(req.method, req.url);
  if (req.url === "/") {
    res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
    res.end(`
        <h1>Inicio</h1>
        <ul>
            <li><a href="/sobre-mi">Sobre Mi</a></li>
            <li><a href="/aficiones">Aficiones</a></li>
            <li><a href="/hora">Hora</a></li>
        </ul>
        `);
  } else if (req.url === "/sobre-mi") {
    res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
    res.end(`
        <h1>Jaime</h1>
        <p>Me llamo Jaime Jiménez y vivo en España.</p>
        `);
  } else if (req.url === "/aficiones") {
    res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
    res.end(`
        <h1>Jaime</h1>
        <ul>
            <li>Música</li>
            <li>Deporte</li>
            <li>VideoJuegos</li>
        </ul>
        `);
  } else if (req.url === "/hora") {
    let hora = new Date();
    res.writeHead(200, { "Content-Type": "text/html; charset=utf-8" });
    res.end(`
        <h1>Son las ${hora.toTimeString()}</h1>
        `);
  } else {
    res.writeHead(400, { "Content-Type": "text/html; charset=utf-8" });
    res.end(`
        <h1>La ruta indicada no existe. Volver a <a href="/">Inicio</a></h1>
        `);
  }
});

servidor.listen(3000, () => {
  console.log(`Servidor en http://localhost:3000`);
});
