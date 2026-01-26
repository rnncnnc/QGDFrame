package com.qinge.dbframe.service.Impl;

import com.qinge.dbframe.component.MapperGlobalStorage;
import com.qinge.dbframe.constant.MapperStorage;
import com.qinge.dbframe.mapper.BaseMapper;
import com.qinge.dbframe.query.Query;
import com.qinge.dbframe.service.BaseService;
import jakarta.annotation.Resource;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;


public class BaseServiceImpl<T> implements BaseService<T> {
	@Resource
	private BaseMapper<T> baseMapper;

    private Class<T> entityClass;

    /**
     * 构造函数，用于初始化实体类
     */
    public BaseServiceImpl() {
        Type superClass = this.getClass().getGenericSuperclass();
        if (superClass instanceof ParameterizedType parameterizedType) {
            // 获取泛型参数的实际类型
            Type actualType =  parameterizedType.getActualTypeArguments()[0];

            // 从实际类型中提取类名
            String typeName = actualType.getTypeName();

            try {
                // 加载类
                Class<?> clazz = Class.forName(typeName);
                entityClass = (Class<T>) clazz;

                // 检查类是否有 @Table 注解
                if (clazz.isAnnotationPresent(Table.class)) {
                    Table table = clazz.getAnnotation(Table.class);
                    MapperGlobalStorage.set(entityClass.getName() + MapperStorage.SEP + MapperStorage.TABLE_NAME, table.name());
                }


                // 初始化字段映射和索引映射
                HashMap<String, String> columnMap = new HashMap<>();
                // 遍历类的所有字段
                Field[] declaredFields = clazz.getDeclaredFields();
                for (Field field : declaredFields) {
                    // 检查字段是否有 @Column 注解
                    if (field.isAnnotationPresent(Column.class)) {
                        Column column = field.getAnnotation(Column.class);
                        columnMap.put(field.getName(), column.name());

                        // 检查字段是否有 @Id 注解
                        if (field.isAnnotationPresent(Id.class)) {
                            MapperGlobalStorage.set(entityClass.getName() + MapperStorage.SEP + MapperStorage.ID_COLUMN, column.name());
                        }
                    }
                }

                MapperGlobalStorage.set(entityClass.getName() + MapperStorage.SEP + MapperStorage.COLUMN_MAP, columnMap);
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * 查找符合类型的所有数据
     * @param query
     * @return
     */
    @Override
    public List<T> select(Query<T> query) {
        return baseMapper.select(query);
    }

    /**
     * 根据条件查询数据的第一条记录
     * @param query
     * @return
     */
    @Override
    public T selectOne(Query<T> query) {
        return baseMapper.selectOne(query);
    }

    /**
     * 插入数据
     * @param entity
     */
    @Override
    public void insert(T entity) {
        baseMapper.insert(entity);
    }

    /**
     * 更新数据
     * @param query
     * @param entity
     */
    @Override
    public void update(Query<T> query, T entity) {
        baseMapper.update(query, entity);
    }

    /**
     * 删除数据
     * @param query
     */
    @Override
    public void delete(Query<T> query) {
        baseMapper.delete(query);
    }
}