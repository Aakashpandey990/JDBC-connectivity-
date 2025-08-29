package com.jdbc.daoImpl;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLSyntaxErrorException;
import java.sql.Statement;

import com.jdbc.connectionProvider.ConnectionProvide;
import com.jdbc.dao.Service;
import com.jdbc.entity.Employee;

public class ServiceImpl implements Service {

	private Connection c = null;

	@Override
	public void createTable() throws SQLException {
		c = ConnectionProvide.getJdbcConn();

		Statement st = c.createStatement();

		try {
			boolean res = st.execute(
					"CREATE TABLE employeeRec(empid int primary key, empName varchar(20) not null, salary double, department varchar(15), deg varchar(10))");
			if (!res)
				System.out.println("table created successfully");
		} catch (SQLSyntaxErrorException e) {
			System.out.println(e.toString());
		}
	}

	@Override
	public int inserRec(Employee e) {
		int res=0;
		try {
			c = ConnectionProvide.getJdbcConn();
			PreparedStatement psmt = c.prepareStatement("insert into employeerec values(?,?,?,?,?)");
			psmt.setInt(1, e.getId());
			psmt.setString(2, e.getName());
			psmt.setDouble(3, e.getSalary());
			psmt.setString(4, e.getDept());
			psmt.setString(5, e.getDeg());
			
			try {
				res = psmt.executeUpdate();
				if(res>=1)
					System.out.println("record added successfully");
			} catch (SQLIntegrityConstraintViolationException e2) {
				System.out.println(e2.getMessage());
			}
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		return res;
	}
	
	 public void readRecords() {
	       
	        try {
	        	c = ConnectionProvide.getJdbcConn();
	        	Statement st=c.createStatement();
	        	ResultSet resultset;
				resultset=st.executeQuery("SELECT * FROM employeerec");
	        		 
				System.out.println("employeerec");
	            

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	
}
