package com.codegnen.modal;
import java.util.List;
public interface EmployeeDao {
 void save (Employee employee);
 List<Employee> findAll();
 Employee findById(int id)throws EmployeeNotFoundException;
 void update (Employee employee)throws EmployeeNotFoundException;
 void deleteId(int id)throws EmployeeNotFoundException;
 
	 
 }

