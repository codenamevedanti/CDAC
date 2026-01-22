package com.demo.test;

import java.util.List;
import java.util.Scanner;

import com.demo.service.EmployeeServiceImpl;
import com.demo.beans.Employee;
import com.demo.service.EmployeeService;

public class EmployeeDataMgmt {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		EmployeeService eservice=new EmployeeServiceImpl();
		int choice;
		do {
			System.out.println("=== Welcome to Employee Management System ===");
			System.out.println("1.Add a  new employee\n 2.Remove a employee\n 3.Display All");
			System.out.println("4.Show all employee in sorted order.\n 5.find by Employee name.");
			System.out.println("6.Save All data\n 7.Exit");
			System.out.println("Enter your Choice:");
			 choice =sc.nextInt();
			 sc.nextLine();
			 
			 switch(choice) {
			 case 1:{
				 System.out.println("Enter employee id:");
				 int eid =sc.nextInt();
				 
				 System.out.println("Enter employee name:");
				  String empName=sc.next();
				 
				 System.out.println("Enter employee role:");
				 String empRole=sc.next();
				  boolean status=eservice.addNewEmployee();
				  if(status) {
					  System.out.println("New Employee added Succesfully.");
				  }
				  else {
					  System.out.println("Employee not added.pleaase try again later.");
				  }
				 
				 
			 }
			 break;
			 
			 case 2:{
				 System.out.println("Enter employee ID to remove.");
				 boolean status=eservice.removeEmployee();
				 if(status) {
					 System.out.println("Employee removed Succesfully.");
				 }
				 else {
					 System.out.println("Empoyee not removed succesfully.");
				 }
				 
			 }
			 break;
			 
			 case 3:{
				 List<Employee> all=eservice.displayAll();
				 all.forEach(System.out::println); 
			 }
			 break;
			 
			 case 4:{
				 List<Employee> sorted=eservice.displaySorted();
				 sorted.forEach(System.out::println); 
			 }
			 break;
			 
			 case 5:{
				 System.out.println("Enetr the employee name to find:");
				 String searchName=sc.nextLine();
				 Employee found=eservice.findByName(searchName);
				 if(found!=null) {
					 System.out.println(found);
				 }
				 else {
					 System.out.println("Employee not found.");
				 }			 
			 }
			 break;
			 
			 case 6:{
				 eservice.saveEmployees();
			 }
			 break;
			 
			 case 7:{
				 System.out.println("Exit");
			 }
			 break;
			 
			 default:{
				 System.out.println("Invalid choice.please try Again");
			 }
			 
				 
			 
			 }
		}
		while(choice!=7);
		 sc.close();
	}

}
