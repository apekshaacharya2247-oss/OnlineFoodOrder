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

@WebServlet("/UpdateCartServlet")
public class UpdateCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Read values from cart.jsp
        int menuId = Integer.parseInt(request.getParameter("menuId"));
        int quantity = Integer.parseInt(request.getParameter("quantity"));

        // Get Session
        HttpSession session = request.getSession();

        // Get Cart List
        ArrayList<Cart> cartList =
                (ArrayList<Cart>) session.getAttribute("cart");

        if (cartList != null) {

            for (Cart cart : cartList) {

                // Find the selected item
                if (cart.getMenuId() == menuId) {

                    // Update Quantity

                    if (quantity > 0) {

                        cart.setQuantity(quantity);

                    }

                    break;

                }

            }

        }

        // Save Updated Cart
        session.setAttribute("cart", cartList);

        // Redirect back to Cart Page
        response.sendRedirect("cart.jsp");

    }

}