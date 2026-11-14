package com.binus.legacystore.entities.shipping;


import com.binus.legacystore.entities.Shipping;

public class ExpressShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        double cost = totalWeight * 10000;
        if (cost < 25000) cost = 25000;
        return cost;
    }

    @Override
    public String getShipping() {
        return "EXPRESS";
    }
}
