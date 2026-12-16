# ShopNest · Storefront Workflow Notes

**English** | [简体中文](README.zh-CN.md)

Study how products, carts, and orders fit together by tracing the storefront's original pages and data mappings.

1. **Browse products:** Open a product's detail page from the listing and add it to the cart.
2. **Manage the cart:** Review items, update quantities, or remove items. Selected items proceed to order confirmation.
3. **Confirm the order:** The confirmation page loads the shipping address and submits the order. The order list shows its status. MyBatis maps products, cart items, and orders to separate records.

The archive contains Vue/Layui pages and MyBatis mappings, but no Java backend source, build manifest, or database schema. **It cannot run on its own or verify payments.** The original pages, images, and mappings are kept in the local, untracked `java-web/shopnest/src/` directory.
