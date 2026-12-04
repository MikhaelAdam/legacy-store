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
        return (doublePointsToggle = !doublePointsToggle);
    }

}
