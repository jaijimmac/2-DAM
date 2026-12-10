const express = require("express");
const app = express();
const PORT = 3000;

app.set("view engine", "ejs");
app.set("views", __dirname + "/views");
app.use(express.static(__dirname + "/public"));

app.use((req, res, next) => {
  const hora = new Date().toLocaleTimeString();
  console.log(`${hora} ${req.method} ${req.url}`);
  next();
});

const listadoHorarios = [];

const h1 = new Object();
h1.dia = "Lunes";
h1.horario = "08:00 - 14:30";
listadoHorarios.push(h1);

const h2 = new Object();
h2.dia = "Martes";
h2.horario = "08:00 - 14:30";
listadoHorarios.push(h2);

const h3 = new Object();
h3.dia = "Miércoles";
h3.horario = "08:00 - 14:30";
listadoHorarios.push(h3);

const h4 = new Object();
h4.dia = "Jueves";
h4.horario = "08:00 - 14:30";
listadoHorarios.push(h4);

const h5 = new Object();
h5.dia = "Viernes";
h5.horario = "08:00 - 14:30";
listadoHorarios.push(h5);

const libros = [
  {
    titulo: "El Quijote",
    autor: "Miguel de Cervantes",
    anio: 1605,
    disponible: true,
  },
  {
    titulo: "Cien años de soledad",
    autor: "Gabriel García Márquez",
    anio: 1967,
    disponible: false,
  },
  {
    titulo: "La sombra del viento",
    autor: "Carlos Ruiz Zafón",
    anio: 2001,
    disponible: true,
  },
  {
    titulo: "Clean Code",
    autor: "Robert C. Martin",
    anio: 2008,
    disponible: false,
  },
  {
    titulo: "El nombre del viento",
    autor: "Patrick Rothfuss",
    anio: 2007,
    disponible: true,
  },
];

app.get("/", (req, res) => {
  res.render("index", { titulo: "Inicio" });
});

app.get("/horario", (req, res) => {
  res.render("horario", { titulo: "Horario", listadoHorarios });
});

app.get("/libros", (req, res) => {
  res.render("libros", {
    titulo: "Libros",
    libros: libros,
  });
});

app.get("/libros/disponibles", (req, res) => {
  const librosDispo = libros.filter((libro) => libro.disponible);
  res.render("libros", {
    titulo: "Libros",
    libros: librosDispo,
  });
});

app.use((req, res) => {
  res.render("404", { titulo: "Not Found" });
});

app.listen(PORT, () => console.log("En el puerto 3000"));
