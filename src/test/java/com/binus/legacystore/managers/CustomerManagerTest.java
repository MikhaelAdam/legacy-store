package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.factory.CustomerFactory;
import com.binus.legacystore.params.CustomerBuilder;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CustomerManagerTest {
    private final CustomerManager manager = CustomerManager.getInstance();
    @Test
    void addCustomer() {
        CustomerFactory customerFactory = new CustomerFactory();
        Customer alice = customerFactory.createMember(new CustomerBuilder()
                .setName("Alice Wijaya")
                .setEmail("alice@example.com")
                .setPhoneNumber("0812-3456-7890")
                .setStreet("Jl. Sudirman No. 1")
                .setCity("Jakarta")
                .setPostalCode("10220")
                .setCountry("Indonesia")
        );
        manager.addCustomer(alice);

        Customer c = manager.findCustomer(1);
        assertEquals("Alice Wijaya", c.getName());
    }
}