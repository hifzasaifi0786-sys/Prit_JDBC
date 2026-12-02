package com.learning.main;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.learning.dao.EmployeeDao;
import com.learning.dao.EmployeeDaoImpl;
import com.learning.entity.Employee;

public class main {

	//private static Connection connection;

	public static void main(String[] args) throws SQLException {
		
	//   jdbc:mysql//localhost:3306/ducat	
		
		
		
	/*//ye step 1 hai with try catch k saath ayega 
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","saifi");
	
	Statement stmt = connection.createStatement();
	stmt.executeUpdate ("insert into employee(id,name,gender,salary) values(1,'vikas','male',80000)");
	
	System.err.println ("insert into employee(id,name,gender,salary) values(1,'vikas','male',80000)");
	System.out.println ("congrats..................................");
	*/
	//or ye step 2 hai 
		/*
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","saifi");
		
 connection.createStatement().executeUpdate ("insert into employee(id,name,gender,salary) values(8,'vikas','male',80000)");
	
 */
 //ye step 3 hai lengthy ki wajah se
		//DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","saifi").createStatement().executeUpdate ("insert into employee(id,name,gender,salary) values(11,'Akash','male',80000)");
  
 
	Employee	 e  = new Employee(13, "Fatima" , "Female", 90000);
		
	EmployeeDao edao = new EmployeeDaoImpl(); 
		
		
		//edao.saveEmployee(e);
		//edao.updateEmployee(e);
		//edao.deleteEmployee(6);
		//edao.printAllEmployee();
System.out.println(edao.getEmployeeById(10));
	
	
 System.out.println("congratulation............................");
	
	
		
		
		
		
		
		
		
	}

}
