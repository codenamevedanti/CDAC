package com.demo.beans;

public class Employee {
      private int eid;
      private String empName;
      private String empRole;
	  
      public Employee() {
		this.empRole="Trainee";
	  }


	  public Employee(int eid, String empName, String empRole) {
		super();
		this.eid = eid;
		this.empName = empName;
		this.empRole = empRole;
	}

	  public int getEid() {
		  return eid;
	  }

	  public void setEid(int eid) {
		  this.eid = eid;
	  }

	  public String getEmpName() {
		  return empName;
	  }

	  public void setEmpName(String empName) {
		  this.empName = empName;
	  }

	  public String getEmpRole() {
		  return empRole;
	  }

	  public void setEmpRole(String empRole) {
		  this.empRole = empRole;
	  }

	  @Override
	  public String toString() {
		return "Employee [eid=" + eid + ", empName=" + empName + ", empRole=" + empRole + "]";
	  }
      
      
      
}
