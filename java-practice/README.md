# Java Practice by Topic

**English** | [简体中文](README.zh-CN.md)

Each top-level directory covers one Java concept. Exercises such as the bank account and personal organizer appear under the concepts they demonstrate, rather than being grouped by scenario.

| Topic | Example |
| --- | --- |
| [Command-line arguments](command-line-arguments/) | `SumOfArgs` reads `args`, converts text to integers, and adds them. |
| [Date and time](date-and-time/) | `Cal` uses `Calendar` to look up a weekday and print a monthly calendar. Pay attention to month indexing. |
| [Class diagrams](class-diagrams/README.md) | Identify classes, fields, methods, and relationships in the bank account example. |
| [Classes and objects](classes-and-objects/) | Model accounts with classes and distinguish creating an object from updating its balance. |
| [Inheritance](inheritance/) | Extend `MyNaturalNumbers` with `MyInteger`. |
| [Abstract classes and interfaces](abstract-classes-and-interfaces/) | Use `PIMEntity` and `MyDate` to express shared data and behavior in a personal organizer. |
| [Collections](collections/) | See how the course selection example stores a course list and maps courses to reference books. |
| [Exceptions and validation](exceptions-and-validation/) | Follow balance validation and where exceptions are thrown and handled. |
| [File I/O](file-io/) | Compare `BufferedReader` and `BufferedWriter` in the text statistics and personal organizer examples. |
| [Swing and event handling](swing-and-event-handling/) | Compare the components, repainting, and event listeners in the shape drawing and personal organizer examples. |
| [Threads and synchronization](threading-and-synchronization/) | Simulate threads operating on an account and see which operations need synchronization. |

## Run a small example

Use JDK 17. Some examples reuse class names, so compile one example at a time. From the repository root:

```sh
classes=$(mktemp -d)
javac -d "$classes" java-practice/command-line-arguments/SumOfArgs.java
java -cp "$classes" SumOfArgs 1 2 3
```

The expected output is `6`. To compare the three personal organizer examples, follow [abstract classes and interfaces](abstract-classes-and-interfaces/PIMManager.java), [saving and loading text](file-io/personal-organizer/PIMManager.java), and the [Swing interface](swing-and-event-handling/personal-organizer/PIMwithGUI/GUI.java). The Swing version needs a graphical desktop:

```sh
classes=$(mktemp -d)
javac -d "$classes" java-practice/swing-and-event-handling/personal-organizer/PIMwithGUI/*.java
java -cp "$classes" PIMwithGUI.GUI
```

Original materials, when available, are kept in each topic's local `local-notes/` directory and are not committed.
