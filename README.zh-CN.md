# ZemianDong 的编程学习记录

[English](README.md) | **简体中文**

这里记录我练过的编程问题：怎样用程序表达数据和流程，怎样把命令行程序做成界面，以及浏览器如何与后端交换数据。每个目录都可以单独阅读，不需要从仓库根目录统一构建。

| 目录 | 在学什么 | 从哪里开始 |
| --- | --- | --- |
| [`c-basics/`](c-basics/README.zh-CN.md) | 分支、循环、数组、函数、指针和结构体 | 每个知识点有一个可独立编译的 C++ 示例 |
| [`java-practice/`](java-practice/README.zh-CN.md) | 命令行参数、类与对象、集合、异常、文件读写、Swing 和多线程 | [命令行求和](java-practice/command-line-arguments/SumOfArgs.java)，或从 [Java 知识点索引](java-practice/README.zh-CN.md)挑一个主题 |
| [`shopnest/`](shopnest/README.zh-CN.md) | 理解商品、购物车和订单之间的数据流 | 电商流程笔记；原始资源只在本地保留 |
| [`easypan/`](easypan/README.zh-CN.md) | 理解大文件怎样分片上传，以及文件与元数据怎样分开存储 | [前端上传组件](easypan/frontend/src/views/main/Uploader.vue)和[后端文件服务](easypan/backend/src/main/java/com/easypan/service/impl/FileInfoServiceImpl.java) |
| [`ai-chat/`](ai-chat/README.zh-CN.md) | 理解流式回复、会话历史和登录测试 | [聊天页面](ai-chat/web/app/chat/page.tsx)和[流式 API](ai-chat/web/app/api/protected/chat/route.ts) |

如果只想先跑一个短例子，可以从 [Java 命令行求和](java-practice/README.zh-CN.md#先跑一个小程序) 开始。EasyPan 和 AI 聊天各有自己的本地启动说明。

## 学习路线

路线按 C 基础、Java、Python、Web 开发的顺序安排。仓库已有 C、Java 和 Web 示例，Python 留待补充。数据结构、数据库和操作系统可以穿插在用到这些知识的练习里。这里记录的是学习顺序，不是每份练习的完成日期。

源码和学习笔记是这个仓库的主体。本地原始资料放在 `local-notes/`，不随 Git 提交；数据库、运行配置和生成产物也不进公开版。
