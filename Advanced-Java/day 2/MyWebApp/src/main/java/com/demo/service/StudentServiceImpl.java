package com.demo.service;

import java.util.List;

import com.demo.beans.Student;
import com.demo.dao.StudentDao;
import com.demo.dao.StudentDaoImpl;

public class StudentServiceImpl  implements StudentService {
               private StudentDao sdao;

			public StudentServiceImpl() {
				sdao = new StudentDaoImpl();
			}

			@Override
	public boolean addStudent(Student st) {
				return sdao.save(st);
			}

			@Override
			public List<Student> getAllStudents() {
				// TODO Auto-generated method stub
				return sdao.findAllStudents();
			}
			
			
			
               
               
}
