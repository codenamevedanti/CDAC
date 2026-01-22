package com.demo.beans;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="faculty12")
public class Faculty {
	@Id
   private int fid;
   private String fname;
   private String skills;
   @ManyToMany(mappedBy="fset",cascade=CascadeType.ALL)
   Set<Course> cset;

   

public Faculty(int fid, String fname, String skills, Set<Course> cset) {
	super();
	this.fid = fid;
	this.fname = fname;
	this.skills = skills;
	this.cset = cset;
}

public Faculty(int fid, String fname, String skills) {
	super();
	this.fid = fid;
	this.fname = fname;
	this.skills = skills;
}

public int getFid() {
	return fid;
}

public Set<Course> getCset() {
	return cset;
}

public void setCset(Set<Course> cset) {
	this.cset = cset;
}

public void setFid(int fid) {
	this.fid = fid;
}

public String getFname() {
	return fname;
}

public void setFname(String fname) {
	this.fname = fname;
}

public String getSkills() {
	return skills;
}

public void setSkills(String skills) {
	this.skills = skills;
}

@Override
public String toString() {
	return "Faculty [fid=" + fid + ", fname=" + fname + ", skills=" + skills + "]";
}
   
    
   
}
