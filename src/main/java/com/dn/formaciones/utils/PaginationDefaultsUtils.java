package com.dn.formaciones.utils;

import org.springframework.stereotype.Component;

@Component
public class PaginationDefaultsUtils {

    private final int defaultPage = 0;
    private final int defaultSize = 10;

    public int getDefaultPage() {
        return defaultPage;
    }

    public int getDefaultSize() {
        return defaultSize;
    }
}