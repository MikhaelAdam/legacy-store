package com.binus.legacystore.template;

import com.binus.legacystore.entities.Customer;
import com.binus.legacystore.entities.Order;
import com.binus.legacystore.managers.StoreManager;

import java.util.List;

public abstract class ReportGenerator {
    public final String generate(StoreManager manager){
        return createHeader(manager) + createBody(manager);
    }
    protected abstract String createHeader(StoreManager manager);
    protected abstract String createBody(StoreManager manager);
}
