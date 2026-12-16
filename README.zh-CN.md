# ZemianDong 的编程学习记录

[English](README.md) | **简体中文**

这里记录我练过的编程问题：怎样用程序表达数据和流程，怎样把命令行程序做成界面，以及浏览器如何与后端交换数据。每个目录都可以单独阅读，不需要从仓库根目录统一构建。

| 目录 | 在学什么 | 从哪里开始 |
| --- | --- | --- |
| [`c-basics/`](c-basics/README.zh-CN.md) | 分支、循环、数组、函数、指针和结构体 | 每个知识点有一个可独立编译的 C++ 示例 |
| [`java-practice/`](java-practice/README.zh-CN.md) | 命令行参数、类与对象、集合、异常、文件读写、Swing 和多线程 | [命令行求和](java-practice/command-line-arguments/SumOfArgs.java)，或从 [Java 知识点索引](java-practice/README.zh-CN.md)挑一个主题 |
| [`java-web/`](java-web/README.zh-CN.md) | 文件分片上传和流式聊天 | [Java Web 项目索引](java-web/README.zh-CN.md) |

如果只想先跑一个短例子，可以从 [Java 命令行求和](java-practice/README.zh-CN.md#先跑一个小程序) 开始。

## 从易到难的学习路线

这是我作为一名中学生的编程学习记录。从写出第一个能跑的小程序，到理解浏览器怎样和服务器配合，我把每个阶段的代码和笔记都放在这里，回过头还能看到自己是怎么一步步学过来的。

1. **先把小程序写明白。** 从 [C/C++ 基础](c-basics/README.zh-CN.md) 的分支、循环和数组开始，再练习用函数拆分问题，用指针和结构体处理数据。
2. **让程序管理数据，并能保存下来。** 在 [Java 练习](java-practice/README.zh-CN.md) 里，从命令行求和做到个人信息管理，逐步加上类与对象、文件读写和 Swing 界面。
3. **让浏览器和服务器一起工作。** 在 [Java Web 项目](java-web/README.zh-CN.md) 里，用 EasyPan 理解大文件怎样分片上传，用 AI Chat 理解回复怎样边生成边显示。

这三个阶段按练习难度排列。Python 练习计划补充，数据结构、数据库和操作系统会结合用到它们的项目继续学。

源码和学习笔记是这个仓库的主体。本地原始资料放在 `local-notes/`，不随 Git 提交；数据库、运行配置和生成产物也不进公开版。
