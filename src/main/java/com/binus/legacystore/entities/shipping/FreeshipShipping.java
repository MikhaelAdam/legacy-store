package com.binus.legacystore.entities.shipping;

import com.binus.legacystore.entities.Shipping;

public class FreeshipShipping extends Shipping {
    @Override
    public double weightCost(double totalWeight) {
        return 0;
    }

    @Override
    protected String getShipping() {
        return "FREESHIP";
    }
}
