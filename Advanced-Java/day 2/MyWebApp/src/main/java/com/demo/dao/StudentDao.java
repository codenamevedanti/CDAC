package com.demo.dao;

import java.util.List;

import com.demo.beans.MyUser;
import com.demo.beans.Student;

public interface StudentDao {

	MyUser checkUser(String uname, String pass);

	boolean save(Student st);

	List<Student> findAllStudents();

}
