package com.qinge.dataframe.enums;


/**
 * @Data: 2026/1/25 16:36
 * @Author: rnncnnc
 * @Description:
 */

public enum Condition {

    AND("AND"),
    OR("OR");

    private final String value;

    Condition(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
