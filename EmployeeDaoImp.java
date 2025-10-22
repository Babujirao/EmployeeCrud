package com.codegnen.modal;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDaoImp implements EmployeeDao {

	@Override
	public void save(Employee employee) {
		String sql = "insert into Employee(id,name,department,salary) where(?,?,?,?)";
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement pt = conn.prepareStatement(sql)) {
			pt.setInt(1, employee.getId());
			pt.setString(2, employee.getName());
			pt.setString(3, employee.getDepartment());
			pt.setDouble(4, employee.getSalary());
		    pt.executeUpdate();
			System.out.println("employee saved : " + employee);

		} catch (SQLException e) {
			System.out.println("save failed : " + e.getMessage());
		}

	}

	@Override
	public List<Employee> findAll() {
		String sql = "select*from employees";
		List<Employee> emp = new ArrayList<>();
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement pt = conn.prepareStatement(sql)) {
			ResultSet rs = pt.executeQuery();
			while (rs.next()) {
				emp.add(new Employee(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4)));
			}
		} catch (SQLException e) {
			System.out.println("fetch all records failed : " + e.getMessage());
		}

		return emp;
	}

	@Override
	public Employee findById(int id) throws EmployeeNotFoundException {
		String sql="select*from employee where id=?";
		Employee em=null;
		try (Connection conn = DBConnectionUtil.getConnection(); PreparedStatement pt = conn.prepareStatement(sql)) {
			pt.setInt(1, id);
			ResultSet rs = pt.executeQuery();
			if(rs.next()) {
				 em=new Employee(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDouble(4));
			}
				else {
					throw new EmployeeNotFoundException("Employee with ID " + id + " not found.");
				}
		} catch (SQLException e) {
			System.out.println("DataBase Error : " + e.getMessage());
		}
		
		return em;
	}

	@Override
	public void update(Employee employee) throws EmployeeNotFoundException {
		String sql="update Employees set name=?,department=?,salary=? where id=?";
		boolean notfound=true;
		List<Employee>list=findAll();
		for(Employee em:list) {
			if(em.getId()==employee.getId()) {
				notfound=false;
				try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
					
					
					ps.setString(1,employee.getName());
					ps.setString(2,employee.getDepartment());
					ps.setDouble(3,employee.getSalary());
					ps.setInt(4,employee.getId());
					ps.executeUpdate();
					System.out.println("Employee updated :"+employee);
					break;
					
				} catch (SQLException e) {
					
					System.out.println("save failed :"+e.getMessage());
				}
				
			}
			
				
		}
			if(notfound) {
				throw new EmployeeNotFoundException("Employee with ID " + employee.getId() + " not found.");
			}
		
		
		
	}

	@Override
	public void deleteId(int id) throws EmployeeNotFoundException {
	

		
		String sql="delete from Employees where id=?";
	
	List<Employee>list=findAll();
	boolean notfound=true;
	for(Employee em:list) {
		System.out.println(em.getId());
		if(em.getId()==id) {
			try(Connection con=DBConnectionUtil.getConnection();PreparedStatement ps=con.prepareStatement(sql)){
				
				
				
				ps.setInt(1,id);
				ps.executeUpdate();
				System.out.println("Employee Deleted :"+em);
				list.remove(em);
				notfound=false;
				break;
				
			} catch (SQLException e) {
				
				System.out.println("save failed :"+e.getMessage());
			}
			
		}
			
	}
	if(notfound) {
		throw new EmployeeNotFoundException("Employee with ID " +id + " not found.");
	}
	
}

}
