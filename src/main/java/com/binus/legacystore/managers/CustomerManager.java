package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;

import java.util.ArrayList;
import java.util.List;

public class CustomerManager {

    public List<Customer> customers = new ArrayList<>();
    private int nextCustomerID = 1;
    private static volatile CustomerManager instance;

    public static CustomerManager getInstance(){
        CustomerManager result = instance;
        if (result != null) {
            return result;
        }
        synchronized (CustomerManager.class){
            if (instance == null){
                instance = new CustomerManager();
            }
            return instance;
        }
    }

    public void addCustomer(Customer c) {
        customers.add(c);
    }
    public Customer findCustomer(int customerId) {
        for (Customer c : customers) {
            if (c.getId() == customerId) return c;
        }
        return null;
    }
    public ArrayList<Customer> getAllCustomers() {
        return new ArrayList<>(customers);
    }
    public int getNext(){
        return nextCustomerID++;
    }
}
