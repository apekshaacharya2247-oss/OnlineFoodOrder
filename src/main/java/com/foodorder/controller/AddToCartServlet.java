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

@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Read values coming from menu.jsp

        int menuId = Integer.parseInt(request.getParameter("menuId"));
        String itemName = request.getParameter("itemName");
        double price = Double.parseDouble(request.getParameter("price"));
        String imageUrl = request.getParameter("imageUrl");

        // Get Session

        HttpSession session = request.getSession();

        // Get Cart List from Session

        ArrayList<Cart> cartList =
                (ArrayList<Cart>) session.getAttribute("cart");

        // First Time User

        if (cartList == null) {

            cartList = new ArrayList<>();

        }

        // Check whether item already exists

        boolean itemExists = false;

        for (Cart cart : cartList) {

            if (cart.getMenuId() == menuId) {

                // Increase Quantity

                cart.setQuantity(cart.getQuantity() + 1);

                itemExists = true;

                break;

            }

        }

        // If item not found

        if (!itemExists) {

            Cart cart = new Cart();

            cart.setMenuId(menuId);
            cart.setItemName(itemName);
            cart.setPrice(price);
            cart.setQuantity(1);
            cart.setImageUrl(imageUrl);

            cartList.add(cart);

        }

        // Save Updated Cart

        session.setAttribute("cart", cartList);

        // Redirect to Cart Page

        response.sendRedirect("cart.jsp");

    }

}