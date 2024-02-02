# EasyPan · File Uploads and Sharing

**English** | [简体中文](README.zh-CN.md)

A cloud drive for learning how a frontend and backend work together. Vue uploads large files in chunks, Spring Boot receives and merges the chunks, and the system stores file contents separately from metadata.

## Where to start reading

- **Frontend:** [`router/index.js`](frontend/src/router/index.js) defines the routes. [`Uploader.vue`](frontend/src/views/main/Uploader.vue) computes the file's MD5 hash, splits it into chunks, and displays upload progress.
- **Backend:** [`FileInfoServiceImpl.java`](backend/src/main/java/com/easypan/service/impl/FileInfoServiceImpl.java) stages chunks, merges them asynchronously after the transaction commits, and converts media when needed. [`CommonFileController.java`](backend/src/main/java/com/easypan/controller/CommonFileController.java) shares preview and download logic.

Files are stored on disk. MySQL holds metadata, while Redis caches quotas and stores short-lived download information.

## Run locally

1. Install JDK 8, Maven, MySQL, Redis, Node.js, and npm. Media processing needs FFmpeg; email registration needs SMTP.
2. Initialize a local `easypan` database with [`easypan-schema.sql`](backend/easypan-schema.sql). The script creates tables without seeding accounts or sample data.
3. In [`easypan/backend/`](backend/), copy [`application.properties.example`](backend/application.properties.example) to `src/main/resources/application.properties` without overwriting an existing configuration. Enter your local database settings. If using the default storage directory, run `mkdir -p local-data/temp`. Start the backend with `mvn -Dmaven.test.skip=true spring-boot:run`.
4. In a separate terminal, go to [`easypan/frontend/`](frontend/) and run `npm ci`, then `npm run dev`. Open `http://localhost:8080`. Vite proxies `/api` to the backend on port `7090`. Run `npm run build` from the frontend directory for a production build.

The existing backend tests need additional dependencies and local fixtures. This project is for local learning, not direct deployment to the public internet.
