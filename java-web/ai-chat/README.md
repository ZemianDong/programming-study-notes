# AI Chat · Streaming and Sessions

**English** | [简体中文](README.zh-CN.md)

Practice streaming replies, conversation history, and login with Next.js, React, and SQLite.

## Where to start reading

- The [chat page](web/app/chat/page.tsx) receives streaming replies from the [chat API](web/app/api/protected/chat/route.ts). [`session.ts`](web/ts/session.ts) manages client-side sessions.
- The [login API](web/app/api/login/route.ts) sets a cookie, and [`middleware.ts`](web/middleware.ts) validates the session. The [failed-login tests](web/cypress/e2e/login_failure.cy.js) show how the interface responds to invalid input.

## Run locally

You need Node.js, npm, and the SQLite command-line tool. Start at the repository root, then run all npm commands inside `java-web/ai-chat/web/`:

```sh
cd java-web/ai-chat/web
npm install
if [ ! -e assets/web.db ]; then
  sqlite3 -bail assets/web.db < db/schema.sql
fi
```

Copy `.env.example` to `.env.local` without overwriting an existing configuration. Generate a local `JWT_SECRET` with `openssl rand -hex 32`. Run `npm run dev`, open `http://localhost:3000`, and register a disposable account. A new database has no users, conversations, or assistants. To generate replies, configure `OPENAI_API_KEY` and `OPENAI_API_BASE`, then select a model your provider supports.

This is for local learning only. Do not use real accounts or reused passwords. The database and local settings are not committed.

## Verify locally

- Run `npm run lint` to check the code or `npm run build` to build it.
- With the development server running, use `npm run cypress:run -- --spec cypress/e2e/login_failure.cy.js` to run the failed-login cases.
- For the full suite, enter your disposable account in the untracked `cypress.env.json` file (`TEST_USERNAME` and `TEST_PASSWORD`), then run `npm run cypress:run`.
