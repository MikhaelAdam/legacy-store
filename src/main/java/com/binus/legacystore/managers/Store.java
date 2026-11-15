package com.binus.legacystore.managers;

import com.binus.legacystore.entities.*;

import java.util.ArrayList;

public class Store {
    public final CustomerManager customerManager = CustomerManager.getInstance();
    public final OrderManager orderManager = OrderManager.getInstance();
    public final InventoryManager productManager = InventoryManager.getInstance();

    public void addCustomer(Customer customer) {
        customerManager.addCustomer(customer);
    }

    public void addProduct(Product product) {
        productManager.addProduct(product);
    }

    public Order createOrder(Cart cart) {
        return orderManager.createOrder(cart);
    }

    public boolean shipOrder(int orderId, String trackingNumber) {
        return orderManager.shipOrder(orderId, trackingNumber);
    }

    public boolean cancelOrder(int orderId) {
        return orderManager.cancelOrder(orderId);
    }

    public ArrayList<Order> getOrders() {
        return orderManager.getAllOrders();
    }
    public ArrayList<Customer> getCustomers(){
        return customerManager.getAllCustomers();
    }
    public ArrayList<Product> getProducts(){
        return productManager.getAllProducts();
    }
}
