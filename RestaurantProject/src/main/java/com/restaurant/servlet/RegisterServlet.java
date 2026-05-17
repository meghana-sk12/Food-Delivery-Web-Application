package com.restaurant.servlet;





import java.io.IOException;

import com.restaurant.Model.User;
import com.restaurant.daoimpl.UserDAOimpl;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");

        UserDAOimpl dao = new UserDAOimpl();

        if (dao.isUserExists(username)) {

            resp.sendRedirect("register.jsp?error=UserExists");

        } else {

            User user = new User();
            user.setUsername(username);
            user.setEmail(req.getParameter("email"));
            user.setPassword(req.getParameter("password"));
            user.setPhone(req.getParameter("phone"));
            user.setAddress(req.getParameter("address"));

            dao.addUser(user);

            resp.sendRedirect("login.jsp?msg=RegisteredSuccess");
        }
    }
}