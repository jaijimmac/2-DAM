const express = require("express");
const router = express.Router();
const Plataforma = require("../models/plataforma");

router.get("/", async (req, res) => {
  const plataformas = await Plataforma.find().sort({ nombre: 1 });
  res.render("plataformas", { titulo: "Plataformas", plataformas });
});

module.exports = router;
