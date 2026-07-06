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

/*
 * SignupServlet
 * This servlet handles the user registration process.
 */

@WebServlet("/signup")
public class SignupServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	/*
	 * This method is called when the signup form is submitted.
	 */
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// Step 1: Read all values from signup.jsp

		String fullName = request.getParameter("fullName");
		String email = request.getParameter("email");
		String phone = request.getParameter("phone");
		String password = request.getParameter("password");
		String address = request.getParameter("address");

		// Step 2: Create User object

		User user = new User();

		user.setFullName(fullName);
		user.setEmail(email);
		user.setPhone(phone);
		user.setPassword(password);
		user.setAddress(address);

		// Step 3: Create DAO object

		UserDAO dao = new UserDAOImpl();

		// Step 4: Save user into database

		int result = dao.addUser(user);

		// Step 5: Check whether user is inserted successfully

		if (result > 0) {

			// Signup successful
			// Redirect user to Login Page

			response.sendRedirect("login.jsp");

		} else {

			// Signup failed

			response.getWriter().println("<h2>Signup Failed!</h2>");

		}

	}

}