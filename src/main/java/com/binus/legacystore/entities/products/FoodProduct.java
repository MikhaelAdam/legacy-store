package com.binus.legacystore.entities.products;

import com.binus.legacystore.entities.Product;

public class FoodProduct extends Product {
    public FoodProduct(String name, double price, double weight, int stock) {
        super(name, price, weight, stock);
    }

    public FoodProduct(String name, double price) {
        super(name, price);
    }

    public FoodProduct() {
    }

    @Override
    public String getCategoryLabel() {
        return "Food";
    }
}
