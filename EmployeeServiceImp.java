package com.codegnen.modal;

import java.util.List;

import com.codegnen.modal.EmployeeSevice.EmployeeService;

public class EmployeeServiceImp implements EmployeeService {

	EmployeeDao ed=new EmployeeDaoImp();
	@Override
	public void addEmployee(Employee Emp) {
		ed.save(Emp);

	}

	@Override
	public List<Employee> getAllEmployees() {
		
		return ed.findAll();
	}

	@Override
	public Employee getEmployeeById(int id) throws EmployeeNotFoundException {
		
		return ed.findById(id);
	}

	@Override
	public void updateEmployee(Employee employee) throws EmployeeNotFoundException {
		ed.update(employee);

	}

	@Override
	public void deleteEmployeeById(int id) throws EmployeeNotFoundException {
		ed.deleteId(id);

	}

}
