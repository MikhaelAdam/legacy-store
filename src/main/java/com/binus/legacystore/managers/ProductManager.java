package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductManager {
    public List<Product> products = new ArrayList<>();
    private static volatile ProductManager instance;

    public static ProductManager getInstance(){
        if (instance == null){
            synchronized (ProductManager.class){
                if (instance == null){
                    return instance;
                }
            }
        }
        return instance;
    }
    public void addProduct(Product p) {
        products.add(p);
    }

    public Product findProduct(int productId) {
        for (Product p : products) {
            if (p.productId == productId) return p;
        }
        return null;
    }
    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

}
