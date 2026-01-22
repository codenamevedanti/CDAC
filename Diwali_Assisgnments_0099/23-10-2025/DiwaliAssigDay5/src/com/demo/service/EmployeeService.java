package com.demo.service;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeService {

	boolean addNewEmployee();

	List<Employee> displayAll();

	List<Employee> displaySorted();

	Employee findByName(String searchName);

	void saveEmployees();

	boolean removeEmployee();

	boolean removeEmployee(int eid);

}
