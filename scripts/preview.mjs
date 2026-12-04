import { createServer } from "node:http";
import { existsSync, readFileSync, statSync } from "node:fs";
import { extname, join, resolve } from "node:path";
import { loadDotEnv } from "./env.mjs";

const rootDir = process.cwd();
const { port, host } = loadDotEnv(rootDir);
const distDir = resolve(rootDir, "build/dist/wasmJs/productionExecutable");

if (!existsSync(distDir)) {
  console.error(
    `[preview] Distribution directory not found: ${distDir}\nRun "npm run build" first.`,
  );
  process.exit(1);
}

const MIME_TYPES = {
  ".html": "text/html; charset=utf-8",
  ".js": "application/javascript; charset=utf-8",
  ".mjs": "application/javascript; charset=utf-8",
  ".css": "text/css; charset=utf-8",
  ".wasm": "application/wasm",
  ".json": "application/json; charset=utf-8",
  ".svg": "image/svg+xml",
  ".png": "image/png",
  ".ico": "image/x-icon",
};

const server = createServer((req, res) => {
  const reqPath = (req.url || "/").split("?")[0] || "/";
  const safePath = reqPath === "/" ? "/index.html" : reqPath;
  let filePath = join(distDir, safePath);

  if (!filePath.startsWith(distDir) || !existsSync(filePath) || statSync(filePath).isDirectory()) {
    filePath = join(distDir, "index.html");
  }

  const ext = extname(filePath).toLowerCase();
  const contentType = MIME_TYPES[ext] || "application/octet-stream";

  try {
    const content = readFileSync(filePath);
    res.writeHead(200, { "Content-Type": contentType });
    res.end(content);
  } catch {
    res.writeHead(500, { "Content-Type": "text/plain; charset=utf-8" });
    res.end("Internal Server Error");
  }
});

server.listen(port, host, () => {
  console.log(`[preview] Serving ${distDir} at http://${host}:${port}`);
});
