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
    public boolean refundPayment(int customerID, double amount) {
        logger.log("CASH refunded to "+ customerID);
        return true;
    }
}
