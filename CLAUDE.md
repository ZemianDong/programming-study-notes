# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project layout

This is ZemianDong's programming-learning archive, not a monorepo with a shared build. Run commands from the relevant project directory. `shopnest/README.md` documents a separate legacy storefront. Its original pages, MyBatis mappings, and uploads live in the ignored local `shopnest/src/main/resources/` tree; there is no backend source or build manifest. Keep the internal resource paths intact when moving the archive.

Name learning directories and files after the concept or problem they cover, rather than course chapter numbers.

Keep each public README in English (`README.md`, the default) and Simplified Chinese (`README.zh-CN.md`), with reciprocal language links below the title. Link to the same language when navigating between project READMEs. Update both versions when changing instructions or links.

`c-basics/` and `java-practice/` have one top-level directory per concept. Group separate demos of the same concept inside its directory; keep original materials in its ignored `local-notes/`.

- The C++17 examples each have their own `main`. For a build command, see `c-basics/README.md`.
- Use JDK 17 and compile one Java example at a time because examples reuse class names such as `PIMManager` and `Test3`. From `java-practice/command-line-arguments/`, run `javac SumOfArgs.java && java SumOfArgs 1 2 3`. The Swing organizer is packaged: from `java-practice/swing-and-event-handling/personal-organizer/`, run `javac PIMwithGUI/*.java && java -cp . PIMwithGUI.GUI`.

## EasyPan cloud drive

Under `easypan/`, `backend/` is the Spring Boot Maven project and `frontend/` is the Vue application.

**Backend (Maven; targets Java 8)**

- Package: `mvn -Dmaven.test.skip=true package`. Run locally: `mvn -Dmaven.test.skip=true spring-boot:run`. Use `maven.test.skip` to skip test compilation as well as execution.
- Start with `application.properties.example` in the backend directory; copy it to the ignored `src/main/resources/application.properties` if no local config exists. Set local MySQL, Redis, and a writable `project.folder` with a `temp/` subdirectory. Initialize an empty `easypan` database with `easypan-schema.sql`; the original, ignored `easypan.sql` is a local export that drops tables and contains data. Put `ffmpeg` on `PATH` for media processing; SMTP is needed for email verification.
- Tests are not runnable as checked in: `UserInfoServiceTest` needs database fixtures and Spring Boot test/JUnit and Lombok dependencies missing from the POM. Its email lookup test also asserts null before dereferencing the result. After restoring the dependencies and fixtures, diagnose the suite with `mvn -DskipTests=false test` or run just the ID lookup with `mvn -DskipTests=false '-Dtest=UserInfoServiceTest#testGetUserInfoByUserId' test`. No lint task is configured.

**Frontend (Vue 3, Vite, Element Plus)**

- Install with `npm ci`; use `npm run dev` for hot reload, `npm run build` to generate `dist/`, and `npm run preview` to preview the build. There are no lint or test scripts.
- `vite.config.js` proxies `/api` from the dev server on port `8080` to Spring Boot on port `7090`, where `/api` is the servlet context path. `src/utils/Request.js` wraps Axios, handles the backend response envelope and routes expired sessions to login.

**How the halves fit together**

- The Vue router separates the signed-in drive (files, owner shares, recycle bin, admin) from public share views. In the backend's `com.easypan` package, `GlobalOperationAspect` handles session/role checks and parameter validation for annotated controller methods. `CommonFileController` shares preview and download logic across drive, admin, and public share controllers.
- Follow uploads from `src/views/main/Uploader.vue` (MD5 and chunking) through `FileInfoController` to `FileInfoServiceImpl` (temporary chunks, asynchronous assembly and media conversion after the database commit). File bytes are stored under `project.folder`; metadata is persisted in MySQL through `mappers/` interfaces and `src/main/resources/com/easypan/mappers/` XML. `RedisComponent` tracks upload size, quota cache, download codes, and system settings.
- `easypan/README.md` gives the public setup. If present locally, `easypan/local-notes/` contains older project material; use the POM, `package.json`, and source for the actual stack.

## AI Chat

Run Node/npm commands in `ai-chat/web/`. This is a Next.js App Router app using React and TypeScript.

- Install: `npm install`. Develop: `npm run dev`. Build and serve: `npm run build` then `npm start`. Lint: `npm run lint`.
- With the app running at `http://localhost:3000`, run all login end-to-end specs with `npm run cypress:run`, or one spec with `npm run cypress:run -- --spec cypress/e2e/login_failure.cy.js`. `npm run cypress:open` opens the interactive runner. For the success spec, register a disposable local account and supply `TEST_USERNAME` and `TEST_PASSWORD` in the ignored `cypress.env.json`. There is no `npm test` script.
- The login handler in `app/api/login/route.ts` sets a JWT cookie verified by `middleware.ts`; both require `JWT_SECRET` from the local environment. Server helpers use the writable app-relative SQLite database `assets/web.db`. For a clean checkout, initialize it with `sqlite3 -bail assets/web.db < db/schema.sql` and copy `.env.example` to `.env.local`. The schema does not seed users or agents. Chat generation uses `OPENAI_API_KEY` and `OPENAI_API_BASE`.
- `app/chat/page.tsx` manages client sessions with `ts/session.ts`, streams replies from `app/api/protected/chat/route.ts`, and persists conversations through the history API. The home, profile, and admin pages use server helpers for agent listings, favorites/history, and usage respectively; the chat route records the usage shown in admin.
- `ai-chat/README.md` gives the app setup. Historical Docker publishing workflows and the original database are excluded from the public snapshot.
