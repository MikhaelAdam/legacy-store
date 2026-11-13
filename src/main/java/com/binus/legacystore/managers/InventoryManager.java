package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Product;

import java.util.ArrayList;
import java.util.List;

// For managing products, should be merged with ProductManager as a singleton
public class InventoryManager {

    private static volatile InventoryManager instance;
    private List<Product> products = new ArrayList<>();

    private int nextElectronic = 101;
    private int nextBook = 201;
    private int nextClothing = 301;
    private int nextFood = 401;
    private int nextOther = 501;

    public static InventoryManager getInstance() {
        InventoryManager result = instance;
        if (result != null) {
            return result;
        }
        synchronized (InventoryManager.class){
            if (instance == null){
                instance = new InventoryManager();
            }
            return instance;
        }
    }
    public static InventoryManager getInstance(List<Product> products) {
        InventoryManager result = instance;
        if (result != null) {
            return result;
        }
        synchronized (InventoryManager.class){
            if (instance == null){
                instance = new InventoryManager(products);
            }
            return instance;
        }
    }
    public InventoryManager() {
    }
    public InventoryManager(List<Product> products) {
        this.products = products;
    }

    public Product findById(int productId) {
        for (Product p : products) {
            if (p.getProductId() == productId) return p;
        }
        return null;
    }
    public Product findByName(String name){
        for (Product p : products){
            if (p.getName().replaceAll("\\s+", "").equalsIgnoreCase(name.replaceAll("\\s", ""))){
                return p;
            }
        }
        return null;
    }
    public void addProduct(Product p) {
        products.add(p);
    }
    public boolean isInStock(int productId, int quantity) {
        Product p = findById(productId);
        return p != null && p.getStockQuantity() >= quantity;
    }

    public void reduceStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.setStockQuantity(p.getStockQuantity() - quantity);
        }
    }

    public void restoreStock(int productId, int quantity) {
        Product p = findById(productId);
        if (p != null) {
            p.setStockQuantity(p.getStockQuantity() + quantity);
        }
    }

    public int getStockLevel(int productId) {
        Product p = findById(productId);
        if (p == null) return 0;
        return p.getStockQuantity();
    }

    public ArrayList<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public int getNextElectronic() {
        return nextElectronic;
    }

    public int getNextBook() {
        return nextBook;
    }

    public int getNextClothing() {
        return nextClothing;
    }

    public int getNextFood() {
        return nextFood;
    }

    public int getNextOther() {
        return nextOther;
    }
    public int getNewElectronic() {
        return nextElectronic++;
    }

    public int getNewBook() {
        return nextBook++;
    }

    public int getNewClothing() {
        return nextClothing++;
    }

    public int getNewFood() {
        return nextFood++;
    }

    public int getNewOther() {
        return nextOther++;
    }
}
