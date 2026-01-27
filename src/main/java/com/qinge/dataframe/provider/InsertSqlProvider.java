package com.qinge.dataframe.provider;


import com.qinge.dataframe.component.MapperGlobalStorage;
import com.qinge.dataframe.entity.EntityInfo;

import java.util.HashMap;
import java.util.List;

/**
 * @Data: 2026/1/27 19:35
 * @Author: rnncnnc
 * @Description:
 */

public class InsertSqlProvider {

    /**
     * 生成INSERT语句
     *
     * @param entity 实体对象
     * @return INSERT语句
     */
    public static String insert(Object entity) {
        if (entity == null) {
            return null;
        }

        // 获取实体信息
        EntityInfo entityInfo = MapperGlobalStorage.get(entity.getClass().getName(), EntityInfo.class);

        if (entityInfo == null) {
            return null;
        }

        // 构建INSERT语句
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("INSERT INTO ")
                .append(entityInfo.getTableName())
                .append(" (");

        // 构建INSERT语句的列名部分
        HashMap<String, Object> kvMap = CommonSqlProvider.generateKVMap(entityInfo.getColumnMap(), entity);

        if (kvMap.isEmpty()) {
            return null;
        }

        // 构建INSERT语句的列名部分
        kvMap.forEach((key, value) -> {
            sqlBuilder.append(key)
                    .append(", ");
        });
        sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());

        // 构建INSERT语句的值部分
        sqlBuilder.append(")")
                .append(" VALUES ")
                .append("(");

        // 构建INSERT语句的值部分
        kvMap.forEach((key, value) -> {
            sqlBuilder.append("'")
                    .append(value)
                    .append("', ");
        });
        sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());

        sqlBuilder.append(")");

        return sqlBuilder.toString();
    }

    /**
     * 生成批量INSERT语句
     *
     * @param entityList 实体对象列表
     * @return 批量INSERT语句
     */
    public static String insertBatch(List<Object> entityList) {
        if (entityList == null || entityList.isEmpty()) {
            return null;
        }

        // 获取实体信息
        EntityInfo entityInfo = MapperGlobalStorage.get(entityList.get(0).getClass().getName(), EntityInfo.class);

        if (entityInfo == null) {
            return null;
        }

        // 构建INSERT语句
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("INSERT INTO ")
                .append(entityInfo.getTableName())
                .append(" (");

        // 构建INSERT语句的列名部分
        List<HashMap<String, Object>> kvMapList = CommonSqlProvider.generateKVMapList(entityInfo.getColumnMap(), entityList);

        if (kvMapList.isEmpty()) {
            return null;
        }

        // 构建INSERT语句的列名部分
        kvMapList.get(0).forEach((key, value) -> {
            sqlBuilder.append(key)
                    .append(", ");
        });
        sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());

        // 构建INSERT语句的值部分
        sqlBuilder.append(")")
                .append(" VALUES ");

        // 构建INSERT语句的值部分
        for (HashMap<String, Object> kvMap : kvMapList) {
            sqlBuilder.append("(");
            kvMap.forEach((key, value) -> {
                // 忽略空值或空字符串的列
                if (value == null || value.toString().isEmpty()) {
                    return;
                }

                sqlBuilder.append("'")
                        .append(value)
                        .append("', ");
            });
            sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());
            sqlBuilder.append("), ");
        }
        sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());

        return sqlBuilder.toString();
    }
}
