const { DataTypes } = require("sequelize");
const sequelize = require("../config/database");
module.exports = sequelize.define("Hewan", {
  id: { type: DataTypes.INTEGER.UNSIGNED, autoIncrement: true, primaryKey: true },
  nama: { type: DataTypes.STRING(100), allowNull: false },
  jenis: { type: DataTypes.STRING(80), allowNull: false },
  tanggal_lahir: { type: DataTypes.DATEONLY, allowNull: true },
  harga: { type: DataTypes.INTEGER.UNSIGNED, allowNull: false },
  status: { type: DataTypes.ENUM("tersedia", "terjual"), allowNull: false, defaultValue: "tersedia" },
  user_id: { type: DataTypes.INTEGER.UNSIGNED, allowNull: false }
}, { tableName: "hewan", timestamps: true });
