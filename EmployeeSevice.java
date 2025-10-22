package com.codegnen.modal;
import java.util.List;
public class EmployeeSevice {
	
	public interface EmployeeService {
			
		void addEmployee(Employee Emp);
		List<Employee> getAllEmployees();
		Employee getEmployeeById(int id) throws EmployeeNotFoundException;
		void updateEmployee(Employee employee) throws EmployeeNotFoundException;
		void deleteEmployeeById(int id)throws EmployeeNotFoundException;
	}
}
