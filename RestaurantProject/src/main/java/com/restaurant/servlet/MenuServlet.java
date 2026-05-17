package com.restaurant.servlet;

import jakarta.servlet.http.HttpServlet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.Menu;
import com.restaurant.daoimpl.MenuDAOImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet
{
	 protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

		 
		int restaurant_id =Integer.parseInt(req.getParameter("restaurant_id"));
	MenuDAOImpl	menuDAOImpl= new MenuDAOImpl();
	 List<Menu> allMenuByRestaurant=menuDAOImpl.getAllMenuByRestaurant(restaurant_id);
		 
		for(Menu menu:allMenuByRestaurant)
		{
			System.out.println(menu);
		}
		 req.setAttribute("allMenuByRestaurant", allMenuByRestaurant);
		 RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		 rd.forward(req, resp);
		 
}
}
