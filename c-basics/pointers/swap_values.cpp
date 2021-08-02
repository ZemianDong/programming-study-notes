#include <iostream>

void swapValues(int* left, int* right) {
    int saved = *left;
    *left = *right;
    *right = saved;
}

int main() {
    int a = 3;
    int b = 8;
    std::cout << "before: " << a << ' ' << b << '\n';
    swapValues(&a, &b);
    std::cout << "after: " << a << ' ' << b << '\n';
}
