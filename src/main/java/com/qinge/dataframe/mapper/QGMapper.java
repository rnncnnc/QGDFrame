package com.qinge.dataframe.mapper;

import com.qinge.dataframe.provider.DeleteSqlProvider;
import com.qinge.dataframe.provider.InsertSqlProvider;
import com.qinge.dataframe.provider.SelectSqlProvider;
import com.qinge.dataframe.provider.UpdateSqlProvider;
import com.qinge.dataframe.query.Query;
import org.apache.ibatis.annotations.*;

import java.util.List;


/**
* @Data: 2026/01/06 18:24
* @Author: Lc
* @Description:
*/

@Mapper
public interface QGMapper<T> {

	/**
	 * 查找所有数据
     * @param query
     * @return
	 */
    @SelectProvider(
                type = SelectSqlProvider.class,
                method = "select"
    )
    List<T> select(Query<T> query);

	/**
	 * 根据条件查询数据的第一条记录
	 * @param query
	 * @return
	 */
    @SelectProvider(
                type = SelectSqlProvider.class,
                method = "selectOne"
    )
	T selectOne(Query<T> query);

    /**
     * 插入数据
     * @param entity
     */
    @InsertProvider(
            type = InsertSqlProvider.class,
            method = "insert"
    )
    void insert(T entity);

    /**
     * 批量插入数据
     * @param entityList
     */
    @InsertProvider(
            type = InsertSqlProvider.class,
            method = "insertBatch"
    )
    void insertBatch(List<T> entityList);

    /**
     * 更新数据
     * @param query
     * @param entity
     */
    @UpdateProvider(
            type = UpdateSqlProvider.class,
            method = "update"
    )
    void update(Query<T> query, T entity);

    /**
     * 删除数据
     * @param query
     */
    @DeleteProvider(
            type = DeleteSqlProvider.class,
            method = "delete"
    )
    void delete(Query<T> query);
}