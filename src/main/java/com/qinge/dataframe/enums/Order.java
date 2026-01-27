package com.qinge.dataframe.enums;


/**
 * @Data: 2026/1/25 16:41
 * @Author: rnncnnc
 * @Description:
 */

public enum Order {
    ASC("asc"),
    DESC("desc");
    private final String value;

    Order(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
