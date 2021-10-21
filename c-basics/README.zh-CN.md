# C 基础 · C++ 小练习

[English](README.md) | **简体中文**

每个知识点都有一个独立的 `.cpp` 程序。示例用 C++17 的输入输出，练习的重点是 C 和 C++ 共通的控制流、数据组织和指针。

| 知识点 | 示例 | 可以观察什么 |
| --- | --- | --- |
| 分支 | [按订单金额计算运费](conditionals/shipping_cost.cpp) | 比较输入 `49`、`50`、`100` 时的分支结果 |
| 循环 | [累加 1 到 n](loops/sum_to_n.cpp) | 输入 `5` 得到 `15`；输入 `0` 时循环体不执行 |
| 数组 | [寻找最小值和最大值](arrays/min_max.cpp) | 用首元素初始化，再遍历数组更新结果 |
| 函数 | [计算最大公约数](functions/greatest_common_divisor.cpp) | 把计算从输入输出中分离；输入 `48 18` 得到 `6` |
| 指针 | [通过指针交换两个值](pointers/swap_values.cpp) | 用 `&` 传地址，用 `*` 读写该地址的值 |
| 结构体 | [计算单种商品的库存金额](structs/inventory_item.cpp) | 用 `struct` 表达商品；比较 `.` 和 `->` 两种成员访问方式 |

## 编译运行

从仓库根目录执行，例如编译分支示例：

```sh
bin=$(mktemp -d)
c++ -std=c++17 -Wall -Wextra -Wpedantic c-basics/conditionals/shipping_cost.cpp -o "$bin/shipping_cost"
printf '50\n' | "$bin/shipping_cost"
```

输出 `shipping = 5`。每个文件都有自己的 `main()`，一次编译一个文件即可。数组、指针和结构体示例不需要输入。

每个一级目录对应一个知识点，示例源码放在该目录下；原始资料放在同一目录的 `local-notes/`，不随 Git 提交。
