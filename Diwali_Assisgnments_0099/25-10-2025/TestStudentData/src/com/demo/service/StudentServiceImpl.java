package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public class StudentServiceImpl  implements  StudentService{

	@Override
	public void validateAndCalculate(Student s) throws AttendanceException {
	
		if(s.getAttendance_percentage()<60) {
			throw new AttendanceException("Attendace below 60 % for " +s.getSname());
		}
		s.calculateGrade();
	}

	@Override
	public List<Student> sortByAttendanceDesc(List<Student> lst) {
		lst.sort((s1,s2) ->Double.compare(s2.getAttendance_percentage(),s1.getAttendance_percentage()));
		return lst;
	}

}
