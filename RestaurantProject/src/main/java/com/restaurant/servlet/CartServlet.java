package com.restaurant.servlet;


	

	import java.io.IOException;

	import com.restaurant.Model.Cart;
	import com.restaurant.Model.CartItem;

	import jakarta.servlet.ServletException;
	import jakarta.servlet.annotation.WebServlet;
	import jakarta.servlet.http.*;

	@WebServlet("/cart")
	public class CartServlet extends HttpServlet {

	    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
	            throws ServletException, IOException {

	        String action = req.getParameter("action");

	        HttpSession session = req.getSession();
	        Cart cart = (Cart) session.getAttribute("cart");

	        if(cart == null) {
	            cart = new Cart();
	        }

	        int menuId = Integer.parseInt(req.getParameter("menuId"));

	        if("add".equals(action)) {

	            String itemName = req.getParameter("itemName");
	            double price = Double.parseDouble(req.getParameter("price"));
	            int quantity = Integer.parseInt(req.getParameter("quantity"));

	            CartItem item = new CartItem(menuId, itemName, price, quantity);
	            cart.addItem(item);
	        }

	        else if("update".equals(action)) {

	            int quantity = Integer.parseInt(req.getParameter("quantity"));
	            cart.updateItem(menuId, quantity);
	        }

	        else if("delete".equals(action)) {

	            cart.removeItem(menuId);
	        }

	        session.setAttribute("cart", cart);

	        resp.sendRedirect("cart.jsp");
	    }
	}

