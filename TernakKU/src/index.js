require("dotenv").config();
const express = require("express");
const sequelize = require("./config/database");
require("./models");
const app = express();

if (!process.env.JWT_SECRET || process.env.JWT_SECRET.length < 24) {
  throw new Error("JWT_SECRET wajib diisi dengan minimal 24 karakter.");
}

app.use(express.json());
app.use(express.urlencoded({ extended: true }));

app.get("/", (req, res) => res.json({ success: true, message: "API TernakKU aktif.", version: "1.0.0" }));
app.get("/api/v1/health", (req, res) => res.json({ success: true, message: "Server TernakKU berjalan." }));
app.use("/api/v1/auth", require("./routes/authRoutes"));
app.use("/api/v1/hewan", require("./routes/hewanRoutes"));
app.use((req, res) => res.status(404).json({ success: false, message: "Endpoint tidak ditemukan." }));

const mysql = require("mysql2/promise");

const port = Number(process.env.PORT || 3000);
(async () => {
  try {
    const connection = await mysql.createConnection({
      host: process.env.DB_HOST || "localhost",
      port: Number(process.env.DB_PORT || 3306),
      user: process.env.DB_USER || "root",
      password: process.env.DB_PASSWORD || ""
    });
    await connection.query(`CREATE DATABASE IF NOT EXISTS \`${process.env.DB_NAME || "ternakku"}\`;`);
    await connection.end();

    await sequelize.authenticate();
    console.log("Koneksi MySQL berhasil.");
    await sequelize.sync();
    app.listen(port, "0.0.0.0", () => {
      console.log(`API TernakKU berjalan pada http://localhost:${port}`);
      console.log("Android Emulator: http://10.0.2.2:3000/");
    });
  } catch (error) {
    console.error("Server gagal dijalankan:", error.message);
    process.exit(1);
  }
})();
