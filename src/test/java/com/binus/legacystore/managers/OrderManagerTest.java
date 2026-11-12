package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrderManagerTest {
    OrderManager manager = OrderManager.getInstance();
    ProductManager productManager = ProductManager.getInstance();
    CustomerManager customerManager = CustomerManager.getInstance();

    @BeforeAll
    void setup(){
        Customer alice = new Customer(1, "Alice Wijaya", "alice@example.com", 2);
        alice.phoneNumber = "0812-3456-7890";
        alice.street = "Jl. Sudirman No. 1";
        alice.city = "Jakarta";
        alice.postalCode = "10220";
        alice.country = "Indonesia";
        customerManager.addCustomer(alice);

        Customer bob = new Customer(2, "Bob Santoso", "bob@example.com", 3);
        bob.phoneNumber = "0813-1111-2222";
        bob.street = "Jl. Thamrin No. 5";
        bob.city = "Jakarta";
        bob.postalCode = "10310";
        bob.country = "Indonesia";
        customerManager.addCustomer(bob);
        productManager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
        productManager.addProduct(new Product(102, "Wireless Mouse",     350000, 1, 0.2, 50));
        Map<Integer, Integer> aliceCart = new HashMap<>();
        aliceCart.put(101, 1);
        aliceCart.put(102, 2);
        Order aliceOrder = manager.createOrder(
                1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);
        Map<Integer, Integer> citraCart = new HashMap<>();
        citraCart.put(301, 1);
        citraCart.put(401, 2);
        Order citraOrder = manager.createOrder(
                4, citraCart, "CASH", "PICKUP", null, true, "Happy birthday!");


        Map<Integer, Integer> bobCart = new HashMap<>();
        bobCart.put(103, 2);
        bobCart.put(201, 1);
        Order bobOrder = manager.createOrder(
                2, bobCart, "E_WALLET", "EXPRESS", "DISKON10", false, null);
    }

    @Test
    void createOrder() {
        Order o = manager.findOrder(1);
        assertEquals(1,o.customerId);
    }

    @Test
    void cancelOrder() {
        Order citraOrder = manager.findOrder(2);
        assertNotNull(citraOrder);
        assertTrue(manager.cancelOrder(citraOrder.orderId));
    }

    @Test
    void shipOrder() {
        Order bobOrder = manager.findOrder(2);
        assertNotNull(bobOrder);
        assertTrue(manager.shipOrder(bobOrder.orderId, "JNE12345678"));
    }
}