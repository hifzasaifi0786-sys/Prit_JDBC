package com.learning.dao;

import java.sql.SQLException;
import java.util.List;

import com.learning.entity.Employee;

public interface EmployeeDao {

public void saveEmployee(Employee employee);
	
public void updateEmployee(Employee employee)throws SQLException;

public void deleteEmployee(int id);

public Employee getEmployeeById(int id)throws SQLException;
	
public void printAllEmployee()throws SQLException;

public void printEmployeeByName(String name)throws SQLException;

List<Employee> getAllEmployee() throws SQLException;


// public List<Employee> getAllEmployee();
//means table m kitne bhi list of employee ho skte h sbko woh return kr dega 



public void insertBatch() throws SQLException; ;	
	
	
	
}
