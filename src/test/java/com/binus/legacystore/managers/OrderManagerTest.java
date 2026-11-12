package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrderManagerTest {
    private final OrderManager manager = OrderManager.getInstance();
    private final ProductManager productManager = ProductManager.getInstance();
    private final CustomerManager customerManager = CustomerManager.getInstance();

    @BeforeEach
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

        Customer reguler = new Customer(4, "Citra Dewi", "citra@example.com", 1);
        reguler.phoneNumber = "0856-7777-8888";
        reguler.street = "Jl. Margonda Raya No. 100";
        reguler.city = "Depok";
        reguler.postalCode = "16424";
        reguler.country = "Indonesia";
        customerManager.addCustomer(reguler);

        productManager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
        productManager.addProduct(new Product(102, "Wireless Mouse",     350000, 1, 0.2, 50));
        productManager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
        productManager.addProduct(new Product(201, "Clean Code (Book)",  450000, 2, 0.6, 30));
        productManager.addProduct(new Product(202, "Refactoring (Book)", 550000, 2, 0.7, 25));
        productManager.addProduct(new Product(301, "T-Shirt Polos",      150000, 3, 0.3, 100));
        productManager.addProduct(new Product(401, "Kopi Arabika 200g",   95000, 4, 0.2, 80));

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
        System.out.println(citraOrder.orderId);

        Map<Integer, Integer> bobCart = new HashMap<>();
        bobCart.put(103, 2);
        bobCart.put(201, 1);
        Order bobOrder = manager.createOrder(
                2, bobCart, "E_WALLET", "EXPRESS", "DISKON10", false, null);
    }

    @Test
    void createOrder() {
        Order o = manager.findOrder(1001);
        assertEquals(69, o.customerId);
    }

    @Test
    void cancelOrder() {
        Order citraOrder = manager.findOrder(1002);
        assertNotNull(citraOrder);
        assertTrue(!manager.cancelOrder(citraOrder.orderId));
    }

    @Test
    void shipOrder() {
        Order bobOrder = manager.findOrder(1003);
        assertNotNull(bobOrder);
        assertTrue(!manager.shipOrder(bobOrder.orderId, "JNE12345678"));
    }
}