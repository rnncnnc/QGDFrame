package vqt.qinge.dataframe.enums;


/**
 * @Data: 2026/1/25 23:38
 * @Author: rnncnnc
 * @Description:
 */

public enum Type {

    NORMAL("normal"),
    LIKE("like"),
    BATCH("batch");



    private final String value;

    Type(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
