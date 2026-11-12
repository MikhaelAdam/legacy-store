package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerManagerTest {
    private final CustomerManager manager = CustomerManager.getInstance();
    @Test
    void addCustomer() {
        Customer alice = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
        alice.phoneNumber = "0812-3456-7890";
        alice.street = "Jl. Sudirman No. 1";
        alice.city = "Jakarta";
        alice.postalCode = "10220";
        alice.country = "Indonesia";
        manager.addCustomer(alice);

        Customer c = manager.findCustomer(1);
        assertEquals("Alice Wijaya", c.name);
    }
}