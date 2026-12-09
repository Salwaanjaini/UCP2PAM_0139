
const jwt = require("jsonwebtoken");

module.exports = function authMiddleware(req, res, next) {
    const authorization = req.headers.authorization;

    if (!authorization) {
        return res.status(401).json({
            success: false,
            message: "Token tidak ditemukan. Silakan login."
        });
    }

    const [scheme, token] = authorization.split(" ");

    if (scheme !== "Bearer" || !token) {
        return res.status(401).json({
            success: false,
            message: "Format token tidak valid."
        });
    }

    try {
        const decoded = jwt.verify(
            token,
            process.env.JWT_SECRET
        );

        const userId = Number(decoded.id);

        if (!Number.isInteger(userId) || userId <= 0) {
            return res.status(401).json({
                success: false,
                message: "ID pengguna dalam token tidak valid. Silakan login ulang."
            });
        }

        req.user = {
            id: userId,
            email: decoded.email
        };

        next();

    } catch (error) {
        console.error("JWT Error:", error.message);

        return res.status(401).json({
            success: false,
            message: "Token tidak valid atau sudah kedaluwarsa."
        });
    }
};
