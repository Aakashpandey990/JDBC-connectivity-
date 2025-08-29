package com.jdbc.dao;

import java.sql.SQLException;

import com.jdbc.entity.Employee;

public interface Service {
	void createTable() throws SQLException;
	
	int inserRec(Employee e);

	void readRecords();
}
