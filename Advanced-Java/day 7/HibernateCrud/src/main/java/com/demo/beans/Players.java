package com.demo.beans;

import java.util.Set;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name="Players")
public class Players {
	@Id
      private int pid;
      private String pname;
      private int score;
      @ManyToMany(fetch=FetchType.EAGER)
      @JoinTable(name="playerscore",
                   joinColumns=@JoinColumn(name="pid"),
                   inverseJoinColumns=@JoinColumn(name="sid")
                     )
      Set<Sport> sset;
      
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public Set<Sport> getSset() {
		return sset;
	}
	public void setSset(Set<Sport> sset) {
		this.sset = sset;
	}
	public Players() {
		super();
	}
	public Players(int pid, String pname, int score) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.score =score;
	}
	
	public Players(int pid, String pname, int score, Set<Sport> sset) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.score = score;
		this.sset = sset;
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
	public int getscore() {
		return score;
	}
	public void setscore(int score) {
		this.score = score;
	}
	@Override
	public String toString() {
		return "Players [pid=" + pid + ", pname=" + pname + ", score=" + score+ "]";
	}
      
      
}
