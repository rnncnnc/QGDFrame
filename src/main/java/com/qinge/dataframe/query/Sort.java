package com.qinge.dataframe.query;

import java.lang.String;


public class Sort  {


	/**
	 * 排序字段  表示依据哪一个字段进行排序 id name..
	 */
	private String column;


	/**
	 * 正序倒序 asc desc
	 */
	private String order;


	public Sort() {
	}

	public Sort(String column, String order) {
		this.column = column;
		this.order = order;
	}

	public void setColumn(String column) {
		this.column = column;
	}

	public String getColumn() {
		return this.column;
	}

	public void setOrder(String order) {
		this.order = order;
	}

	public String getOrder() {
		return this.order;
	}
}