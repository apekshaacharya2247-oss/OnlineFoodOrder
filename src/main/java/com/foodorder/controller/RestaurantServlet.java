package com.foodorder.controller;

import java.io.IOException;
import java.util.List;

import com.foodorder.dao.RestaurantDAO;
import com.foodorder.dao.impl.RestaurantDAOImpl;
import com.foodorder.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        RestaurantDAO dao = new RestaurantDAOImpl();

        List<Restaurant> restaurantList = dao.getAllRestaurants();

        System.out.println("Restaurant Count = " + restaurantList.size());

        request.setAttribute("restaurantList", restaurantList);

        request.getRequestDispatcher("home.jsp").forward(request, response);
    }
}