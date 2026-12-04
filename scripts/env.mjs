import { spawn, spawnSync } from "node:child_process";
import { existsSync, readFileSync } from "node:fs";
import { resolve } from "node:path";

const DEFAULT_PORT = 5000;
const DEFAULT_HOST = "0.0.0.0";

export function loadDotEnv(rootDir = process.cwd()) {
  const envPath = resolve(rootDir, ".env");
  const parsed = {};

  if (existsSync(envPath)) {
    const content = readFileSync(envPath, "utf8");
    for (const rawLine of content.split(/\r?\n/)) {
      const line = rawLine.trim();
      if (!line || line.startsWith("#")) {
        continue;
      }
      const eqIndex = line.indexOf("=");
      if (eqIndex <= 0) {
        continue;
      }
      const key = line.slice(0, eqIndex).trim();
      let value = line.slice(eqIndex + 1).trim();
      if (
        (value.startsWith('"') && value.endsWith('"')) ||
        (value.startsWith("'") && value.endsWith("'"))
      ) {
        value = value.slice(1, -1);
      }
      parsed[key] = value;
    }
  }

  // Priority: process.env.PORT > .env > 5000
  const rawPort = process.env.PORT || parsed.PORT || String(DEFAULT_PORT);
  const portNum = Number(rawPort);
  const port =
    Number.isInteger(portNum) && portNum >= 1 && portNum <= 65535 ? portNum : DEFAULT_PORT;

  const env = {
    ...parsed,
    ...process.env,
    PORT: String(port),
    HOST: DEFAULT_HOST,
  };

  return { port, host: DEFAULT_HOST, env };
}

export function getGradleCommand() {
  return process.platform === "win32" ? "gradlew.bat" : "./gradlew";
}

export function getNpxCommand() {
  return process.platform === "win32" ? "npx.cmd" : "npx";
}

function buildCommandInvocation(command, args) {
  if (process.platform === "win32" && /\.(cmd|bat)$/i.test(command)) {
    return {
      file: process.env.ComSpec || "cmd.exe",
      args: ["/d", "/s", "/c", command, ...args],
    };
  }
  return { file: command, args };
}

export function spawnCrossPlatform(command, args, options = {}) {
  const invocation = buildCommandInvocation(command, args);
  return spawn(invocation.file, invocation.args, {
    ...options,
    shell: false,
  });
}

export function spawnSyncCrossPlatform(command, args, options = {}) {
  const invocation = buildCommandInvocation(command, args);
  return spawnSync(invocation.file, invocation.args, {
    ...options,
    shell: false,
  });
}
