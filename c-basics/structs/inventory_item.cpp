#include <iostream>
#include <string>

struct InventoryItem {
    std::string name;
    int unitPrice;
    int quantity;
};

int inventoryValue(const InventoryItem* item) {
    return item->unitPrice * item->quantity;
}

int main() {
    const InventoryItem item{"Notebook", 12, 3};
    std::cout << item.name << ": " << item.quantity << " x " << item.unitPrice
              << " = " << inventoryValue(&item) << '\n';
}
