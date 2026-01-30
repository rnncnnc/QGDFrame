package vqt.qinge.dataframe.entity;


import java.util.HashMap;

/**
 * @Data: 2026/1/27 18:40
 * @Author: rnncnnc
 * @Description:
 */

public class EntityInfo {

    private String tableName;
    private HashMap<String, String> columnMap;

    public EntityInfo() {
    }

    public EntityInfo(String tableName, HashMap<String, String> columnMap) {
        this.tableName = tableName;
        this.columnMap = columnMap;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public HashMap<String, String> getColumnMap() {
        return columnMap;
    }

    public void setColumnMap(HashMap<String, String> columnMap) {
        this.columnMap = columnMap;
    }
}
