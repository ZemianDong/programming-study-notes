#include <iostream>

int main() {
    int n = 0;
    if (!(std::cin >> n) || n < 0 || n > 1000000) {
        std::cerr << "Enter an integer from 0 to 1000000.\n";
        return 1;
    }

    long long total = 0;
    for (int i = 1; i <= n; ++i) {
        total += i;
    }

    std::cout << "sum = " << total << '\n';
}
