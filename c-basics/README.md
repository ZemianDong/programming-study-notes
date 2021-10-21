# C Fundamentals · C++ Examples

**English** | [简体中文](README.zh-CN.md)

Each topic has a standalone `.cpp` program. The examples use C++17 input and output to practice concepts shared by C and C++: control flow, data organization, and pointers.

| Topic | Example | What to look for |
| --- | --- | --- |
| Conditionals | [Calculate shipping cost from an order total](conditionals/shipping_cost.cpp) | Compare which branch runs for `49`, `50`, and `100`. |
| Loops | [Sum the integers from 1 to n](loops/sum_to_n.cpp) | Input `5` gives `15`; input `0` skips the loop body. |
| Arrays | [Find the minimum and maximum](arrays/min_max.cpp) | Initialize with the first element, then update the result as you traverse the array. |
| Functions | [Calculate the greatest common divisor](functions/greatest_common_divisor.cpp) | Keep calculation separate from input and output. Input `48 18` gives `6`. |
| Pointers | [Swap two values through pointers](pointers/swap_values.cpp) | Pass addresses with `&`, then read and write the values at those addresses with `*`. |
| Structs | [Calculate the stock value of one item](structs/inventory_item.cpp) | Model an item with `struct` and compare `.` and `->` for member access. |

## Build and run

From the repository root, compile the conditionals example:

```sh
bin=$(mktemp -d)
c++ -std=c++17 -Wall -Wextra -Wpedantic c-basics/conditionals/shipping_cost.cpp -o "$bin/shipping_cost"
printf '50\n' | "$bin/shipping_cost"
```

The output is `shipping = 5`. Each file has its own `main()`, so compile one at a time. The arrays, pointers, and structs examples do not require input.

Each top-level directory contains the source for one topic. Original materials are in the topic's local, untracked `local-notes/` directory.
