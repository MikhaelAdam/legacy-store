package com.binus.legacystore.helpers;

import com.binus.legacystore.entities.*;

public class ShippingCalculator {

    public double calculateShipping(Shipping shipping, double totalWeight) {
        return shipping.weightCost(totalWeight);
    }

    public double calculateShippingForOrder(Order order, java.util.List<Product> productCatalog) {
        double totalWeight = 0;
        for (OrderItem item : order.items) {
            for (Product p : productCatalog) {
                if (p.getProductId() == item.productId) {
                    totalWeight += p.getWeight() * item.quantity;
                    break;
                }
            }
        }
        return calculateShipping(order.shippingMethod, totalWeight);
    }

    public double calculateShippingDetailed(Shipping shipping, double weight,
                                            String originCity, String destCity,
                                            String destCountry, boolean expedited,
                                            boolean insurance, double declaredValue) {
        double base = calculateShipping(shipping, weight);

        if (!"Indonesia".equalsIgnoreCase(destCountry)) {
            base = base * 3;
        }

        if (originCity != null && originCity.equalsIgnoreCase(destCity)) {
            base = base * 0.8;
        }

        if (expedited) {
            base = base * 1.5;
        }

        if (insurance) {
            base = base + (declaredValue * 0.01);
        }

        return base;
    }

}
