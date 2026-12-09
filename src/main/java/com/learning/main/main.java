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
  
 
	Employee	 e  = new Employee(20, "AYESHA" , "Female", 90000);
		
	EmployeeDao edao = new EmployeeDaoImpl(); 
		
		
		//edao.saveEmployee(e);
		//edao.updateEmployee(e);
		//edao.deleteEmployee(110);

	//edao.printAllEmployee();
//System.out.println(edao.getEmployeeById(10));

	//edao.printEmployeeByName("vikas");
/*
	SELECT * FROM EMPLOYEE WHERE NAME = 'vikas'
Id = 1	 Name = vikas	 Gender = male	 Salary = 80000
Id = 2	 Name = vikas	 Gender = male	 Salary = 80000
Id = 8	 Name = vikas	 Gender = male	 Salary = 80000
congratulation............................
*/
//ek condition ye hki iise krne duplicate bhi a ja ta h resulset se or SQLInjection h kaho ya fir unprepared kaha m
	//ek or hai isma galat object pass krne pr sara data de deta hai 
	//edao.printEmployeeByName("jchfg'or '1=1");
	//ye prepared statement hai 
	//edao.printEmployeeByName("jchfg'or'1=1");wrong dalne pr ab ye ayegaSELECT * FROM EMPLOYEE WHERE NAME = ?

	//edao.printEmployeeByName("vikas");
	
//System.out.println(edao.getAllEmployee());
edao.printAllEmployee();
//edao.insertBatch();

 System.out.println("congratulation............................");
	
	
		
		
		
		
		
		
		
	}

}
