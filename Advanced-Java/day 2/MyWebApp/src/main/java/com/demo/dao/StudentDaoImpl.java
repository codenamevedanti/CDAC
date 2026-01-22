package com.demo.dao;
import java.util.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import com.demo.beans.MyUser;
import com.demo.beans.Student;

public class StudentDaoImpl  implements StudentDao {
	static Connection conn =null;
	static PreparedStatement seluser,instud,findall;
	static {
		try {
			conn=DBUtil.getMyConnection();
			seluser=conn.prepareStatement("select uname,emailid,password from MyUser where uname=? and password=?");
			instud=conn.prepareStatement("insert into Student values(?,?,?,?,?)");
			findall=conn.prepareStatement("select *from Student");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public MyUser checkUser(String uname, String pass) {
		try {
			seluser.setString(1, uname);
			seluser.setString(2, pass);
			ResultSet rs=seluser.executeQuery();
			if(rs.next()) {
				MyUser user=new MyUser(rs.getString(1),rs.getInt(2),rs.getString(3));
				return user;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	
	}

	@Override
	public boolean save(Student st) {
		try {
			instud.setInt(1, st.getStudentId());
			instud.setString(2, st.getName());
			instud.setInt(3, st.getRnk());
			instud.setString(4, st.getEnamilId());
			instud.setString(5, st.getUsername());
			int n=instud.executeUpdate();
			return n>0;
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public List<Student> findAllStudents() {
		List<Student> slist=new ArrayList<>();
		try {
			ResultSet rs=findall.executeQuery();
			while(rs.next()) {
				slist.add(new Student(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getString(4),rs.getString(5)));
			}
			return slist;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	}


