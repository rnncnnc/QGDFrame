package com.qinge.dataframe.entity;


/**
 * @Data: 2026/1/25 23:21
 * @Author: rnncnnc
 * @Description:
 */

public class KVTData {

    private String key;
    private Object value;
    private String type;
    private String condition;

    public KVTData() {
    }

    public KVTData(String key, Object value, String type, String condition) {
        this.key = key;
        this.value = value;
        this.type = type;
        this.condition = condition;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public Object getValue() {
        return value;
    }

    public void setValue(Object value) {
        this.value = value;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
    public String getCondition() {
        return condition;
    }

    public void setCondition(String condition) {
        this.condition = condition;
    }
}
