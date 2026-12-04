import { spawnSync } from "node:child_process";
import { get as httpGet } from "node:http";
import { resolve } from "node:path";
import {
  getGradleCommand,
  getNpxCommand,
  loadDotEnv,
  spawnCrossPlatform,
  spawnSyncCrossPlatform,
} from "./env.mjs";

const rootDir = process.cwd();
const { port, host, env } = loadDotEnv(rootDir);
const npxCmd = getNpxCommand();
const gradleCmd = getGradleCommand();

const cssIn = resolve(rootDir, "src/styles/app.css");
const cssOut = resolve(rootDir, "src/commonMain/resources/app.css");

// Initial Tailwind CSS v4 build so resources are ready before webpack starts
const initialCss = spawnSyncCrossPlatform(npxCmd, ["@tailwindcss/cli", "-i", cssIn, "-o", cssOut], {
  stdio: "inherit",
  env,
});

if (initialCss.status !== 0) {
  process.exit(initialCss.status ?? 1);
}

console.log(`[dev] Starting Kilua dev server on http://${host}:${port} (compiling Wasm/JS)...`);

const cssWatcher = spawnCrossPlatform(
  npxCmd,
  ["@tailwindcss/cli", "-i", cssIn, "-o", cssOut, "--watch"],
  {
    stdio: "inherit",
    env,
  },
);

const gradleProcess = spawnCrossPlatform(
  gradleCmd,
  ["wasmJsBrowserDevelopmentRun", "--console=plain"],
  {
    stdio: "inherit",
    env,
  },
);

let shuttingDown = false;
let readyAnnounced = false;

const readyTimer = setInterval(() => {
  if (shuttingDown || readyAnnounced) {
    clearInterval(readyTimer);
    return;
  }
  const req = httpGet(`http://127.0.0.1:${port}/`, (res) => {
    res.resume();
    if (!readyAnnounced && res.statusCode && res.statusCode < 500) {
      readyAnnounced = true;
      clearInterval(readyTimer);
      console.log(`[dev] Ready at http://localhost:${port}`);
    }
  });
  req.on("error", () => {});
  req.setTimeout(1000, () => req.destroy());
}, 1000);

function killTree(child, signal) {
  if (!child?.pid) {
    return;
  }
  if (process.platform === "win32") {
    spawnSync("taskkill", ["/PID", String(child.pid), "/T", "/F"], { stdio: "ignore" });
  } else {
    child.kill(signal);
  }
}

function shutdown(signal) {
  if (shuttingDown) {
    return;
  }
  shuttingDown = true;
  clearInterval(readyTimer);
  killTree(cssWatcher, signal);
  killTree(gradleProcess, signal);
}

process.on("SIGINT", () => shutdown("SIGINT"));
process.on("SIGTERM", () => shutdown("SIGTERM"));

gradleProcess.on("exit", (code) => {
  shuttingDown = true;
  clearInterval(readyTimer);
  killTree(cssWatcher, "SIGTERM");
  process.exit(code ?? 0);
});
