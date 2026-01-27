package com.qinge.dataframe.provider;


import com.qinge.dataframe.component.MapperGlobalStorage;
import com.qinge.dataframe.entity.EntityInfo;
import com.qinge.dataframe.query.Query;

/**
 * @Data: 2026/1/27 15:19
 * @Author: rnncnnc
 * @Description:
 */

public class SelectSqlProvider {
    /**
     * 构建查询SQL语句
     * @param query 查询对象
     * @return 查询SQL语句
     */
    public String select(Query<?> query) {
        // 检查查询对象是否为空
        if (query == null) {
            return null;
        }

        StringBuilder sqlBuilder = generateCommonSql(query);
        if (sqlBuilder == null) {
            return null;
        }

        // 处理查询条件
        CommonSqlProvider.where(sqlBuilder, query.getKvtDataList(), true);
        // 处理排序
        CommonSqlProvider.orderBy(sqlBuilder, query.getSort());
        // 处理分页
        CommonSqlProvider.page(sqlBuilder, query.getPage());

        return sqlBuilder.toString();
    }

    /**
     * 构建查询单条记录的SQL语句
     * @param query 查询对象
     * @return 查询单条记录的SQL语句
     */
    public String selectOne(Query<?> query) {
        StringBuilder sqlBuilder = generateCommonSql(query);

        // 处理查询条件
        CommonSqlProvider.where(sqlBuilder, query.getKvtDataList(), true);

        // 处理排序
        CommonSqlProvider.orderBy(sqlBuilder, query.getSort());

        // 只保留第一条记录
        sqlBuilder.append("LIMIT 1");

        return sqlBuilder.toString();
    }

    /**
     * 生成通用的查询SQL语句
     * @param query 查询对象
     * @return 查询SQL语句
     */
    private StringBuilder generateCommonSql(Query<?> query) {
        StringBuilder sqlBuilder = new StringBuilder();

        EntityInfo entityInfo = MapperGlobalStorage.get(query.getEntityClass().getName(), EntityInfo.class);
        if (entityInfo == null) {
            return null;
        }

        sqlBuilder.append("SELECT ");

        // 处理查询字段
        if (entityInfo.getColumnMap().isEmpty()) {
            sqlBuilder.append("*");
        } else {
            entityInfo.getColumnMap().forEach((field, column) -> {
                sqlBuilder.append(column).append(", ");
            });
            sqlBuilder.deleteCharAt(sqlBuilder.length() - 2);
        }

        // 处理查询表名
        sqlBuilder.append(" FROM ")
                .append(entityInfo.getTableName())
                .append(" ");

        return sqlBuilder;
    }
}
