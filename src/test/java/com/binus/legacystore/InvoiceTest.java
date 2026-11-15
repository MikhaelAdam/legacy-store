package com.binus.legacystore;

import com.binus.legacystore.entities.Cart;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.entities.payments.CreditCardPayment;
import com.binus.legacystore.entities.shipping.RegularShipping;
import com.binus.legacystore.factory.customer.MemberFactory;
import com.binus.legacystore.factory.product.BookFactory;
import com.binus.legacystore.factory.product.ClothingFactory;
import com.binus.legacystore.factory.product.ElectroFactory;
import com.binus.legacystore.factory.product.FoodFactory;
import com.binus.legacystore.managers.StoreManager;
import com.binus.legacystore.params.CartBuilder;
import com.binus.legacystore.params.CustomerBuilder;
import com.binus.legacystore.template.print.InvoiceGenerator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InvoiceTest {
    private static final StoreManager manager = new StoreManager();

    @BeforeAll
    static void setup(){

        manager.addProduct(new ElectroFactory().create("Laptop Gaming X1", 18500000,2.5, 10));
        manager.addProduct(new ElectroFactory().create("Wireless Mouse",350000,0.2, 50));
        manager.addProduct(new ElectroFactory().create("Mechanical Keyboard", 1200000,1.1, 20));
        manager.addProduct(new BookFactory().create("Clean Code (Book)",450000,0.6, 30));
        manager.addProduct(new BookFactory().create("Refactoring (Book)",550000,0.7, 25));
        manager.addProduct(new ClothingFactory().create("T-Shirt Polos",150000,0.3, 100));
        manager.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000,0.2, 80));

    }
    @Test
    void generateInvoice() {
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
        Cart aliceCart = new CartBuilder()
                .setCustomer(1)
                .addItem(101, 1)
                .addItem(102, 2)
                .setPayment(new CreditCardPayment())
                .setShipping(new RegularShipping())
                .createCart();
        Order aliceOrder = manager.createOrder(aliceCart);
        InvoiceGenerator invoice = new InvoiceGenerator();
        assertNotNull(aliceOrder);

        assertEquals("====================================================\n" +
                "                LEGACY STORE                       \n" +
                "         Jl. Kemanggisan Ilir III No. 45            \n" +
                "              Jakarta Barat 11480                   \n" +
                "           Phone: (021) 1234-5678                   \n" +
                "           NPWP: 01.234.567.8-901.000               \n" +
                "====================================================\n" +
                "                   INVOICE                          \n" +
                "====================================================\n" +
                "Invoice #: INV-1001\n" +
                "Date: "+ aliceOrder.getOrderDate() +"\n" +
                "\n" +
                "Bill To:\n" +
                "  Alice Wijaya\n" +
                "  alice@example.com\n" +
                "  0812-3456-7890\n" +
                "\n" +
                "Shipping Address:\n" +
                "  Jl. Sudirman No. 1\n" +
                "  Jakarta, 10220\n" +
                "  Indonesia\n" +
                "----------------------------------------------------\n" +
                ">>> MEMBER <<<\n" +
                "\n" +
                "Item                             Qty   Unit Price     Subtotal\n" +
                "----------------------------------------------------\n" +
                "Wireless Mouse                     2    350000.00    700000.00\n" +
                "Laptop Gaming X1                   1  18500000.00  18500000.00\n" +
                "----------------------------------------------------\n" +
                "Subtotal:                                          19200000.00\n" +
                "Discount:                                           -960000.00\n" +
                "Shipping:                                             15000.00\n" +
                "Tax (11%):                                          2006400.00\n" +
                "====================================================\n" +
                "TOTAL (IDR):                                       20261400.00\n" +
                "====================================================\n" +
                "Payment Method: CREDIT_CARD\n" +
                "Shipping Method: REGULAR\n" +
                "Status: PAID\n" +
                "\n" +
                "Thank you for your business!\n" +
                "====================================================\n", invoice.generate(aliceOrder, alice));
    }
}