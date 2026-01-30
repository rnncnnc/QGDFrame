package vqt.qinge.dataframe.provider;


import vqt.qinge.dataframe.component.MapperGlobalStorage;
import vqt.qinge.dataframe.entity.EntityInfo;
import vqt.qinge.dataframe.query.Query;

import java.util.HashMap;

/**
 * @Data: 2026/1/27 20:05
 * @Author: rnncnnc
 * @Description:
 */

public class UpdateSqlProvider {

    /**
     * 生成更新SQL语句
     *
     * @param query 查询对象
     * @param entity 实体对象
     * @return 更新SQL语句
     */
    public String update(Query<?> query, Object entity) {
        if (query == null || entity == null) {
            return null;
        }

        // 获取实体类的映射信息
        EntityInfo entityInfo = MapperGlobalStorage.get(query.getEntityClass().getName(), EntityInfo.class);

        if (entityInfo == null) {
            return null;
        }

        // 生成更新SQL语句
        StringBuilder sqlBuilder = new StringBuilder();
        sqlBuilder.append("UPDATE ")
                .append(entityInfo.getTableName())
                .append(" SET ");

        HashMap<String, Object> kvMap = CommonSqlProvider.generateKVMap(entityInfo.getColumnMap(), entity);

        if (kvMap.isEmpty()) {
            return null;
        }

        kvMap.forEach((key, value) -> {
            sqlBuilder.append(key).append(" = '").append(value).append("', ");
        });

        // 移除最后一个逗号和空格
        sqlBuilder.delete(sqlBuilder.length() - 2, sqlBuilder.length());
        sqlBuilder.append(" ");

        // 生成WHERE子句
        CommonSqlProvider.where(sqlBuilder, query.getKvtDataList(), false);

        return sqlBuilder.toString();
    }
}
