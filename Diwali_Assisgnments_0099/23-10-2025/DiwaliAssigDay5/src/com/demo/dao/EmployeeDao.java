package com.demo.dao;

import java.util.List;

import com.demo.beans.Employee;

public interface EmployeeDao {

	boolean save(Employee e);

	List<Employee> findAll();

	Employee findByName(Object empName);

	void saveAllToFile(String string);

	boolean remove(int eid);

}
