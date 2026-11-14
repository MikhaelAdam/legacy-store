package com.binus.legacystore.helpers;

import com.binus.legacystore.entities.*;

import java.util.List;

public class ShippingCalculator {
    public double calculateShippingForOrder( Order order, List<Product> productCatalog) {
        double totalWeight = 0;
        for (OrderItem item : order.getItems()) {
            for (Product p : productCatalog) {
                if (p.getProductId() == item.productId) {
                    totalWeight += p.getWeight() * item.quantity;
                    break;
                }
            }
        }
        return order.getShippingMethod().weightCost(totalWeight);
    }

    public double calculateShippingDetailed(Shipping shipping, double weight) {
        double base = shipping.weightCost(weight);

        if (!"Indonesia".equalsIgnoreCase(shipping.getDestCountry())) {
            base = base * 3;
        }

        if (shipping.getOriginCity() != null && shipping.getOriginCity().equalsIgnoreCase(shipping.getDestCity())) {
            base = base * 0.8;
        }

        if (shipping.isExpedited()) {
            base = base * 1.5;
        }

        if (shipping.isInsurance()) {
            base = base + (shipping.getDeclaredValue() * 0.01);
        }

        return base;
    }

}
