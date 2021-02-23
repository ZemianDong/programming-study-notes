#include <iostream>

int main() {
    int orderAmount = 0;
    if (!(std::cin >> orderAmount) || orderAmount < 0) {
        std::cerr << "Enter a non-negative order amount.\n";
        return 1;
    }

    int shippingCost = 0;
    if (orderAmount >= 100) {
        shippingCost = 0;
    } else if (orderAmount >= 50) {
        shippingCost = 5;
    } else {
        shippingCost = 10;
    }

    std::cout << "shipping = " << shippingCost << '\n';
}
