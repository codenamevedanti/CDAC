package com.demo.beans;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;


//child class
@Entity
@Table(name="mycompany99")
public class Company {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    private int cid;
    private String cname;
    private String loc;
    
    @OneToOne(mappedBy="company",fetch=FetchType.LAZY)
    private Employee_user euser;
	
    public Company(int cid, String cname, String loc, Employee_user euser) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.loc = loc;
		this.euser = euser;
	}

	public Employee_user getEuser() {
		return euser;
	}

	public void setEuser(Employee_user euser) {
		this.euser = euser;
	}

	public Company() {
		super();
	}

	public Company(int cid, String cname, String loc) {
		super();
		this.cid = cid;
		this.cname = cname;
		this.loc = loc;
	}

	public int getCid() {
		return cid;
	}

	public void setCid(int cid) {
		this.cid = cid;
	}

	public String getCname() {
		return cname;
	}

	public void setCname(String cname) {
		this.cname = cname;
	}

	public String getLoc() {
		return loc;
	}

	public void setLoc(String loc) {
		this.loc = loc;
	}

	@Override
	public String toString() {
		return "Company [cid=" + cid + ", cname=" + cname + ", loc=" + loc + "]";
	}
    
    
    
    
}
