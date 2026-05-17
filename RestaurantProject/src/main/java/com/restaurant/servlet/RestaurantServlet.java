package com.restaurant.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.daoimpl.RestaurantDAOimpl;
import com.restaurant.Model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/restaurantServlet")
public class RestaurantServlet extends HttpServlet {

    @SuppressWarnings("unused")
	@Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
    	RestaurantDAOimpl restaurantDAOimpl=new RestaurantDAOimpl();
    	List<Restaurant>    allRestaurants = restaurantDAOimpl.getAllRestaurants();
    	
    	for(Restaurant restaurant:allRestaurants) {
    		
    		System.out.println(restaurant);
    		
    	}
    	
    	req.setAttribute("allRestaurants", allRestaurants);
    	
    	RequestDispatcher rd=req.getRequestDispatcher("restaurant.jsp");
    	rd.forward(req, resp);
    	
    	
    	//RestaurantDAOimpl dao = new RestaurantDAOimpl();

       // List<Restaurant> list = dao.getAllRestaurants();

        // 🔥 ADD HERE
       // System.out.println("SIZE: " + list.size());

       // if(list == null)
       // {
       //     list = new ArrayList<>();
       // }

      //  req.setAttribute("restaurants", list);

      //  req.getRequestDispatcher("restaurant.jsp").forward(req, resp);
    }
}