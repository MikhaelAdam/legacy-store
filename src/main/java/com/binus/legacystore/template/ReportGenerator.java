package com.binus.legacystore.template;

import com.binus.legacystore.managers.Store;

public abstract class ReportGenerator {
    public final String generate(Store manager){
        return createHeader(manager) + createBody(manager);
    }
    protected abstract String createHeader(Store manager);
    protected abstract String createBody(Store manager);
}
