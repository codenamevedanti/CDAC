package com.demo.service;

import java.util.List;

import com.demo.beans.Student;
import com.demo.dao.*;

public class StudentServiceImpl implements StudentService{
	private StudentDao sdao;
	public StudentServiceImpl() {
		sdao = new StudentDaoImpl();
	}

	@Override
	public List<Student> getAllStudents() {
		
		return sdao.findStudents();
	}

	@Override
	public boolean addStudent(Student s) {
		return sdao.save(s);
	}

	@Override
	public boolean removeStudent(int studentID) {
		return sdao.deleteStudentById(studentID);
	}

}
