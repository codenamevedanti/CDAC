package com.demo.test;

import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Student;
import com.demo.dao.StudentDao;
import com.demo.dao.StudentDaoImpl;
import com.demo.service.AttendanceException;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

public class StudentMgmt {

	public static void main(String[] args) throws AttendanceException {
		StudentService sservice=new StudentServiceImpl ();
		StudentDao sdao=new StudentDaoImpl();
		
		List<Student> lst=new ArrayList<>();
		lst.add(new Student(101,"Priya","DTISS",89,90));
		lst.add(new Student(102,"Manish","DAC",79,89));
		lst.add(new Student(103,"Anuja","DESD",76,45));
		lst.add(new Student(104,"Rakesh","DMC",77,90));
		lst.add(new Student(105,"Priyanka","DAC",45,98));
		lst.add(new Student(106,"Vivek","DBDA",100,100));
		lst.add(new Student(107,"Anuradha","DBDA",56,13));
		lst.add(new Student(108,"Subramanya","DVLSI",34,34));
		lst.add(new Student(109,"Gopal","DAC",96,98));
		lst.add(new Student(110,"Rupak","DTISS",67,78));
		
		for (Student s : lst) {
			try {
				 sservice.validateAndCalculate(s);	
			}
			catch(AttendanceException e) {
				System.out.println("Caution" +e.getMessage());
				s.setGrade("N/A");
			}
           
        }
		
		sdao.savelst(lst);
		List<Student> loaded=sdao.loadlst();
		sservice.sortByAttendanceDesc(loaded);
		System.out.println("Students Sorted By attendance:");
		for(Student s:loaded) {
			System.out.println(s);
		}
	}

}
