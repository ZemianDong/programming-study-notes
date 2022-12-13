# Java 知识点练习

[English](README.md) | **简体中文**

每个一级目录是一个知识点，里面放对应的示例。银行账户和个人信息管理是练习场景，同一场景的不同版本按它们演示的知识点存放，不再单独作为分类。

| 知识点 | 示例 |
| --- | --- |
| [命令行参数](command-line-arguments/) | `SumOfArgs`：读取 `args`，把文本转换成整数并求和。 |
| [日期与时间](date-and-time/) | `Cal`：用 `Calendar` 查询星期、打印月历，注意月份索引。 |
| [类图](class-diagrams/README.zh-CN.md) | 从银行账户示例辨认类、字段、方法和类之间的关系。 |
| [类与对象](classes-and-objects/) | 用类表达账户，观察创建对象和更新余额的区别。 |
| [继承](inheritance/) | 从 `MyNaturalNumbers` 扩展出 `MyInteger`。 |
| [抽象类与接口](abstract-classes-and-interfaces/) | 用 `PIMEntity` 和 `MyDate` 表达个人信息管理中的共同数据和行为。 |
| [集合](collections/) | 在选课示例中观察课程列表和课程到参考书的映射。 |
| [异常处理与校验](exceptions-and-validation/) | 用银行账户示例对照余额校验、异常抛出和处理。 |
| [文件读写](file-io/) | 对照文本统计和个人信息管理示例中的 `BufferedReader`、`BufferedWriter`。 |
| [Swing 与事件处理](swing-and-event-handling/) | 对照图形绘制和个人信息管理界面，观察组件、重绘和事件监听。 |
| [线程与同步](threading-and-synchronization/) | 模拟多个线程操作账户，观察哪些操作需要同步。 |

## 先跑一个小程序

建议使用 JDK 17。不同示例可能有同名类，请一次只编译一个示例。从仓库根目录执行：

```sh
classes=$(mktemp -d)
javac -d "$classes" java-practice/command-line-arguments/SumOfArgs.java
java -cp "$classes" SumOfArgs 1 2 3
```

输出应为 `6`。要对照个人信息管理的三个版本，可以依次看[抽象类与接口](abstract-classes-and-interfaces/PIMManager.java)、[文本保存和载入](file-io/personal-organizer/PIMManager.java)和 [Swing 界面](swing-and-event-handling/personal-organizer/PIMwithGUI/GUI.java)。桌面版需要图形环境：

```sh
classes=$(mktemp -d)
javac -d "$classes" java-practice/swing-and-event-handling/personal-organizer/PIMwithGUI/*.java
java -cp "$classes" PIMwithGUI.GUI
```

有原始资料的知识点，在自己的 `local-notes/` 下保留本地副本，不随 Git 提交。
