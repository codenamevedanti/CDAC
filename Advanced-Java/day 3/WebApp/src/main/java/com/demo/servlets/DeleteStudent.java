package com.demo.servlets;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;


@WebServlet("/deleteStudent")
public class DeleteStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int studentID=Integer.parseInt(request.getParameter("studentID"));
		StudentService sservice=new StudentServiceImpl();
		boolean status=sservice.removeStudent(studentID);
		RequestDispatcher rd=request.getRequestDispatcher("showstudent");
		rd.forward(request, response);
		
	}
	

}
