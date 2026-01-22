package com.demo.dao;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Employee;

public class EmployeeDaoImpl  implements EmployeeDao {
	static List <Employee> lst;
	static {
		lst=new ArrayList<>();
	}

	@Override
	public boolean save(Employee e) {
		for(Employee emp:lst) {
			if(emp.getEid() == e.getEid()) {
				System.out.println("Employee witj id"+e.getEid()+"already exists");
				return false;
			}
		}
		lst.add(e);
		System.out.println("Employee Saved succesfully." +e);
		return true;
		
	}

	@Override
	public List<Employee> findAll() {
		
		return lst;
	}

	@Override
	public Employee findByName(Object empName) {
		for(Employee e:lst) {
			if(e.getEmpName().equalsIgnoreCase((String) empName))
				return e;
		}
		return null;
	}

	@Override
	public void saveAllToFile(String filename) {
	    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
	        oos.writeObject(lst);  // Serialize and write the complete list to file
	        System.out.println("All Employees have been saved successfully to file: " + filename);
	    } catch (Exception e) {
	        System.out.println("Error while saving employees: " + e.getMessage());
	    }
	}
	
	public void addNewEmployee(Employee e) {
		lst.add(e);
	}
	
	

	@Override
	public boolean remove(int eid) {
		return lst.removeIf(e -> e.getEid()==eid);	
		}
	
	public void displayAll() {
        if (lst.isEmpty()) {
            System.out.println("No employees available.");
            return;
        }

        System.out.println("\nAll Employees:");
        for (Employee e : lst) {
            System.out.println(e);
        }
    }
	


}
