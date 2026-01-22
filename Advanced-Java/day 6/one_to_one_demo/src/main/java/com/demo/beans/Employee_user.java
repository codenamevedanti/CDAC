package com.demo.beans;



import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;

//parent class.

@Table(name="euser1")
@Entity
public class Employee_user {
	@Id
   private  int uid;
    private String uname;
    private int mob;
    @OneToOne(fetch=FetchType.LAZY,cascade=CascadeType.ALL)
    @JoinColumn(name="cid")
   private Company company;
    
	public Employee_user() {
		super();
	}
	
	public Employee_user(int uid, String uname, int mob) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.mob = mob;
	}
public Employee_user(int uid, String uname, int mob, Company company) {
		super();
		this.uid = uid;
		this.uname = uname;
		this.mob = mob;
		this.company = company;
	}

	
	public int getUid() {
		return uid;
	}
	public void setUid(int uid) {
		this.uid = uid;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public int getMob() {
		return mob;
	}
	public void setMob(int mob) {
		this.mob = mob;
	}
	
	@Override
	public String toString() {
		return "Employee_user [uid=" + uid + ", uname=" + uname + ", mob=" + mob + "]";
	}
	
	
    
   
    
}
