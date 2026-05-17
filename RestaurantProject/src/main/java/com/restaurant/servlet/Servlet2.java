package com.restaurant.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class Servlet2  extends HttpServlet{
	@Override
	public  void doGet(HttpServletRequest req,HttpServletResponse resp) throws ServletException, IOException {
		
		Cookie[] cookies =req.getCookies();
		
		for(Cookie cookie:cookies)
		{
			System.out.println(cookie.getName()+" : "+cookie.getValue());
		}
		
	}

}



