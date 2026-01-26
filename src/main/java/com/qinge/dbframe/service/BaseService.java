package com.qinge.dbframe.service;

import com.qinge.dbframe.query.Query;

import java.util.List;


public interface BaseService<T>   {


	/**
	 * 获取所有数据
	 * @param query
	 * @return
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