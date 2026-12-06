package com.binus.legacystore.params;

import com.binus.legacystore.EmailService;
import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Cart;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.OrderItem;
import com.binus.legacystore.entities.Product;
import com.binus.legacystore.managers.CustomerManager;
import com.binus.legacystore.managers.InventoryManager;
import com.binus.legacystore.managers.LoyaltyPointsManager;
import com.binus.legacystore.managers.OrderManager;

import java.util.Map;

public record OrderResult(double subtotal, double totalWeight) {

    private static final Logger logger = new Logger("[ORDER]");
    private static volatile OrderManager instance;
    private static final InventoryManager inventory = InventoryManager.getInstance();

    public static OrderResult getOrderResult(Cart cart, Order order) {
        double subtotal = 0;
        double totalWeight = 0;

        for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
            int productId = entry.getKey().getProductId();
            int quantity = entry.getValue();

            Product product = null;
            for (Product p : inventory.getAllProducts()) {
                if (p.getProductId() == productId) {
                    product = p;
                    break;
                }
            }
            if (product == null) {
                logger.log("Product not found: " + productId);
                continue;
            }
            if (!product.isAvailable()) {
                logger.log("Product not available: " + product.getName());
                continue;
            }
            if (product.getStockQuantity() < quantity) {
                logger.log("Insufficient stock for: " + product.getName());
                continue;
            }

            OrderItem item = new OrderItem();
            item.productId = productId;
            item.productName = product.getName();
            item.quantity = quantity;
            item.unitPrice = product.getPrice();
            item.subtotal = product.getPrice() * quantity;
            order.addItem(item);

            subtotal += item.subtotal;
            totalWeight += product.getWeight() * quantity;

            product.setStockQuantity(product.getStockQuantity() - quantity);
        }
        return new OrderResult(subtotal, totalWeight);
    }
}
