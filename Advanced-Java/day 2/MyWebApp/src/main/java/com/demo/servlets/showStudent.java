package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import com.demo.service.*;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Student;



	public class showStudent extends HttpServlet{
		public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException {
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			StudentService pservice=new StudentServiceImpl();
			List<Student> plist=pservice.getAllStudents();
			out.println("<table border='2'><tr><th>Id</th><th>Name</th><th>qty</th><th>price</th><th>expdate</th><th>cid</th><th>action</th></tr>");
			for(Student p:plist) {
				out.println("<tr><td>"+p.getStudentId()+"</td><td>"+p.getEnamilId()+"</td><td>"+p.getUsername()+"</td><td>"+"</td>");
				out.println("<td><a href='deleteStudent?pid="+p.getStudentId()+"'>delete</a>/<a href='editStudent?pid="+p.getStudentId()+"'>edit</a></td></tr>");
			}
			out.println("</table>");
			out.println("<a href='addproduct.html'>Add new product</a>");
		}
		public void doGet(HttpServletRequest req,HttpServletResponse resp) throws IOException {
			doPost(req,resp);
		}
}

