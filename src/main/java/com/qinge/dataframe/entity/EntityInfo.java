package com.qinge.dataframe.entity;


import java.util.HashMap;

/**
 * @Data: 2026/1/27 18:40
 * @Author: rnncnnc
 * @Description:
 */

public class EntityInfo {

    private String tableName;
    private String idColumn;
    private HashMap<String, String> columnMap;

    public EntityInfo() {
    }

    public EntityInfo(String tableName, String idColumn, HashMap<String, String> columnMap) {
        this.tableName = tableName;
        this.idColumn = idColumn;
        this.columnMap = columnMap;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public String getIdColumn() {
        return idColumn;
    }

    public void setIdColumn(String idColumn) {
        this.idColumn = idColumn;
    }

    public HashMap<String, String> getColumnMap() {
        return columnMap;
    }

    public void setColumnMap(HashMap<String, String> columnMap) {
        this.columnMap = columnMap;
    }
}
