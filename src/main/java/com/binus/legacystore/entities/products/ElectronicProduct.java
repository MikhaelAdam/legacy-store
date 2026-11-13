package com.binus.legacystore.entities.products;

import com.binus.legacystore.entities.Product;

public class ElectronicProduct extends Product {
    public ElectronicProduct() {
    }

    public ElectronicProduct(String name, double price) {
        super(name, price);
    }

    public ElectronicProduct(String name, double price, double weight, int stock) {
        super(name, price, weight, stock);
    }

    @Override
    public String getCategoryLabel() {
        return "Electronic";
    }
}
