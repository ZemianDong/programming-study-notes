# EasyPan · 文件上传与分享

[English](README.md) | **简体中文**

用网盘场景练习前后端分离：Vue 前端把大文件分片上传，Spring Boot 后端接收分片并合并，文件内容和元数据分别存储。

## 从哪里读代码

- **前端**：[`router/index.js`](frontend/src/router/index.js) 是路由入口；[`Uploader.vue`](frontend/src/views/main/Uploader.vue) 计算文件 MD5、分片并显示进度。
- **后端**：[`FileInfoServiceImpl.java`](backend/src/main/java/com/easypan/service/impl/FileInfoServiceImpl.java) 暂存分片，在事务提交后异步合并，并转换需要处理的媒体文件。[`CommonFileController.java`](backend/src/main/java/com/easypan/controller/CommonFileController.java) 复用预览和下载逻辑。

文件保存在本地目录，MySQL 记录元数据，Redis 保存配额缓存和短期下载信息。

## 本地运行

1. 准备 JDK 8、Maven、MySQL、Redis 和 Node.js/npm。媒体处理需要 FFmpeg，邮箱注册需要 SMTP。
2. 用 [`easypan-schema.sql`](backend/easypan-schema.sql) 初始化本地 `easypan` 数据库。脚本只建表，不预置账号或样例数据。
3. 在 [`easypan/backend/`](backend/) 把 [`application.properties.example`](backend/application.properties.example) 复制为 `src/main/resources/application.properties`，已有配置不要覆盖。填写本地数据库配置；使用默认存储目录时，执行 `mkdir -p local-data/temp`。运行 `mvn -Dmaven.test.skip=true spring-boot:run` 启动后端。
4. 在另一个终端进入 [`easypan/frontend/`](frontend/)，执行 `npm ci` 和 `npm run dev`。打开 `http://localhost:8080`，Vite 会把 `/api` 转发给本机 `7090` 端口。生产构建在前端目录执行 `npm run build`。

现存后端测试需要补齐依赖和本地测试数据。这个项目用于本地学习，不建议直接部署到公网。
