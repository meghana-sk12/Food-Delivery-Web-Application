package com.restaurant.servlet;



import java.io.IOException;

import com.restaurant.daoimpl.UserDAOimpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // ✅ Get form data
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // ✅ DAO call
        UserDAOimpl dao = new UserDAOimpl();

        boolean isValid = dao.validateUser(username, password);

        if (isValid) {

            // ✅ Create session
            HttpSession session = req.getSession();
            session.setAttribute("user", username);

            // ✅ Redirect to restaurant page
            resp.sendRedirect("restaurantServlet");

        } else {

            // ❌ Invalid login
            resp.sendRedirect("login.jsp?error=InvalidCredentials");
        }
    }
}