package com.foodorder.controller;

import java.io.IOException;

import com.foodorder.dao.UserDAO;
import com.foodorder.dao.impl.UserDAOImpl;
import com.foodorder.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Read login details
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Create DAO object
        UserDAO dao = new UserDAOImpl();

        // Check login
        User user = dao.loginUser(email, password);

        if (user != null) {

            // Create Session
            HttpSession session = request.getSession();

            // Store user in session
            session.setAttribute("user", user);

            // Redirect to RestaurantServlet
            response.sendRedirect("restaurants");

        } else {

            response.getWriter().println("<h2>Invalid Email or Password</h2>");
            response.getWriter().println("<br>");
            response.getWriter().println("<a href='login.jsp'>Try Again</a>");

        }

    }
}