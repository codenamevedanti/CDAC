package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import com.demo.beans.Student;

public class StudentDaoImpl implements StudentDao{
  static Connection conn=null;
  static PreparedStatement selstudent,insStud,delstud;
  static {
	  conn=DBUtil.getMyConnection();
	  try {
		  selstudent=conn.prepareStatement("select * from student");
		  insStud=conn.prepareStatement("insert into Student values(?,?,?,?,?)");
		  delstud=conn.prepareStatement("delete from student where studentID=?");
		  
	  }catch(SQLException e) {
		  e.printStackTrace();
	  }
  }
@Override
public List<Student> findStudents() {
	List<Student> slst= new ArrayList<>();
	try {
	ResultSet rs=selstudent.executeQuery();
	while(rs.next()) {
		slst.add(new Student(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getString(4),rs.getString(5)));
	}
}catch(SQLException e) {
	e.printStackTrace();
}
return slst;


	
}
@Override
public boolean save(Student s) {
	try {
		insStud.setInt(1, s.getStudentId());
		insStud.setString(2,s.getName());
		insStud.setInt(3,s.getRnk());
		insStud.setString(4,s.getEnamilId());
		insStud.setString(5,s.getUsername());
		
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return false;
	
}
@Override
public boolean deleteStudentById(int studentID) {
	try {
		delstud.setInt(1, studentID);
		int s=delstud.executeUpdate();
		return s>0;
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return false;
}



 

}
