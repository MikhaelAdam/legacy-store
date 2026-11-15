package com.binus.legacystore;

import com.binus.legacystore.entities.Cart;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.coupon.Diskon10Coupon;
import com.binus.legacystore.entities.payments.BankTransferPayment;
import com.binus.legacystore.entities.payments.CashPayment;
import com.binus.legacystore.entities.payments.CreditCardPayment;
import com.binus.legacystore.entities.payments.EWalletPayment;
import com.binus.legacystore.entities.shipping.OvernightShipping;
import com.binus.legacystore.entities.shipping.PickupShipping;
import com.binus.legacystore.entities.shipping.RegularShipping;
import com.binus.legacystore.factory.customer.CorpoFactory;
import com.binus.legacystore.factory.customer.MemberFactory;
import com.binus.legacystore.factory.customer.RegulerFactory;
import com.binus.legacystore.factory.customer.VIPFactory;
import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.params.CartBuilder;
import com.binus.legacystore.params.CustomerBuilder;
import com.binus.legacystore.template.print.InvoiceGenerator;
import com.binus.legacystore.template.report.CustomerReport;
import com.binus.legacystore.template.report.InventoryReport;
import com.binus.legacystore.template.report.SalesReport;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ReportGeneratorTest {
    private static StoreManager manager = new StoreManager();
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
        manager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000,2.5, 10));
        manager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,0.2, 50));
        manager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000,1.1, 20));
        manager.addProduct(new BookFactory().create("Clean Code (Book)",450000,0.6, 30));
        manager.addProduct(new BookFactory().create("Refactoring (Book)",550000,0.7, 25));
        manager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000,0.3, 100));
        manager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000,0.2, 80));

        Cart aliceCart = new CartBuilder()
                .setCustomer(1)
                .addItem(101, 1)
                .addItem(102, 2)
                .setPayment(new CreditCardPayment())
                .setShipping(new RegularShipping())
                .createCart();
        Order aliceOrder = manager.createOrder(aliceCart);

        Cart bobCart = new CartBuilder()
                .setCustomer(2)
                .addItem(103, 2)
                .addItem(201, 1)
                .setPayment(new EWalletPayment())
                .setShipping(new OvernightShipping())
                .setCoupon(new Diskon10Coupon())
                .createCart();
        Order bobOrder = manager.createOrder(bobCart);

        Cart corpCart = new CartBuilder()
                .setCustomer(3)
                .addItem(201, 10)
                .addItem(202, 10)
                .setPayment(new BankTransferPayment())
                .setShipping(new OvernightShipping())
                .createCart();
        Order corpOrder = manager.createOrder(corpCart);

        Cart citraCart = new CartBuilder()
                .setCustomer(4)
                .addItem(301, 1)
                .addItem(401, 2)
                .setPayment(new CashPayment())
                .setShipping(new PickupShipping())
                .setGiftMessage("Happy birthday!")
                .createCart();
        Order citraOrder = manager.createOrder(citraCart);

        InvoiceGenerator invoice = new InvoiceGenerator();
        if (aliceOrder != null) {
            System.out.println("\n--- INVOICE FOR ALICE ---");
            System.out.println(invoice.generate(aliceOrder, alice));
        }

        if (bobOrder != null) {
            manager.shipOrder(bobOrder.getOrderId(), "JNE12345678");
        }

        if (citraOrder != null) {
            manager.cancelOrder(citraOrder.getOrderId());
        }
    }

    @Test
    void generateSalesReport() {
       assertEquals("====================================================\n" +
               "              SALES REPORT                          \n" +
               "====================================================\n" +
               "Generated: "+ new java.util.Date()+"\n" +
               "\n" +
               "Total Orders: 3\n" +
               "Total Sales: Rp 3.2718025E7\n" +
               "Total Discount: Rp 2872500.0\n" +
               "Total Tax: Rp 3209525.0\n" +
               "Total Shipping: Rp 331000.0\n" +
               "Average Order Value: Rp 1.0906008333333334E7\n" +
               "\n" +
               "Order Details:\n" +
               "----------------------------------------------------\n" +
               "Order #1001 - PAID - Rp 2.02614E7\n" +
               "Order #1002 - SHIPPED - Rp 2428625.0\n" +
               "Order #1003 - PAID - Rp 1.0028E7\n" +
               "Order #1004 - CANCELLED - Rp 377400.0\n" +
               "====================================================\n", new SalesReport().generate(manager));
    }

    @Test
    void generateCustomerReport() {
        assertEquals("====================================================\n" +
                "            CUSTOMER REPORT                         \n" +
                "====================================================\n" +
                "Generated: "+ new java.util.Date()+"\n" +
                "\n" +
                "Total Customers: 4\n" +
                "Active Customers: 4\n" +
                "  Regular: 1\n" +
                "  Member: 1\n" +
                "  VIP: 1\n" +
                "  Corporate: 1\n" +
                "\n" +
                "Customer List:\n" +
                "----------------------------------------------------\n" +
                "1 - Alice Wijaya (MEMBER) - Spent: Rp 2.02614E7\n" +
                "2 - Bob Santoso (VIP) - Spent: Rp 2428625.0\n" +
                "4 - Citra Dewi (REGULER) - Spent: Rp 0.0\n" +
                "3 - PT Maju Jaya (CORPORATE) - Spent: Rp 1.0028E7\n" +
                "====================================================\n", new CustomerReport().generate(manager));
    }

    @Test
    void generateInventoryReport() {
        assertEquals("====================================================\n" +
                "            INVENTORY REPORT                        \n" +
                "====================================================\n" +
                "Generated: "+ new java.util.Date()+"\n" +
                "\n" +
                "Total Products: 7\n" +
                "Out of Stock: 0\n" +
                "Low Stock (<10): 1\n" +
                "Total Inventory Value: Rp 2.443E8\n" +
                "\n" +
                "Product List:\n" +
                "----------------------------------------------------\n" +
                "101 - Laptop Gaming X1 (Electronic) - Stock: 9 - Price: Rp 1.85E7\n" +
                "102 - Wireless Mouse (Electronic) - Stock: 48 - Price: Rp 350000.0\n" +
                "103 - Mechanical Keyboard (Electronic) - Stock: 18 - Price: Rp 1200000.0\n" +
                "201 - Clean Code (Book) (Books) - Stock: 19 - Price: Rp 450000.0\n" +
                "202 - Refactoring (Book) (Books) - Stock: 15 - Price: Rp 550000.0\n" +
                "301 - T-Shirt Polos (Clothing) - Stock: 100 - Price: Rp 150000.0\n" +
                "401 - Kopi Arabika 200g (Food) - Stock: 80 - Price: Rp 95000.0\n" +
                "====================================================\n", new InventoryReport().generate(manager));
    }
}