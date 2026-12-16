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

router.get("/crear", (req, res) => {
  res.render("crear", { titulo: "Nuevo juego", error: null, datos: {} });
});

router.post("/", async (req, res) => {
  try {
    await Juego.create(req.body);
    res.redirect("/juegos");
  } catch (err) {
    res.render("crear", {
      titulo: "Nuevo juego",
      error: "Revisa los datos: título, plataforma y precio (0 o más) son obligatorios",
      datos: req.body,
    });
  }
});

router.get("/:id", async (req, res) => {
  try {
    const juego = await Juego.findById(req.params.id);
    if (!juego) throw new Error("Juego no encontrado");
    res.render("detalle", { titulo: juego.titulo, juego, error: null });
  } catch (err) {
    res.render("detalle", { titulo: "Juego no encontrado", juego: null, error: "Juego no encontrado" });
  }
});

router.delete("/:id", async (req, res) => {
  try {
    const borrado = await Juego.findByIdAndDelete(req.params.id);
    if (!borrado) {
      return res.json({ estado: false, mensaje: "El juego no existe" });
    }
    res.json({ estado: true, mensaje: "Juego eliminado" });
  } catch (err) {
    res.json({ estado: false, mensaje: "No se pudo eliminar" });
  }
});

router.put("/:id", async (req, res) => {
  try {
    const editado = await Juego.findByIdAndUpdate(req.params.id, req.body, {
      new: true,
      runValidators: true,
    });
    if (!editado) {
      return res.json({ estado: false, mensaje: "El juego no existe" });
    }
    res.json({ estado: true, mensaje: "Juego editado" });
  } catch (err) {
    res.json({ estado: false, mensaje: "No se pudo editar: revisa los datos" });
  }
});

module.exports = router;
