package com.binus.legacystore.entities.products;

import com.binus.legacystore.entities.Product;

public class OtherProduct extends Product {
    public OtherProduct(String name, double price, double weight, int stock) {
        super(name, price, weight, stock);
    }

    public OtherProduct(String name, double price) {
        super(name, price);
    }

    public OtherProduct() {
    }

}
