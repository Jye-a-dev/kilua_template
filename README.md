# Kilua Template

Mẫu dự án web hiện đại sử dụng **Kilua** (Kotlin Multiplatform cho `wasmJs` & `js`) kết hợp **Compose Runtime**, **Tailwind CSS v4**, và hệ thống kiểm tra chất lượng mã nguồn (TypeScript, ESLint, Prettier, ktlint, Husky, Commitlint).

## Công nghệ sử dụng (Tech Stack)

| Thành phần              | Công nghệ / Thư viện                                     | Phiên bản cài đặt              |
| ----------------------- | -------------------------------------------------------- | ------------------------------ |
| Web Framework           | `dev.kilua:kilua` (Compose Runtime)                      | `0.0.36`                       |
| Ngôn ngữ                | Kotlin Multiplatform (`wasmJs` + `js`)                   | `2.4.20`                       |
| Compose Plugin          | `org.jetbrains.compose`                                  | `1.13.0-alpha01`               |
| Serialization & Async   | `kotlinx-serialization-json` / `kotlinx-coroutines-core` | `1.12.0-RC` / `1.11.0`         |
| Build Tool (JVM/KMP)    | Gradle Wrapper                                           | `9.9.1`                        |
| Kotlin Linter/Formatter | `org.jlleitschuh.gradle.ktlint`                          | `14.2.0`                       |
| Styling                 | `tailwindcss` + `@tailwindcss/cli`                       | `4.3.5`                        |
| Class Utilities & Icons | `clsx` / `tailwind-merge` / `lucide`                     | `2.1.1` / `3.7.3` / `1.87.0`   |
| Validation & TS         | `zod` / `typescript`                                     | `3.25.76` / `5.9.3`            |
| JS/TS Lint & Format     | `eslint` / `prettier` (`prettier-plugin-tailwindcss`)    | `9.39.5` / `3.10.2` (`0.6.14`) |
| Git Hooks               | `husky` / `lint-staged` / `@commitlint/cli`              | `9.1.7` / `15.5.2` / `19.8.1`  |

## Yêu cầu hệ thống

- **JDK**: 21+ (`JAVA_HOME` đã cấu hình)
- **Gradle**: Sử dụng Gradle Wrapper có sẵn (`./gradlew` hoặc `gradlew.bat`)
- **Node.js**: `22` (xem `.nvmrc`) và `npm`

## Khởi chạy nhanh (Quick Start)

```bash
# 1. Tạo file .env từ mẫu
cp .env.example .env

# 2. Cài đặt dependencies Node.js
npm install

# 3. Chạy dev server tại http://localhost:5000
npm run dev
```

Trên Windows PowerShell, ưu tiên dùng `npm.cmd` (ví dụ: `npm.cmd run dev`).

## Biến môi trường (`.env`)

| Biến                | Mặc định                    | Mô tả                                                                        |
| ------------------- | --------------------------- | ---------------------------------------------------------------------------- |
| `PORT`              | `5000`                      | Cổng chạy dev/preview server (ưu tiên: `process.env.PORT` > `.env` > `5000`) |
| `VITE_APP_URL`      | `http://localhost:5000`     | URL công khai của ứng dụng frontend                                          |
| `VITE_API_BASE_URL` | `http://localhost:8000/api` | Base URL của Backend API                                                     |

## Cấu trúc thư mục

```text
kilua_template/
├── .github/
│   └── pull_request_template.md
├── .husky/
│   ├── commit-msg
│   └── pre-commit
├── .vscode/
│   ├── extensions.json
│   └── settings.json
├── gradle/
│   ├── libs.versions.toml
│   └── wrapper/
├── scripts/
│   ├── build.mjs
│   ├── dev.mjs
│   ├── env.mjs
│   └── preview.mjs
├── src/
│   ├── commonMain/
│   │   ├── kotlin/com/example/app/
│   │   │   ├── components/ui/
│   │   │   ├── config/
│   │   │   ├── features/example/
│   │   │   │   ├── api/
│   │   │   │   ├── components/
│   │   │   │   ├── schemas/
│   │   │   │   ├── services/
│   │   │   │   └── types/
│   │   │   ├── pages/
│   │   │   └── Main.kt
│   │   └── resources/
│   │       └── index.html
│   ├── config/env.ts
│   ├── styles/app.css
│   └── utils/
│       ├── cn.ts
│       └── icons.ts
├── webpack.config.d/webpack.js
├── AGENTS.md
├── CLAUDE.md
├── build.gradle.kts
├── eslint.config.mjs
├── package.json
├── settings.gradle.kts
└── tsconfig.json
```

## Các lệnh `npm` (Scripts)

| Lệnh                 | Chức năng                                                                                   |
| -------------------- | ------------------------------------------------------------------------------------------- |
| `npm run dev`        | Biên dịch Tailwind CSS v4 (watch) và chạy `wasmJsBrowserDevelopmentRun` trên `0.0.0.0:PORT` |
| `npm run build`      | Biên dịch Tailwind CSS v4 (`--minify`) và build production (`wasmJsBrowserDistribution`)    |
| `npm run preview`    | Phục vụ bản build production (`build/dist/wasmJs/productionExecutable`)                     |
| `npm run type-check` | Kiểm tra kiểu TypeScript (`tsc --noEmit`)                                                   |
| `npm run lint`       | Chạy ESLint (`lint:js`) và ktlint (`lint:kt`)                                               |
| `npm run format`     | Định dạng mã nguồn với Prettier (`format:js`) và ktlintFormat (`format:kt`)                 |

## Quy ước Commit (Conventional Commits)

Dự án sử dụng `@commitlint/config-conventional` qua Husky `commit-msg`:

- `feat: ...` — Thêm tính năng mới
- `fix: ...` — Sửa lỗi
- `refactor: ...` — Tái cấu trúc mã nguồn
- `docs: ...` — Cập nhật tài liệu
- `chore: ...` — Cấu hình, build, dependencies
