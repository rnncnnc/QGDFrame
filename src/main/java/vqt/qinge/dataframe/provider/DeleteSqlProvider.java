package vqt.qinge.dataframe.provider;


import vqt.qinge.dataframe.component.MapperGlobalStorage;
import vqt.qinge.dataframe.entity.EntityInfo;
import vqt.qinge.dataframe.query.Query;

/**
 * @Data: 2026/1/27 20:18
 * @Author: rnncnnc
 * @Description:
 */

public class DeleteSqlProvider {

    /**
     * 删除数据
     * @param query
     * @return
     */
    public String delete(Query<?> query) {
        if (query == null) {
            return null;
        }

        // 获取实体信息
        EntityInfo entityInfo = MapperGlobalStorage.get(query.getEntityClass().getName(), EntityInfo.class);
        if (entityInfo == null) {
            return null;
        }

        StringBuilder sqlBuilder = new StringBuilder();

        // 构建删除语句
        sqlBuilder.append("DELETE FROM ")
                .append(entityInfo.getTableName())
                .append(" ");

        // 构建WHERE子句
        CommonSqlProvider.where(sqlBuilder, query.getKvtDataList(), true);

        return sqlBuilder.toString();
    }
}
