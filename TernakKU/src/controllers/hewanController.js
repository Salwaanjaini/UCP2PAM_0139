const { Hewan } = require("../models");

function validate(body) {
  if (!body.nama || !String(body.nama).trim()) return "Nama hewan wajib diisi.";
  if (!body.jenis || !String(body.jenis).trim()) return "Jenis hewan wajib diisi.";
  if (body.harga === undefined || body.harga === null || body.harga === "" ||
      !Number.isInteger(Number(body.harga)) || Number(body.harga) < 0) return "Harga harus berupa angka bulat nol atau lebih.";
  if (body.status && !["tersedia", "terjual"].includes(String(body.status).toLowerCase())) return "Status hanya boleh tersedia atau terjual.";
  if (body.tanggal_lahir && Number.isNaN(Date.parse(body.tanggal_lahir))) return "Format tanggal lahir tidak valid. Gunakan YYYY-MM-DD.";
  return null;
}
function payload(body) {
  return {
    nama: String(body.nama).trim(),
    jenis: String(body.jenis).trim(),
    tanggal_lahir: body.tanggal_lahir || null,
    harga: Number(body.harga),
    status: String(body.status || "tersedia").toLowerCase()
  };
}

exports.getAll = async (req, res) => {
  try {
    const data = await Hewan.findAll({ where: { user_id: req.user.id }, order: [["createdAt", "DESC"]] });
    return res.json({ success: true, message: "Data hewan berhasil diambil.", data });
  } catch (e) {
    console.error(e);
    return res.status(500).json({ success: false, message: "Gagal mengambil data hewan." });
  }
};

exports.getById = async (req, res) => {
  try {
    const data = await Hewan.findOne({ where: { id: req.params.id, user_id: req.user.id } });
    if (!data) return res.status(404).json({ success: false, message: "Data hewan tidak ditemukan." });
    return res.json({ success: true, message: "Data hewan berhasil ditemukan.", data });
  } catch (e) {
    console.error(e);
    return res.status(500).json({ success: false, message: "Gagal mengambil detail hewan." });
  }
};

exports.create = async (req, res) => {
  try {
    const error = validate(req.body);
    if (error) return res.status(400).json({ success: false, message: error });
    const data = await Hewan.create({ ...payload(req.body), user_id: req.user.id });
    return res.status(201).json({ success: true, message: "Data hewan berhasil ditambahkan.", data });
  } catch (e) {
    console.error(e);
    return res.status(500).json({ success: false, message: "Gagal menambahkan data hewan." });
  }
};

exports.update = async (req, res) => {
  try {
    const error = validate(req.body);
    if (error) return res.status(400).json({ success: false, message: error });
    const hewan = await Hewan.findOne({ where: { id: req.params.id, user_id: req.user.id } });
    if (!hewan) return res.status(404).json({ success: false, message: "Data hewan tidak ditemukan." });
    await hewan.update(payload(req.body));
    return res.json({ success: true, message: "Data hewan berhasil diperbarui.", data: hewan });
  } catch (e) {
    console.error(e);
    return res.status(500).json({ success: false, message: "Gagal memperbarui data hewan." });
  }
};

exports.remove = async (req, res) => {
  try {
    const hewan = await Hewan.findOne({ where: { id: req.params.id, user_id: req.user.id } });
    if (!hewan) return res.status(404).json({ success: false, message: "Data hewan tidak ditemukan." });
    await hewan.destroy();
    return res.json({ success: true, message: "Data hewan berhasil dihapus.", data: null });
  } catch (e) {
    console.error(e);
    return res.status(500).json({ success: false, message: "Gagal menghapus data hewan." });
  }
};
