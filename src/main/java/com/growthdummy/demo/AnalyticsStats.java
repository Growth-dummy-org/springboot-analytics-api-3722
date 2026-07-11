package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 5). */
public final class AnalyticsStats {

    private AnalyticsStats() {
    }

    public static int count(List<Analytics> items) {
        return items == null ? 0 : items.size();
    }
}
