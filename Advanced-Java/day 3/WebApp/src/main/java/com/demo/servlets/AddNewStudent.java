package com.demo.servlets;

import java.io.IOException;
import com.demo.service.*;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.demo.beans.*;

@WebServlet("/addstudent")
public class AddNewStudent extends HttpServlet {
//	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		int studentID = Integer.parseInt(req.getParameter("studentID"));
		String name=req.getParameter("name");
		int rnk=Integer.parseInt(req.getParameter("rnk"));	
		String enmailid=req.getParameter("emailid");
		String userName=req.getParameter("username");
		//int cid = Integer.parseInt(req.getParameter("cid"));
		
		Student s=new Student(studentID,name,rnk,enmailid,userName);
		StudentService sservice=new StudentServiceImpl();
		boolean status=sservice.addStudent(s);
		RequestDispatcher rd = req.getRequestDispatcher("showstudent");
		rd.forward(req,res);
		
				
	}

}
