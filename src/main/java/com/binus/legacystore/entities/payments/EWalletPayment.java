package com.binus.legacystore.entities.payments;

import com.binus.legacystore.Logger;
import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.IPayment;

public class EWalletPayment implements IPayment {
    private final Logger logger = new Logger("[PAY]");
    @Override
    public boolean processPayment(Customer customer, double amount) {
        logger.log("Handling E_WALLET payment of Rp " + amount + " for " + customer.getName());
        if (amount > 20000000) {
            logger.log("Amount exceeds e-wallet limit");
            return false;
        }
        return true;
    }

    @Override
    public String getPayment() {
        return "E_WALLET";
    }

    @Override
    public boolean refundPayment(Customer customer, double amount) {
        logger.log("Refund requested for " + getPayment() + " of Rp " + amount);
        // TODO: implement actual refund logic
        return true;
    }
}
