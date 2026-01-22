//package com.demo.servlets;
//
//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//@WebServlet("/UpdateStudent")
//public class UpdateStudent extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
//		int studentID=Integer.parseInt(req.getParameter("studentID"));
//		String  name=req.getParameter("name");
//		int rnk=Integer.parseInt(req.getParameter("rnk"));
//		String emailID=req.getParameter("emailID");
//		String userName=req.getParameter("userName");
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}
//
//}
