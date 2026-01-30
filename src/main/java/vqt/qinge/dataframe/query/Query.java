package vqt.qinge.dataframe.query;

import vqt.qinge.dataframe.annotation.Column;
import vqt.qinge.dataframe.entity.KVTData;
import vqt.qinge.dataframe.enums.Condition;
import vqt.qinge.dataframe.enums.Order;
import vqt.qinge.dataframe.enums.Type;
import vqt.qinge.dataframe.function.SerializableFunction;

import java.lang.invoke.SerializedLambda;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class Query<T>   {

    private Class<T> entityClass;
    private List<KVTData> kvtDataList = new ArrayList<>();


    /**
	 * 分页参数
	 */
	private Page page;


	/**
	 * 排序字段
	 */
	private Sort sort;

    public Query(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public static <T> Query<T> of(Class<T> entityClass) {
        return new Query<>(entityClass);
    }

    // 等于 自带值
    public Query<T> eq(SerializableFunction<T, ?> getter, Object value) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, value, Type.NORMAL.getValue(), Condition.AND.getValue()));
        }
        return this;
    }

    // 或等于 自带值
    public Query<T> or(SerializableFunction<T, ?> getter, Object value) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, value, Type.NORMAL.getValue(), Condition.OR.getValue()));
        }
        return this;
    }

    // 模糊查询 自带值
    public Query<T> andLike(SerializableFunction<T, ?> getter, Object value) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, value, Type.LIKE.getValue(), Condition.AND.getValue()));
        }
        return this;
    }

    // 或模糊查询 自带值
    public Query<T> orLike(SerializableFunction<T, ?> getter, Object value) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, value, Type.LIKE.getValue(), Condition.OR.getValue()));
        }
        return this;
    }

    // 批量查询 自带值
    public Query<T> andBatch(SerializableFunction<T, ?> getter, List<Object> valueList) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, valueList, Type.BATCH.getValue(), Condition.AND.getValue()));
        }
        return this;
    }

     // 或批量查询 自带值
    public Query<T> orBatch(SerializableFunction<T, ?> getter, List<Object> valueList) {
        String column = getColumn(getter);
        if (column != null) {
            kvtDataList.add(new KVTData(column, valueList, Type.BATCH.getValue(), Condition.OR.getValue()));
        }
        return this;
    }


    // 排序
    public Query<T> orderByAsc(SerializableFunction<T, ?> getter) {
        String column = getColumn(getter);
        if (column != null) {
            sort = new Sort(column, Order.ASC.getValue());
        }
        return this;
    }

    // 倒序排序
    public Query<T> orderByDesc(SerializableFunction<T, ?> getter) {
        String column = getColumn(getter);
        if (column != null) {
            sort = new Sort(column, Order.DESC.getValue());
        }
        return this;
    }

    // 分页
    public Query<T> page(Integer pageNum, Integer pageSize) {
        page = new Page((pageNum - 1) * pageSize, pageSize);
        return this;
    }


    // 获取列名
    private String getColumn(SerializableFunction<T, ?> getter) {
        try {
            // 1. 获取Function匿名类的writeReplace方法，拿到SerializedLambda
            Method writeReplaceMethod = getter.getClass().getDeclaredMethod("writeReplace");
            writeReplaceMethod.setAccessible(true);
            SerializedLambda serializedLambda = (SerializedLambda) writeReplaceMethod.invoke(getter);

            // 2. 从SerializedLambda解析getter方法元信息
            String getterMethodName = serializedLambda.getImplMethodName(); // 如：getAge
            String entityClassName = serializedLambda.getImplClass().replace("/", "."); // 如：com.xxx.UserEntity
            Class<T> entityClass = (Class<T>) Class.forName(entityClassName); // 实体类Class

            // 3. 从getter方法名推导属性名（核心规则）
            String propertyName;
            if (getterMethodName.startsWith("get")) {
                // getXxx → xxx（首字母小写）
                propertyName = getterMethodName.substring(3, 4).toLowerCase() + getterMethodName.substring(4);
            } else if (getterMethodName.startsWith("is")) {
                // isXxx → xxx（布尔类型getter，如isEnabled→enabled）
                propertyName = getterMethodName.substring(2, 3).toLowerCase() + getterMethodName.substring(4);
            } else {
                throw new IllegalArgumentException("不是标准的getter方法：" + getterMethodName);
            }

            // 4. 反射获取属性的Field对象（拿到属性类型、注解等）
            Field propertyField = entityClass.getDeclaredField(propertyName);

            if (propertyField.isAnnotationPresent(Column.class)) {
                Column column = propertyField.getAnnotation(Column.class);
                return column.value();
            }
            return "";
        } catch (Exception e) {
            throw new RuntimeException("解析getter属性信息失败，请确保传入的是标准方法引用（如UserEntity::getAge）", e);
        }
    }


    public Class<T> getEntityClass() {
        return entityClass;
    }

    public Sort getSort() {
        return sort;
    }

    public Page getPage() {
        return page;
    }

    public List<KVTData> getKvtDataList() {
        return kvtDataList;
    }
}