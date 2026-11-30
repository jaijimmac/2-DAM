const express = require("express");
const router = express.Router();
const Juego = require("../models/juego");

router.get("/", async (req, res) => {
  const juegos = await Juego.find().sort({ titulo: 1 });
  res.render("juegos", { titulo: "Juegos", juegos });
});

router.get("/baratos", async (req, res) => {
  const juegos = await Juego.find({ precio: { $lt: 30 } }).sort({ precio: 1 });
  res.render("juegos", { titulo: "Juegos de menos de 30 €", juegos });
});

module.exports = router;
