package vqt.qinge.dataframe.provider;


import vqt.qinge.dataframe.entity.KVTData;
import vqt.qinge.dataframe.enums.Condition;
import vqt.qinge.dataframe.enums.Type;
import vqt.qinge.dataframe.query.Page;
import vqt.qinge.dataframe.query.Sort;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @Data: 2026/1/27 18:49
 * @Author: rnncnnc
 * @Description:
 */

public class CommonSqlProvider {

    /**
     * 生成KVT数据的键值对映射
     *
     * @param columnMap 列名映射
     * @param entity    实体对象
     * @return KVT数据的键值对映射
     */
    public static HashMap<String, Object> generateKVMap(HashMap<String, String> columnMap, Object entity) {
        if (columnMap == null || columnMap.isEmpty() || entity == null) {
            return null;
        }

        HashMap<String, Object> kvMap = new HashMap<>();
        Field[] fields = entity.getClass().getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);

            try {
                String fieldName = field.getName();
                Object value = field.get(entity);
                if (columnMap.containsKey(fieldName) && value != null) {
                    kvMap.put(columnMap.get(fieldName), value);
                }
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
        return kvMap;
    }

    /**
     * 生成实体对象列表的KVT数据的键值对映射列表
     *
     * @param columnMap 列名映射
     * @param entityList 实体对象列表
     * @return KVT数据的键值对映射列表
     */
    public static List<HashMap<String, Object>> generateKVMapList(HashMap<String, String> columnMap, List<Object> entityList) {
        if (columnMap == null || columnMap.isEmpty() || entityList == null || entityList.isEmpty()) {
            return null;
        }

        List<HashMap<String, Object>> kvMapList = new ArrayList<>();
        for (Object entity : entityList) {
            kvMapList.add(generateKVMap(columnMap, entity));
        }
        return kvMapList;
    }

    /**
     * 构建WHERE子句
     *
     * @param sqlBuilder   SQL语句构建器
     * @param kvtDataList  KVT数据列表
     * @param withBatch    是否启用批量操作
     */
    public static void where(StringBuilder sqlBuilder, List<KVTData> kvtDataList, Boolean withBatch) {
        if (kvtDataList == null || kvtDataList.isEmpty()) {
            return;
        }

        sqlBuilder.append("WHERE ");

        // 构建条件语句
        StringBuilder conditionBuilder = new StringBuilder();
        for (KVTData kvtData : kvtDataList) {

            // 忽略没有条件的KVTData
            if (kvtData.getCondition() == null || kvtData.getCondition().isEmpty()) {
                continue;
            }

            // 拼接条件语句
            conditionBuilder.append(kvtData.getCondition()).append(" ");

            // 拼接条件参数
            appendCondition(conditionBuilder, kvtData, withBatch);
        }

        if (conditionBuilder.toString().startsWith(Condition.AND.getValue())) {
            conditionBuilder.delete(0, Condition.AND.getValue().length() + 1);
        } else if (conditionBuilder.toString().startsWith(Condition.OR.getValue())) {
            conditionBuilder.delete(0, Condition.OR.getValue().length() + 1);
        }

        sqlBuilder.append(conditionBuilder);
    }

    /**
     * 拼接条件参数
     *
     * @param conditionBuilder 条件语句构建器
     * @param kvtData          KVT数据
     * @param withBatch        是否启用批量操作
     */
    private static void appendCondition(StringBuilder conditionBuilder, KVTData kvtData, Boolean withBatch) {
        if (kvtData.getType() == null || kvtData.getType().isEmpty()) {
            return;
        }

        if (kvtData.getType().equals(Type.NORMAL.getValue())) {
            // 忽略空值或空字符串的普通查询条件
            if (kvtData.getValue() == null || kvtData.getValue().toString().isEmpty()) {
                return;
            }

            // 拼接普通条件参数
            conditionBuilder.append(kvtData.getKey())
                    .append(" = '")
                    .append(kvtData.getValue())
                    .append("' ");
        } else if (kvtData.getType().equals(Type.LIKE.getValue())) {
            // 忽略空值或空字符串的模糊查询条件
            if (kvtData.getValue() == null || kvtData.getValue().toString().isEmpty()) {
                return;
            }

            // 拼接模糊查询条件参数
            conditionBuilder.append(kvtData.getKey())
                    .append(" LIKE ")
                    .append("'%")
                    .append(kvtData.getValue())
                    .append("%'")
                    .append(" ");
        } else if (withBatch && kvtData.getType().equals(Type.BATCH.getValue())) {
            // 忽略空值或空列表的批量操作条件
            if (kvtData.getValue() == null || ((List<?>) kvtData.getValue()).isEmpty()) {
                return;
            }

            // 拼接批量操作条件参数
            conditionBuilder.append(kvtData.getKey())
                    .append(" IN ")
                    .append("(");

            List<Object> valueList = (List<Object>) kvtData.getValue();
            for (Object value : valueList) {
                conditionBuilder.append("'")
                        .append(value)
                        .append("'")
                        .append(", ");
            }
            conditionBuilder.deleteCharAt(conditionBuilder.length() - 2);
            conditionBuilder.append(") ");
        }
    }


    /**
     * 构建ORDER BY子句
     *
     * @param sqlBuilder   SQL语句构建器
     * @param sort         排序对象
     */
    public static void orderBy(StringBuilder sqlBuilder, Sort sort) {
        if (sort == null || sort.getColumn() == null || sort.getColumn().isEmpty()) {
            return;
        }

        sqlBuilder.append("ORDER BY ")
                .append(sort.getColumn())
                .append(" ")
                .append(sort.getOrder())
                .append(" ");
    }

    /**
     * 构建LIMIT子句
     *
     * @param sqlBuilder SQL语句构建器
     * @param page       分页对象
     */
    public static void page(StringBuilder sqlBuilder, Page page) {
        if (page == null || page.getPageNum() == null || page.getPageNum() < 0 || page.getPageSize() == null || page.getPageSize() <= 0) {
            return;
        }

        sqlBuilder.append("LIMIT ")
                .append(page.getPageSize())
                .append(" ")
                .append("OFFSET")
                .append(" ")
                .append(page.getPageNum())
                .append(" ");
    }
}
