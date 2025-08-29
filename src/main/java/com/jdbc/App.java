package com.jdbc;

import java.sql.SQLException;

import com.jdbc.dao.Service;
import com.jdbc.daoImpl.ServiceImpl;
import com.jdbc.entity.Employee;

public class App 
{
    public static void main( String[] args ) throws SQLException
    {
       
    	Service ser = new ServiceImpl();
//    	
//         ser.createTable();
//    	
//    	ser.inserRec(new Employee(1, "abc", 32000, "IT", "developer"));
    	
    	ser.readRecords();

    }
}
