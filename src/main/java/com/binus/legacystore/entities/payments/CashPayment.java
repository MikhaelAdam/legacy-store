package com.binus.legacystore.entities.payments;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

public class CashPayment implements IPayment {
    private final Logger logger = new Logger("[PAY]");
    @Override
    public boolean processPayment(Customer customer, double amount) {
        logger.log("Processing CASH payment of Rp " + amount);
        return true;
    }

    @Override
    public String asString() {
        return "CASH";
    }

    @Override
    public boolean refundPayment(Customer customer, double amount) {
        logger.log("Refund requested for " + asString() + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }
}
