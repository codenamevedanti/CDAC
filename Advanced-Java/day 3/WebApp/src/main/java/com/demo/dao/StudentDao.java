package com.demo.dao;

import java.util.List;

import com.demo.beans.Student;

public interface StudentDao {

	List<Student> findStudents();

	boolean save(Student s);

	boolean deleteStudentById(int studentID);

}
