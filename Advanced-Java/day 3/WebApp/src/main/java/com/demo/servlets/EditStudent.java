package com.demo.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.format.DateTimeFormatter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.demo.beans.Student;
import com.demo.service.StudentService;
import com.demo.service.StudentServiceImpl;

/**
 * Servlet implementation class EditStudent
 */
@WebServlet("/editStudent")
public class EditStudent extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		PrintWriter out=resp.getWriter();
		int pid=Integer.parseInt(req.getParameter("pid"));
		StudentService pservice=new StudentServiceImpl();
		Student p=pservice.getById(pid);
		//to display it in form
		out.println("<form action='updatestudent' method='post'>");
		out.println("Product Id :<input type = 'text' name = 'pid' id ='pid' value='"+p.getPid()+"' readonly><br/>");
		out.println("Product pname :<input type = 'text'name = 'pname' id ='pname' value='"+p.getPname()+"'><br/>");
		out.println("Product qty :<input type = 'text' name = 'qty' id ='qty' value='"+p.getQty()+"'><br/>");
		out.println("Product price :<input type = 'text' name = 'price' id ='price' value='"+p.getPrice()+"'><br/>");
		String sdt=p.getExpdate().format(DateTimeFormatter.ofPattern("dd-MM-yyyy"));
		out.println("Product expdate :<input type = 'text' name = 'expdate' id ='expdate' value='"+sdt+"'><br/>");
		out.println(" Product cid :<input type = 'text' name = 'cid' id ='cid' value='"+p.getCid()+"'><br/>");
		out.println("<button type='submit' name ='update' id='update'>Update product</button>");
		out.println(" </form>");
		
	}

}
