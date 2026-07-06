package com.foodorder.controller;

import java.io.IOException;
import java.util.ArrayList;

import com.foodorder.model.Cart;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/DeleteCartServlet")
public class DeleteCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Read Menu ID
        int menuId = Integer.parseInt(request.getParameter("menuId"));

        // Get Session
        HttpSession session = request.getSession();

        // Get Cart List
        ArrayList<Cart> cartList =
                (ArrayList<Cart>) session.getAttribute("cart");

        if (cartList != null) {

            // Remove matching item

            cartList.removeIf(cart -> cart.getMenuId() == menuId);

        }

        // Save Updated Cart
        session.setAttribute("cart", cartList);

        // Redirect
        response.sendRedirect("cart.jsp");

    }

}