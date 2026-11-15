package com.binus.legacystore.entities.shipping;

import com.binus.legacystore.entities.Shipping;

public class NormalShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        return totalWeight * 5000;
    }

    @Override
    public String asString() {
        return "NORMAL";
    }
}
