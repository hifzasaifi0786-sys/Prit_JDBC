package com.learning.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import com.learning.entity.Employee;



public class EmployeeDaoImpl implements EmployeeDao {

	public static final String INSERT_QUERY = "INSERT INTO EMPLOYEE (ID, NAME, GENDER, SALARY) VALUES (%d, '%s', '%s', %d)";
	
	public static final String UPDATE_QUERY = "UPDATE EMPLOYEE SET NAME = '%s', SALARY = %d WHERE ID = %d";
	
	public static final String DELETE_QUERY = "DELETE FROM EMPLOYEE WHERE ID =   %d";
	
	
	
	
	
	private static Connection connection;
	
	static {
	
		try {
		
		connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/ducat","root","saifi");
		} catch (SQLException e) {
			// TODO: handle exception
		}}
	
	
	
	
	
	@Override
	public void saveEmployee(Employee employee) {
	
		try(Statement statement = connection.createStatement()){
			 
			statement.executeUpdate(String.format(INSERT_QUERY, employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));
		
			System.err.println(String.format(INSERT_QUERY, employee.getId(),employee.getName(),employee.getGender(),employee.getSalary()));
			
			
			
		}catch(SQLException e) {
		e.printStackTrace();
		
	}}

	@Override
	public void updateEmployee(Employee employee) throws SQLException {

		Statement statement = connection.createStatement();
		
		statement.executeUpdate(String.format(UPDATE_QUERY, employee.getName(),employee.getSalary(),employee.getId()));
		
		System.err.println(String.format(UPDATE_QUERY, employee.getName(),employee.getSalary(),employee.getId()));
		
	}

	@Override
	public void deleteEmployee(int id) {
	 
		try(Statement statement = connection.createStatement()){
			 
			statement.executeUpdate(String.format(DELETE_QUERY,id));
		
			System.err.println(String.format(DELETE_QUERY,id));
			
			
			
		}catch(SQLException e) {
		e.printStackTrace();
		
		
		}
		
		
	}

	@Override
	public Employee getEmployeeById(int id) throws SQLException {
		
		Statement statement = connection.createStatement();

		ResultSet resultSet = 	statement.executeQuery("SELECT * FROM EMPLOYEE WHERE ID =  " +id);

System.err.println("SELECT * FROM EMPLOYEE WHERE ID =  " +id);		
//loop lagaya bt hmein print nhi emplyee object retun krne h toh object create krle		
	
Employee e = new Employee();

while (resultSet.next()) {

//ek no arg cons	kyuki hm database se data lyenge or woh set krenge
// or runtime pr set krne k liye setters kaam atae hai
//1 row k liye 	
	e.setId(resultSet.getInt(1));
	e.setName(resultSet.getString(2));
	e.setGender(resultSet.getString(3));
	e.setSalary(resultSet.getInt(4));
	
	
	
}
	
		
		return e;
	}

	@Override
	// ye result set hai  
	
	
	public void printAllEmployee()throws SQLException {
	
		Statement statement = connection.createStatement();
		
	ResultSet resultSet = 	statement.executeQuery("SELECT * FROM EMPLOYEE");
		//ye hmein result set retun krta hai hmein usse store krne  k liye ek variable lena pdega
		//result naamk var by import se
		
		System.err.println("SELECT * FROM EMPLOYEE");
		// whileloop lagayenge traversal k liye yum na resultset ka next call kro jb tk woh trur deta rahe 
		//tum chalate rhna andr kuch nhi krenge bs thoda sa formatingg krenge
		//hm chate yaha prin hi id woh id jo resultset return krega
		//to hm resultset se .getInt(1) call kra le or bole 1 phle wale column ka data chahiye
		// slash/t bole toh ek tab ka space
		
		
		
		
		while (resultSet.next()) {
		
		System.out.println("Id = "+resultSet.getInt(1)+"\t Name = "+resultSet.getString(2)+"\t Gender = "+resultSet.getString(3)+"\t Salary = "+resultSet.getInt(4));	
			
		}
		
		
	}

	@Override
	public List<Employee> getAllEmployee() {
		// TODO Auto-generated method stub
		return null;
	}

	
	
	
	
	
	
	
	
	
	
	@Override
	public void printEmployeeByName(String name)throws SQLException {
		//edao.printEmployeeByName("jchfg or '1=1");
		
		Statement statement =  connection.createStatement();
		
		ResultSet resultSet = statement.executeQuery("SELECT * FROM EMPLOYEE WHERE NAME ='" + name + "'");
		
		System.err.println("SELECT * FROM EMPLOYEE WHERE NAME = '" + name + "'");
		
		while (resultSet.next()) {
		System.out.println("Id = "+resultSet.getInt(1)+"\t Name = "+resultSet.getString(2)+"\t Gender = "+resultSet.getString(3)+"\t Salary = "+resultSet.getInt(4));
			
			
			
		}
		
		
	}

}
