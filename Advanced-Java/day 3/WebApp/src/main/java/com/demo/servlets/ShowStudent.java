package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Student;
import com.demo.service.LoginService;
import com.demo.service.LoginServiceImpl;
import com.demo.service.*;


public class ShowStudent extends HttpServlet{
	public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
		response.setContentType("text/html");
		PrintWriter out=response.getWriter();
		StudentService pservice=new StudentServiceImpl();
		List<Student> plist=pservice.getAllStudents();
		out.println("<table border='2'><tr><th>Id</th><th>Name</th><th>qty</th><th>price</th><th>expdate</th><th>cid</th><th>action</th></tr>");
		for(Student p:plist) {
			out.println("<tr><td>"+p.getStudentId()+"</td><td>"+p.getName()+"</td><td>"+p.getRnk()+p.getEnamilId()+"</td><td>"+p.getUsername()+"</td>");
			out.println("<td><a href='deleteStudent?studentID="+p.getStudentId()+"'>delete</a>/<a href='editStudent?studentID="+p.getStudentId()+"'>edit</a></td></tr>");
		}
		out.println("</table>");
		out.println("<a href='addstudent.html'>Add new Student</a>");
	}
	public void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
		doPost(req,resp);
	}
	
}
