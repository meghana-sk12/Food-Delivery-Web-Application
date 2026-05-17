package com.restaurant.servlet;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/placeOrder")
public class PlaceOrderServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws IOException {

        req.getSession().removeAttribute("cart");

        resp.getWriter().println("<div style='text-align:center;margin-top:100px;'>"+ "<div style='font-size:80px;color:green;'>&#10004;</div>"+ "<h1 style='font-size:30px;color:green;'>Order Placed Successfully </h1>"+"</div>");
    }
}
