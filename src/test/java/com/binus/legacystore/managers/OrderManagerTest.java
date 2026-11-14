package com.binus.legacystore.managers;

import com.binus.legacystore.entities.*;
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
import com.binus.legacystore.params.CartBuilder;
import com.binus.legacystore.params.CustomerBuilder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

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
                .setCorpInfo("01.234.567.8-901.000", "Pak Budi")
        );
        customerManager.addCustomer(corp);

        inventoryManager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000, 2.5, 10));
        inventoryManager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,  0.2, 50));
        inventoryManager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000, 1.1, 20));
        inventoryManager.addProduct(new BookFactory().create("Clean Code (Book)",  450000, 0.6, 30));
        inventoryManager.addProduct(new BookFactory().create("Refactoring (Book)", 550000, 0.7, 25));
        inventoryManager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000, 0.3, 100));
        inventoryManager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000, 0.2, 80));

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
    }

    @Test
    void createOrder() {
        Order o = manager.findOrder(1001);
        Order citra = manager.findOrder(1004);
        assertEquals(1, o.getCustomerId());
        assertFalse(o.isGift());
        assertTrue(citra.isGift());
    }

    @Test
    void cancelOrder() {
        Order citraOrder = manager.findOrder(1002);
        assertNotNull(citraOrder);
        assertTrue(manager.cancelOrder(citraOrder.getOrderId()));
    }

    @Test
    void shipOrder() {
        Order bobOrder = manager.findOrder(1003);
        assertNotNull(bobOrder);
        assertTrue(manager.shipOrder(bobOrder.getOrderId(), "JNE12345678"));
    }
}