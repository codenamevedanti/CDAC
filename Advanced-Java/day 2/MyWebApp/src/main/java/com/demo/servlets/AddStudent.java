package com.demo.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.demo.beans.*;
import com.demo.service.*;

public class AddStudent extends HttpServlet {
	public void doPost(HttpServletRequest req,HttpServletResponse res) throws ServletException, IOException {
		int studentID=Integer.parseInt(req.getParameter("studentID"));
		String  name=req.getParameter("name");
		int rnk=Integer.parseInt(req.getParameter("rnk"));
		String emailID=req.getParameter("emailID");
		String userName=req.getParameter("userName");
		
		Student st=new Student(studentID,name, rnk, emailID,userName);
		StudentService service=new StudentServiceImpl();
		boolean status =service.addStudent(st);
		RequestDispatcher rd = req.getRequestDispatcher("showStudent");
		rd.forward(req,res);
	}

}
