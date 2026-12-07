package com.binus.legacystore.managers;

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
import com.binus.legacystore.params.CartBuilder;
import com.binus.legacystore.params.CustomerBuilder;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoyaltyPointsManagerTest {

    private static final LoyaltyPointsManager pointsManager = LoyaltyPointsManager.getInstance();
    private static final Store store = new Store();
    private static Customer alice;

    @BeforeAll
    static void setUp() {
        alice = new MemberFactory().create(new CustomerBuilder()
                .setName("Alice Wijaya")
                .setEmail("alice@example.com")
                .setPhoneNumber("0812-3456-7890")
                .setAddress("Jl. Sudirman No. 1","Jakarta", "10220", "Indonesia")

        );
        store.addCustomer(alice);
        ElectroFactory electroFactory = new ElectroFactory();
        BookFactory bookFactory = new BookFactory();
        store.addProduct(electroFactory.create("Laptop Gaming X1", 18500000,2.5, 10));
        store.addProduct(electroFactory.create("Wireless Mouse",350000,0.2, 50));
        store.addProduct(electroFactory.create("Mechanical Keyboard", 1200000,1.1, 20));
        store.addProduct(bookFactory.create("Clean Code (Book)",450000,0.6, 30));
        store.addProduct(bookFactory.create("Refactoring (Book)",550000,0.7, 25));
        store.addProduct(new ClothingFactory().create("T-Shirt Polos",150000,0.3, 100));
        store.addProduct(new FoodFactory().create("Kopi Arabika 200g",95000,0.2, 80));

    }
    private static Order createDemoAliceOrder() {
        Cart aliceCart = new CartBuilder()
                .setCustomer(1)
                .addItem(101, 1)
                .addItem(102, 2)
                .setPayment(new CreditCardPayment())
                .setShipping(new RegularShipping())
                .redeemPoints(3)
                .createCart();
        return store.createOrder(aliceCart);
    }
    @Test
    void toggleDoublePoints() {
        assertTrue(pointsManager.toggleDoublePoints(true));
        assertFalse(pointsManager.toggleDoublePoints(false));
    }

    @Test
    void earnPoints() {
        pointsManager.toggleDoublePoints(false);
        Order aliceOrder = createDemoAliceOrder();
        assertNotNull(aliceOrder);

        double expectedPoints = Math.floor(aliceOrder.getSubtotal() / 10000 * 1.5);
        assertEquals(expectedPoints, aliceOrder.getPointsEarned(), 0.001);

        pointsManager.earnPoints(alice, aliceOrder.getSubtotal());
        assertEquals(expectedPoints, alice.getPreviouslyEarnedPoint(), 0.001);
    }

    @Test
    void redeemPoints() {
        Order aliceOrder = createDemoAliceOrder();

        assertNotNull(aliceOrder);
        assertEquals(3, aliceOrder.getPointsToRedeem());
        assertEquals(aliceOrder.getTotal() - 300, aliceOrder.getRedeemedTotal());
    }

    @Test
    void cancelRedemption() {
        pointsManager.toggleDoublePoints(false);
        double pointsBeforeOrder = alice.getLoyaltyPoint();
        Order aliceOrder = createDemoAliceOrder();
        assertNotNull(aliceOrder);

        assertEquals(pointsBeforeOrder + aliceOrder.getPointsEarned() - aliceOrder.getPointsToRedeem(), alice.getLoyaltyPoint());
        assertTrue(store.cancelOrder(aliceOrder.getOrderId()));
        assertEquals(pointsBeforeOrder, alice.getLoyaltyPoint());

        assertTrue(store.cancelOrder(aliceOrder.getOrderId()));
        assertEquals(pointsBeforeOrder, alice.getLoyaltyPoint());
    }
}
