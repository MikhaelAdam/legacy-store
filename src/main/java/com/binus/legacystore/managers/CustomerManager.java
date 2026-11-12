package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager {

    public List<Customer> customers = new ArrayList<>();
    private final OrderManager manager = OrderManager.getInstance();
    private static volatile CustomerManager instance;

    public static CustomerManager getInstance(){
        if (instance == null){
            synchronized (CustomerManager.class){
                if (instance == null){
                    return instance;
                }
            }
        }
        return instance;
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }
    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.id == customerId) return c;
        }
        return null;
    }
    public ArrayList<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }
    public double getCustomerTotalSpent(int customerId) {
        Customer c = findCustomer(customerId);
        if (c == null) return 0;
        double total = 0;
        for (Order o : manager.getAllOrders()) {
            if (o.customerId == customerId && !o.status.equals("CANCELLED")) {
                total += o.total;
            }
        }
        return total;
    }
}
