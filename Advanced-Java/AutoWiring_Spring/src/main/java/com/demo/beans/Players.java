package com.demo.beans;

public class Players {
     private int pid;
     private String pname;
     private String sport;
     private int score;
     private Account acc;
	 public Account getAcc() {
		return acc;
	}
	 public void setAcc(Account acc) {
		 this.acc = acc;
	 }
	 public Players() {
		super();
	 }
	 public Players(int pid, String pname, String sport, int score) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.sport = sport;
		this.score = score;
	 }
	 
	 public Players(int pid, String pname, String sport, int score, Account acc) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.sport = sport;
		this.score = score;
		this.acc = acc;
	}
	 public int getPid() {
		 return pid;
	 }
	 public void setPid(int pid) {
		 this.pid = pid;
	 }
	 public String getPname() {
		 return pname;
	 }
	 public void setPname(String pname) {
		 this.pname = pname;
	 }
	 public String getSport() {
		 return sport;
	 }
	 public void setSport(String sport) {
		 this.sport = sport;
	 }
	 public int getScore() {
		 return score;
	 }
	 public void setScore(int score) {
		 this.score = score;
	 }
	 @Override
	public String toString() {
		return "Players [pid=" + pid + ", pname=" + pname + ", sport=" + sport + ", score=" + score + ", acc=" + acc
				+ "]";
	}
     
     
}
