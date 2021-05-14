#include <iostream>

int main() {
    const int values[] = {7, 3, 9, 1, 5};
    int smallest = values[0];
    int largest = values[0];

    for (int value : values) {
        if (value < smallest) {
            smallest = value;
        }
        if (value > largest) {
            largest = value;
        }
    }

    std::cout << "min = " << smallest << ", max = " << largest << '\n';
}
