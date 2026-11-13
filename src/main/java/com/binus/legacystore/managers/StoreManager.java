package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import com.binus.legacystore.factory.CustomerFactory;

import java.util.ArrayList;
import java.util.Map;

public class StoreManager {
    public final CustomerManager customerManager = CustomerManager.getInstance();
    public final OrderManager orderManager = OrderManager.getInstance();
    public final ProductManager productManager = ProductManager.getInstance();

    public void addCustomer(Customer customer) {
        customerManager.addCustomer(customer);
    }

    public void addProduct(Product product) {
        productManager.addProduct(product);
    }

    public Order createOrder(int customerId, Map<Integer, Integer> productQuantities, String paymentType, String shippingMethod, String couponCode, boolean isGift, String giftMessage) {
        return orderManager.createOrder(customerId, productQuantities, paymentType, shippingMethod, couponCode, isGift, giftMessage);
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
