package com.demo.beans;

import java.time.LocalDate;
import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;


@Entity
@Table(name="sports")
public class Sport {
	@Id
      private int  sid;
      private String sname;
      private LocalDate matchdate;
      @ManyToMany(mappedBy="sset")
      Set<Players> pset;
	  
    
	public Sport() {
		super();
	}

	public Sport(int sid, String sname, LocalDate matchdate) {
		super();
		this.sid = sid;
		this.sname = sname;
		this.matchdate = matchdate;
	}
	 public Sport(int sid, String sname, LocalDate matchdate, Set<Players> pset) {
			super();
			this.sid = sid;
			this.sname = sname;
			this.matchdate = matchdate;
			this.pset = pset;
		}

//	public Sport(int sid2, String sname2, String matchdate2) {
//		// TODO Auto-generated constructor stub
//	}

	public int getSid() {
		return sid;
	}

	public Set<Players> getPset() {
		return pset;
	}

	public void setPset(Set<Players> pset) {
		this.pset = pset;
	}

	public void setSid(int sid) {
		this.sid = sid;
	}

	public String getSname() {
		return sname;
	}

	public void setSname(String sname) {
		this.sname = sname;
	}

	public LocalDate getMatchdate() {
		return matchdate;
	}



	public void setMatchdate(LocalDate matchdate) {
		this.matchdate = matchdate;
	}



	@Override
	public String toString() {
		return "Sport [sid=" + sid + ", sname=" + sname + ", matchdate=" + matchdate + "]";
	}
	
	
      
      
      
      
}
