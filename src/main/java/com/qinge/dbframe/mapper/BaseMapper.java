package com.qinge.dbframe.mapper;

import com.qinge.dbframe.query.Query;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;


/**
* @Data: 2026/01/06 18:24
* @Author: Lc
* @Description:
*/

@Mapper
public interface BaseMapper<T> {

	/**
	 * 查找所有数据
	 */
    List<T> select(Query<T> query);

	/**
	 * 根据条件查询数据的第一条记录
	 * @param query
	 * @return
	 */
	T selectOne(Query<T> query);

    /**
     * 插入数据
     * @param entity
     */
    void insert(T entity);

    /**
     * 更新数据
     * @param query
     * @param entity
     */
    void update(Query<T> query, T entity);

    /**
     * 删除数据
     * @param query
     */
    void delete(Query<T> query);
}