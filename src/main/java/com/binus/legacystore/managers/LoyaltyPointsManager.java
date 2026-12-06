package com.binus.legacystore.managers;

import com.binus.legacystore.entities.Customer;

public class LoyaltyPointsManager {
    private boolean doublePointsToggle = false;

    private static volatile LoyaltyPointsManager instance;

    public static LoyaltyPointsManager getInstance() {
        LoyaltyPointsManager result = instance;
        if (result != null) {
            return result;
        }
        synchronized (LoyaltyPointsManager.class){
            if (instance == null){
                instance = new LoyaltyPointsManager();
            }
            return instance;
        }
    }

    public LoyaltyPointsManager() {
    }

    public boolean toggleDoublePoints(){
        doublePointsToggle = !doublePointsToggle;
        return doublePointsToggle;
    }
    public boolean toggleDoublePoints(boolean state){
        doublePointsToggle = state;
        return doublePointsToggle;
    }

    public void earnPoints(Customer customer, double total){
        if (customer == null) return;
        double earnable = customer.earnablePoints(total) * (doublePointsToggle ? 2 : 1);
        customer.addPoints(earnable);
    }
    public void redeemPoints(Customer customer, double pointsToRedeem){
        if (customer == null) return;
        customer.redeemPoints(pointsToRedeem);
    }
    public void cancelRedemption(Customer customer){
        if (customer == null) return;
        customer.redeemPoints(customer.getPreviouslyEarnedPoint());
        customer.addPoints(customer.getPreviouslyRedeemedPoint());
    }

}
