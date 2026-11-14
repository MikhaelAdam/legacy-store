package com.binus.legacystore.entities.shipping;

import com.binus.legacystore.entities.Shipping;

public class OvernightShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        double cost = totalWeight * 20000;
        if (cost < 50000) cost = 50000;
        return cost;
    }

    @Override
    public String getShipping() {
        return "OVERNIGHT";
    }
}
