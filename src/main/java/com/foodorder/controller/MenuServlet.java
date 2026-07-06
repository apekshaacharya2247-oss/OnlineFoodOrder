package com.foodorder.controller;

import java.io.IOException;
import java.util.List;

import com.foodorder.dao.MenuDAO;
import com.foodorder.dao.impl.MenuDAOImpl;
import com.foodorder.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * This servlet fetches all menu items
 * belonging to a selected restaurant.
 */

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // Get restaurant id from URL
        int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));

        // Create DAO object
        MenuDAO dao = new MenuDAOImpl();

        // Get menu items of selected restaurant
        List<Menu> menuList = dao.getMenuByRestaurant(restaurantId);

        // Send data to JSP
        request.setAttribute("menuList", menuList);

        // Forward to menu.jsp
        request.getRequestDispatcher("menu.jsp").forward(request, response);

    }

}