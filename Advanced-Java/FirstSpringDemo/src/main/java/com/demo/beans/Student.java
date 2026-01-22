package com.demo.beans;

public class Student {
      private int rollno;
      private String sname;
      private int marks;
      private String skill;
      private Intro intro;
      
      
	  public Intro getIntro() {
		return intro;
	}


	  public void setIntro(Intro intro) {
		  this.intro = intro;
	  }


	  public Student() {
		super();
	}


	  public Student(int rollno, String sname, int marks, String skill) {
		super();
		this.rollno = rollno;
		this.sname = sname;
		this.marks = marks;
		this.skill = skill;
	  }


	  public int getRollno() {
		  return rollno;
	  }


	  public void setRollno(int rollno) {
		  this.rollno = rollno;
	  }


	  public String getSname() {
		  return sname;
	  }


	  public void setSname(String sname) {
		  this.sname = sname;
	  }


	  public int getMarks() {
		  return marks;
	  }


	  public void setMarks(int marks) {
		  this.marks = marks;
	  }


	  public String getSkill() {
		  return skill;
	  }


	  public void setSkill(String skill) {
		  this.skill = skill;
	  }


	  @Override
	public String toString() {
		return "Student [rollno=" + rollno + ","
				+ " sname=" + sname + ", "
				+ "marks=" + marks + ","
				+ " skill=" + skill + ", "
				+ "intro="
				+ intro + "]"+
				"|Message"+intro.Introduction();
	}
      
	  
      
}
