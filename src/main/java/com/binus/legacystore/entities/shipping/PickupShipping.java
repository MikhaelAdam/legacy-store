package com.binus.legacystore.entities.shipping;

import com.binus.legacystore.entities.Shipping;

public class PickupShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        return 0;
    }

    @Override
    public String getShipping() {
        return "PICKUP";
    }
}
