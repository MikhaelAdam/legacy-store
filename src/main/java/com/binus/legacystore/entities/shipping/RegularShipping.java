package com.binus.legacystore.entities.shipping;

import com.binus.legacystore.entities.Shipping;

public class RegularShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        double cost = totalWeight * 5000;
        if (cost < 15000) cost = 15000;
        return cost;
    }

    @Override
    public String getShipping() {
        return "REGULAR";
    }
}
