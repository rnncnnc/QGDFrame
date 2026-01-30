package vqt.qinge.dataframe.component;


import vqt.qinge.dataframe.annotation.Column;
import vqt.qinge.dataframe.annotation.Entity;
import vqt.qinge.dataframe.annotation.Table;
import vqt.qinge.dataframe.entity.EntityInfo;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.context.annotation.ClassPathScanningCandidateComponentProvider;
import org.springframework.core.type.filter.AnnotationTypeFilter;
import org.springframework.stereotype.Component;

import java.lang.reflect.Field;
import java.util.HashMap;

/**
 * @Data: 2026/1/27 18:26
 * @Author: rnncnnc
 * @Description: 实体扫描器组件
 */

@Component
public class EntityScanner {

    @PostConstruct
    public void init() {
        // 扫描所有类路径下带有@Entity注解的类
        scanAllClassesWithAnnotation();
    }

    /**
     * 扫描类路径下所有带有指定注解的类（包括非Spring管理的类）
     */
    public void scanAllClassesWithAnnotation() {
        // 使用ClassPathScanningCandidateComponentProvider扫描所有类
        ClassPathScanningCandidateComponentProvider scanner =
                new ClassPathScanningCandidateComponentProvider(false); // false表示不注册默认过滤器

        // 添加自定义注解过滤器
        scanner.addIncludeFilter(new AnnotationTypeFilter(Entity.class));

        // 扫描所有包
        for (BeanDefinition beanDefinition : scanner.findCandidateComponents("")) {
            try {
                Class<?> clazz = Class.forName(beanDefinition.getBeanClassName());

                // 将实体类信息存储到全局映射中
                saveEntityInfo(clazz);
            } catch (ClassNotFoundException e) {
                // 处理异常
                e.printStackTrace();
            }
        }
    }

    /**
     * 保存实体类信息到全局映射中
     * @param clazz 实体类
     */
    private void saveEntityInfo(Class<?> clazz) {
        EntityInfo entityInfo = new EntityInfo();
        // 检查类是否有 @Table 注解,如果有,则将表名存储到全局映射中
        if (clazz.isAnnotationPresent(Table.class)) {
            Table table = clazz.getAnnotation(Table.class);
            entityInfo.setTableName(table.value());
        }

        HashMap<String, String> columnMap = new HashMap<>();
        // 遍历类的所有字段
        Field[] declaredFields = clazz.getDeclaredFields();
        for (Field field : declaredFields) {
            // 检查字段是否有 @Column 注解
            if (field.isAnnotationPresent(Column.class)) {
                Column column = field.getAnnotation(Column.class);
                columnMap.put(field.getName(), column.value());
            }
        }

        entityInfo.setColumnMap(columnMap);

        // 将实体类信息存储到全局映射中
        MapperGlobalStorage.set(clazz.getName(), entityInfo);
    }
}
