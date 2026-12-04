# Kilua Template — AI Agent Rules

## Stack & Version Baseline

- Use **Kilua** (`dev.kilua:kilua`) with **Compose Runtime** (`@Composable`), targeting `wasmJs` and `js` via Kotlin Multiplatform.
- Manage all Gradle plugins and dependencies in `gradle/libs.versions.toml`; never hardcode versions in `build.gradle.kts`.
- Use **Tailwind CSS v4** (`@import "tailwindcss";` in `src/styles/app.css`). Never create `tailwind.config.js` or use Tailwind v3 `@tailwind` directives.

## Modern Kilua & Compose Syntax (Mandatory)

- Entry point (`Main.kt`) must remain thin: extend `dev.kilua.Application`, call `root("root") { HomePage() }`, and launch via `startApplication(::App)`.
- Build UI with `@Composable fun IComponent.MyComponent(...)` extensions and Kilua HTML composables (`div`, `button`, `text`, `checkBox`, `ul`, `li`).
- Manage reactive state with `kotlinx.coroutines.flow.StateFlow` + `collectAsState()` or Compose `remember { mutableStateOf(...) }`.
- Use `kotlinx.serialization` (`@Serializable`) for all DTOs, models, and schemas.
- **Ban legacy syntax**: Do NOT use KVision `Container`/`Root`/`vPanel`, legacy DOM `document.createElement`, `kotlinx.html` DSL, or `GlobalScope.launch`.

## Architecture & Directory Conventions

- Keep features modular under `src/commonMain/kotlin/com/example/app/features/<feature>/` with `api/`, `components/`, `schemas/`, `services/`, `types/`.
- Place reusable UI primitives in `components/ui/`, pages in `pages/`, and static config in `config/`.
- Place TypeScript utilities (`src/utils/cn.ts`, `src/config/env.ts`) under `src/` using strict TypeScript (`@/*` path alias, no `baseUrl`).

## Quality, Env & Commands

- Always run `npm.cmd` / `npx.cmd` on Windows PowerShell. Never commit `.env`; keep `.env.example` in sync.
- Before finishing any task, verify `npm.cmd run type-check`, `npm.cmd run lint`, and `npm.cmd run build` pass with zero errors.
