const express = require("express");
const mongoose = require("mongoose");
const router = express.Router();
const Juego = require("../models/juego");

router.get("/", async (req, res) => {
  const filtro = {};

  if (req.query.plataforma) {
    filtro.plataforma = req.query.plataforma;
  }

  if (req.query.max) {
    const max = Number(req.query.max);
    if (isNaN(max)) {
      return res.status(400).json({ error: "max debe ser un número" });
    }
    filtro.precio = { $lte: max };
  }

  const juegos = await Juego.find(filtro).sort({ titulo: 1 });
  res.json(juegos);
});

router.get("/:id", async (req, res) => {
  if (!mongoose.isValidObjectId(req.params.id)) {
    return res.status(400).json({ error: "Id no válido" });
  }

  const juego = await Juego.findById(req.params.id);
  if (!juego) {
    return res.status(404).json({ error: "Juego no encontrado" });
  }
  res.json(juego);
});

router.post("/", async (req, res) => {
  try {
    const juego = await Juego.create(req.body);
    res.status(201).json(juego);
  } catch (err) {
    if (err.code === 11000) {
      return res.status(400).json({ error: "Ya existe un juego con ese título" });
    }
    res.status(400).json({
      error: "Revisa los datos: título, plataforma y precio (0 o más) son obligatorios",
    });
  }
});

router.put("/:id", async (req, res) => {
  if (!mongoose.isValidObjectId(req.params.id)) {
    return res.status(400).json({ error: "Id no válido" });
  }

  try {
    const juego = await Juego.findByIdAndUpdate(req.params.id, req.body, {
      returnDocument: "after",
      runValidators: true,
    });
    if (!juego) {
      return res.status(404).json({ error: "Juego no encontrado" });
    }
    res.json(juego);
  } catch (err) {
    if (err.code === 11000) {
      return res.status(400).json({ error: "Ya existe un juego con ese título" });
    }
    res.status(400).json({ error: "Datos no válidos" });
  }
});

router.delete("/:id", async (req, res) => {
  if (!mongoose.isValidObjectId(req.params.id)) {
    return res.status(400).json({ error: "Id no válido" });
  }

  const juego = await Juego.findByIdAndDelete(req.params.id);
  if (!juego) {
    return res.status(404).json({ error: "Juego no encontrado" });
  }
  res.status(204).end();
});

module.exports = router;
