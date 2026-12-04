import { resolve } from "node:path";
import { getGradleCommand, getNpxCommand, loadDotEnv, spawnSyncCrossPlatform } from "./env.mjs";

const rootDir = process.cwd();
const { env } = loadDotEnv(rootDir);
const npxCmd = getNpxCommand();
const gradleCmd = getGradleCommand();

const cssIn = resolve(rootDir, "src/styles/app.css");
const cssOut = resolve(rootDir, "src/commonMain/resources/app.css");

console.log("[build] Compiling Tailwind CSS v4...");
const cssResult = spawnSyncCrossPlatform(
  npxCmd,
  ["@tailwindcss/cli", "-i", cssIn, "-o", cssOut, "--minify"],
  {
    stdio: "inherit",
    env,
  },
);

if (cssResult.status !== 0) {
  process.exit(cssResult.status ?? 1);
}

console.log("[build] Building Kilua Wasm/JS production distribution...");
const gradleResult = spawnSyncCrossPlatform(
  gradleCmd,
  ["wasmJsBrowserDistribution", "--console=plain"],
  {
    stdio: "inherit",
    env,
  },
);

process.exit(gradleResult.status ?? 0);
