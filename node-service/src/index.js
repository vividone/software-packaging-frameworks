const express = require("express");
const pkg = require("../package.json");

const app = express();
const PORT = process.env.PORT || 3001;
const APP_ENV = process.env.APP_ENV || "development";
const DB_HOST = process.env.DB_HOST || "localhost:5432";

app.get("/health", (req, res) => {
  res.json({
    service: pkg.name,
    version: pkg.version,
    environment: APP_ENV,
    database: DB_HOST,
    status: "UP"
  });
});

const server = app.listen(PORT, () => {
  console.log(`[NODE] ${pkg.name} v${pkg.version} running in [${APP_ENV}] on port ${PORT} (DB=${DB_HOST})`);
  if (process.env.SMOKE_TEST === "true") {
    setTimeout(() => { server.close(); process.exit(0); }, 500);
  }
});
