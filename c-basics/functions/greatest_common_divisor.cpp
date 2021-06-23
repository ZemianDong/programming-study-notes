#include <iostream>

int greatestCommonDivisor(int a, int b) {
    while (b != 0) {
        int remainder = a % b;
        a = b;
        b = remainder;
    }
    return a;
}

int main() {
    int a = 0;
    int b = 0;
    if (!(std::cin >> a >> b) || a < 0 || b < 0 || (a == 0 && b == 0)) {
        std::cerr << "Enter two non-negative integers, not both zero.\n";
        return 1;
    }

    std::cout << "gcd = " << greatestCommonDivisor(a, b) << '\n';
}
