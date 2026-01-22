package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	

	boolean addStudent(Student st);

	List<Student> getAllStudents();

}
