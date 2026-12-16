# AI Chat · 流式聊天与会话

[English](README.md) | **简体中文**

用 Next.js、React 和 SQLite 练习流式回复、会话历史和登录。

## 从哪里读代码

- [聊天页](web/app/chat/page.tsx)接收[聊天 API](web/app/api/protected/chat/route.ts)的流式回复；[`session.ts`](web/ts/session.ts) 管理客户端会话。
- [登录 API](web/app/api/login/route.ts)设置 Cookie，由 [`middleware.ts`](web/middleware.ts) 验证会话。可以对照[登录失败测试](web/cypress/e2e/login_failure.cy.js)看界面怎样反馈输入错误。

## 本地运行

需要 Node.js、npm 和 SQLite 命令行工具。以下命令从仓库根目录开始，之后所有 npm 命令都在 `java-web/ai-chat/web/` 执行：

```sh
cd java-web/ai-chat/web
npm install
if [ ! -e assets/web.db ]; then
  sqlite3 -bail assets/web.db < db/schema.sql
fi
```

将 `.env.example` 复制为 `.env.local`（已有配置不要覆盖），用 `openssl rand -hex 32` 生成本地 `JWT_SECRET`。执行 `npm run dev`，访问 `http://localhost:3000` 并注册一个一次性账号。新数据库不预置用户、会话或助手。要生成聊天回复，再配置 `OPENAI_API_KEY` 和 `OPENAI_API_BASE`，并选用服务支持的模型。

仅用于本地学习，不要存放真实账号或复用密码。数据库和本地配置不随 Git 提交。

## 验证

- `npm run lint` 检查代码，`npm run build` 构建。
- 开发服务器运行时，用 `npm run cypress:run -- --spec cypress/e2e/login_failure.cy.js` 运行登录失败用例。
- 跑完整套测试前，把一次性账户写进本地 `cypress.env.json`（`TEST_USERNAME`、`TEST_PASSWORD`），再执行 `npm run cypress:run`。该文件不随 Git 提交。
