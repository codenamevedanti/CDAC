package com.demo.service;

import java.util.List;

import com.demo.beans.Student;

public interface StudentService {

	void validateAndCalculate(Student s) throws AttendanceException;

	List<Student> sortByAttendanceDesc(List<Student> loaded);

}
