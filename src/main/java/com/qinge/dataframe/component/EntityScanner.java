package com.qinge.dataframe.component;


import com.qinge.dataframe.entity.EntityInfo;
import jakarta.persistence.Column;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Set;

/**
 * @Data: 2026/1/27 18:26
 * @Author: rnncnnc
 * @Description: 实体扫描器组件
 */

@Component
public class EntityScanner implements CommandLineRunner {

    // 注入JPA的EntityManager
    private final EntityManager entityManager;

    // 构造器注入（Spring 4.3+支持）
    public EntityScanner(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public void run(String... args) {
        // 获取JPA管理的所有实体类元数据
        Set<EntityType<?>> entityTypes = entityManager.getMetamodel().getEntities();

        for (EntityType<?> entityType : entityTypes) {
            Class<?> javaType = entityType.getJavaType();

            EntityInfo entityInfo = new EntityInfo();
            // 检查类是否有 @Table 注解,如果有,则将表名存储到全局映射中
            if (javaType.isAnnotationPresent(Table.class)) {
                Table table = javaType.getAnnotation(Table.class);
                entityInfo.setTableName(table.name());
            }

            HashMap<String, String> columnMap = new HashMap<>();
            // 遍历类的所有字段
            Field[] declaredFields = javaType.getDeclaredFields();
            for (Field field : declaredFields) {
                // 检查字段是否有 @Column 注解
                if (field.isAnnotationPresent(Column.class)) {
                    Column column = field.getAnnotation(Column.class);
                    columnMap.put(field.getName(), column.name());

                    // 检查字段是否有 @Id 注解
                    if (field.isAnnotationPresent(Id.class)) {
                        entityInfo.setIdColumn(column.name());
                    }
                }
            }

            entityInfo.setColumnMap(columnMap);

            // 将实体类信息存储到全局映射中
            MapperGlobalStorage.set(javaType.getName(), entityInfo);
        }
    }
}
