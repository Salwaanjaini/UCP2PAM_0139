const User = require("./User");
const Hewan = require("./Hewan");
User.hasMany(Hewan, { foreignKey: "user_id", as: "hewan", onDelete: "CASCADE" });
Hewan.belongsTo(User, { foreignKey: "user_id", as: "pemilik" });
module.exports = { User, Hewan };
