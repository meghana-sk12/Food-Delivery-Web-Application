package com.restaurant.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Servlet1 extends HttpServlet

{
	@Override
	public  void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
		
		
	String 	username=req.getParameter("username");
	String password=req.getParameter("password");
	
	Cookie c1=new  Cookie("Myusername", username);
	Cookie c2=new Cookie("Mypassword",password);
		
		resp.addCookie(c1);
		resp.addCookie(c2);
		PrintWriter out=resp.getWriter();
		out.println("cookies added successfully");
		
		resp.sendRedirect("callingServlet2");
		
		
	}

}
 


