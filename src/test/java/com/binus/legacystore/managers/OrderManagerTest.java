package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.Product;
import com.binus.legacystore.factory.customer.CorpoFactory;
import com.binus.legacystore.factory.customer.MemberFactory;
import com.binus.legacystore.factory.customer.RegulerFactory;
import com.binus.legacystore.factory.customer.VIPFactory;
import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import com.binus.legacystore.params.CustomerBuilder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class OrderManagerTest {
    private static final OrderManager manager = OrderManager.getInstance();
    private static final InventoryManager inventoryManager = InventoryManager.getInstance();
    private static final CustomerManager customerManager = CustomerManager.getInstance();

    @BeforeAll
    static void setup(){
        Customer alice = new MemberFactory().create(new CustomerBuilder()
                .setName("Alice Wijaya")
                .setEmail("alice@example.com")
                .setPhoneNumber("0812-3456-7890")
                .setStreet("Jl. Sudirman No. 1")
                .setCity("Jakarta")
                .setPostalCode("10220")
                .setCountry("Indonesia")
        );
        customerManager.addCustomer(alice);

        Customer bob = new VIPFactory().create(new CustomerBuilder()
                .setName("Bob Santoso")
                .setEmail("bob@example.com")
                .setPhoneNumber("0813-1111-2222")
                .setStreet("Jl. Thamrin No. 5")
                .setCity("Jakarta")
                .setPostalCode("10310")
                .setCountry("Indonesia")
        );
        customerManager.addCustomer(bob);

        Customer reguler = new RegulerFactory().create(new CustomerBuilder()
                .setId(4)
                .setName("Citra Dewi")
                .setEmail("citra@example.com")
                .setStreet("Jl. Margonda Raya No. 100")
                .setPhoneNumber("0856-7777-8888")
                .setCity("Depok")
                .setPostalCode("16424")
                .setCountry("Indonesia")
        );
        customerManager.addCustomer(reguler);

        Customer corp = new CorpoFactory().create(new CustomerBuilder()
                .setId(3)
                .setName("PT Maju Jaya")
                .setEmail("purchasing@majujaya.co.id")
                .setPhoneNumber("021-555-0000")
                .setStreet("Jl. HR Rasuna Said Kav. 22")
                .setCity("Jakarta")
                .setPostalCode("12950")
                .setCountry("Indonesia")
                .setTaxId("01.234.567.8-901.000")
                .setContactPerson("Pak Budi")
        );
        customerManager.addCustomer(corp);

        inventoryManager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000, 2.5, 10));
        inventoryManager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,  0.2, 50));
        inventoryManager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000, 1.1, 20));
        inventoryManager.addProduct(new BookFactory().create("Clean Code (Book)",  450000, 0.6, 30));
        inventoryManager.addProduct(new BookFactory().create("Refactoring (Book)", 550000, 0.7, 25));
        inventoryManager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000, 0.3, 100));
        inventoryManager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000, 0.2, 80));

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
        assertEquals(1, o.customerId);
    }

    @Test
    void cancelOrder() {
        Order citraOrder = manager.findOrder(1002);
        assertNotNull(citraOrder);
        assertTrue(manager.cancelOrder(citraOrder.orderId));
    }

    @Test
    void shipOrder() {
        Order bobOrder = manager.findOrder(1003);
        assertNotNull(bobOrder);
        assertTrue(manager.shipOrder(bobOrder.orderId, "JNE12345678"));
    }
}