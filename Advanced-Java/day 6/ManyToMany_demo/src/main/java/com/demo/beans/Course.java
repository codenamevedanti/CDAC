package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="course12")

public class Course {
	@Id
   private int cid;
   private String cname;
   private int duration;
   private String cfaculty;
   @ManyToMany
   Set<Faculty> fset;

   public Set<Faculty> getFset() {
	return fset;
}

public void setFset(Set<Faculty> fset) {
	this.fset = fset;
}

public Course() {
	super();
    }

public Course(int cid, String cname, int duration, String cfaculty, Set<Faculty> fset) {
	super();
	this.cid = cid;
	this.cname = cname;
	this.duration = duration;
	this.cfaculty = cfaculty;
	this.fset = fset;
}

public Course(int cid, String cname, int duration, String cfaculty) {
	super();
	this.cid = cid;
	this.cname = cname;
	this.duration = duration;
	this.cfaculty = cfaculty;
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

public int getDuration() {
	return duration;
}

public void setDuration(int duration) {
	this.duration = duration;
}

public String getFaculty() {
	return cfaculty;
}

public void setFaculty(String faculty) {
	this.cfaculty = faculty;
}

@Override
public String toString() {
	return "Course [cid=" + cid + ", cname=" + cname + ", duration=" + duration + ", Faculty=" + cfaculty + "]";
}
   
   
   
   
   
   
   
}
