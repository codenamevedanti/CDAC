package com.demo.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

import com.demo.beans.Employee;
import com.demo.dao.EmployeeDao;
import com.demo.dao.EmployeeDaoImpl;

public class EmployeeServiceImpl  implements EmployeeService {
	
          EmployeeDao odao=new EmployeeDaoImpl();
          
          
        public EmployeeServiceImpl() {
      		super();
      		this.odao=new EmployeeDaoImpl();
      	}

	@Override
	public boolean addNewEmployee() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the employee id:");
		int eid =sc.nextInt();
		
		System.out.println("enter the employee name:");
		String empName =sc.next();
		
		System.out.println("enter the employee Designation:");
		String empRole =sc.next();
		Employee e=new Employee(eid,empName,empRole);
		return odao.save(e);
		
	}

	

	@Override
	public List<Employee> displayAll() {
		return odao.findAll();
		
	}

	@Override
	public List<Employee> displaySorted() {
	    List<Employee> lst = odao.findAll();
	    if (lst == null) {
	        return new ArrayList<>();
	    }
	    lst.sort(Comparator.comparingInt(e -> e.getEid()));
	    return lst;
	}





	@Override
	public Employee findByName(String searchName) {
		
		Object empName = null;
		return odao.findByName(empName);
	}

	@Override
	public void saveEmployees() {
		odao.saveAllToFile("employees.data");
		
		
	}


	@Override
	public boolean removeEmployee(int eid) {
		return odao.remove(eid);
	}

	@Override
	public boolean removeEmployee() {
		// TODO Auto-generated method stub
		return false;
	}

}
