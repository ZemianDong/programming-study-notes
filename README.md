# ZemianDong's Programming Study Notes

**English** | [简体中文](README.zh-CN.md)

These are my notes and examples from learning to program: how to represent data and workflows, turn command-line tools into desktop apps, and connect a browser to a backend. Each directory can be explored on its own; there is no repository-wide build.

| Directory | What I'm learning | Where to start |
| --- | --- | --- |
| [`c-basics/`](c-basics/README.md) | Conditionals, loops, arrays, functions, pointers, and structs | One standalone C++ example per topic |
| [`java-practice/`](java-practice/README.md) | Command-line arguments, classes and objects, collections, exceptions, file I/O, Swing, and threads | [Sum command-line arguments](java-practice/command-line-arguments/SumOfArgs.java), or browse the [Java topic index](java-practice/README.md) |
| [`shopnest/`](shopnest/README.md) | How data moves between products, shopping carts, and orders | Notes on the storefront workflow; original assets are kept locally |
| [`easypan/`](easypan/README.md) | How to upload large files in chunks and store file contents separately from metadata | The [upload component](easypan/frontend/src/views/main/Uploader.vue) and [backend file service](easypan/backend/src/main/java/com/easypan/service/impl/FileInfoServiceImpl.java) |
| [`ai-chat/`](ai-chat/README.md) | Streaming replies, conversation history, and login tests | The [chat page](ai-chat/web/app/chat/page.tsx) and [streaming API](ai-chat/web/app/api/protected/chat/route.ts) |

For a quick example, [run the Java command-line sum](java-practice/README.md#run-a-small-example). EasyPan and AI Chat have their own local setup instructions.

## Learning path

The intended order is C fundamentals, Java, Python, then web development. C, Java, and web examples are already in this archive; Python is a planned addition. Data structures, databases, and operating systems can be studied alongside the exercises that use them. This is a study sequence, not a record of when each exercise was completed.

This repository contains source code and study notes. Original materials in `local-notes/`, as well as databases, runtime settings, and build output, are kept out of the public repository.
