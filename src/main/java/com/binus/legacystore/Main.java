package com.binus.legacystore;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.factory.customer.CorpoFactory;
import com.binus.legacystore.factory.customer.MemberFactory;
import com.binus.legacystore.factory.customer.RegulerFactory;
import com.binus.legacystore.factory.customer.VIPFactory;
import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.params.CustomerBuilder;

import java.util.HashMap;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        StoreManager manager = new StoreManager();
        Customer alice = new MemberFactory().create(new CustomerBuilder()
                .setName("Alice Wijaya")
                .setEmail("alice@example.com")
                .setPhoneNumber("0812-3456-7890")
                .setStreet("Jl. Sudirman No. 1")
                .setCity("Jakarta")
                .setPostalCode("10220")
                .setCountry("Indonesia")
        );
        manager.addCustomer(alice);

        Customer bob = new VIPFactory().create(new CustomerBuilder()
                .setName("Bob Santoso")
                .setEmail("bob@example.com")
                .setPhoneNumber("0813-1111-2222")
                .setStreet("Jl. Thamrin No. 5")
                .setCity("Jakarta")
                .setPostalCode("10310")
                .setCountry("Indonesia")
        );
        manager.addCustomer(bob);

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
        manager.addCustomer(reguler);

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
        manager.addCustomer(corp);
//        manager.addProduct(new Product(101, "Laptop Gaming X1", 18500000, 1, 2.5, 10));
//        manager.addProduct(new Product(102, "Wireless Mouse",     350000, 1, 0.2, 50));
//        manager.addProduct(new Product(103, "Mechanical Keyboard", 1200000, 1, 1.1, 20));
//        manager.addProduct(new Product(201, "Clean Code (Book)",  450000, 2, 0.6, 30));
//        manager.addProduct(new Product(202, "Refactoring (Book)", 550000, 2, 0.7, 25));
//        manager.addProduct(new Product(301, "T-Shirt Polos",      150000, 3, 0.3, 100));
//        manager.addProduct(new Product(401, "Kopi Arabika 200g",   95000, 4, 0.2, 80));
        manager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000, 2.5, 10));
        manager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,  0.2, 50));
        manager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000, 1.1, 20));
        manager.addProduct(new BookFactory().create("Clean Code (Book)",  450000, 0.6, 30));
        manager.addProduct(new BookFactory().create("Refactoring (Book)", 550000, 0.7, 25));
        manager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000, 0.3, 100));
        manager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000, 0.2, 80));

        Map<Integer, Integer> aliceCart = new HashMap<>();
        aliceCart.put(101, 1);
        aliceCart.put(102, 2);
        Order aliceOrder = manager.createOrder(
            1, aliceCart, "CREDIT_CARD", "REGULAR", null, false, null);

        Map<Integer, Integer> bobCart = new HashMap<>();
        bobCart.put(103, 2);
        bobCart.put(201, 1);
        Order bobOrder = manager.createOrder(
            2, bobCart, "E_WALLET", "EXPRESS", "DISKON10", false, null);

        Map<Integer, Integer> corpCart = new HashMap<>();
        corpCart.put(201, 10);
        corpCart.put(202, 10);
        manager.createOrder(
            3, corpCart, "BANK_TRANSFER", "OVERNIGHT", null, false, null);

        Map<Integer, Integer> citraCart = new HashMap<>();
        citraCart.put(301, 1);
        citraCart.put(401, 2);
        Order citraOrder = manager.createOrder(
            4, citraCart, "CASH", "PICKUP", null, true, "Happy birthday!");

        Invoice invoice = new Invoice();
        if (aliceOrder != null) {
            System.out.println("\n--- INVOICE FOR ALICE ---");
            System.out.println(invoice.generateInvoice(aliceOrder, alice));
        }

        if (bobOrder != null) {
            manager.shipOrder(bobOrder.orderId, "JNE12345678");
        }

        if (citraOrder != null) {
            manager.cancelOrder(citraOrder.orderId);
        }

        ReportGenerator rg = new ReportGenerator();
        System.out.println(rg.generateSalesReport(manager.getOrders(), manager.getCustomers()));
        System.out.println(rg.generateCustomerReport(manager.getCustomers(), manager.getOrders()));
        System.out.println(rg.generateInventoryReport(manager.getProducts()));
    }
}
