import { z } from "zod";

export const envSchema = z.object({
  PORT: z.coerce.number().int().min(1).max(65535).default(5000),
  VITE_APP_URL: z.string().url().default("http://localhost:5000"),
  VITE_API_BASE_URL: z.string().url().default("http://localhost:8000/api"),
});

export type AppEnv = z.infer<typeof envSchema>;

export function parseEnv(raw: Record<string, string | undefined>): AppEnv {
  return envSchema.parse(raw);
}
