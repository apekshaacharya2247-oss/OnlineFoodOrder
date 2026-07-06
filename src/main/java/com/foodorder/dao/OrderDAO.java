package com.foodorder.dao;

import java.util.List;
import com.foodorder.model.Order;

public interface OrderDAO {

    // Insert a new order
    int addOrder(Order order);

    // Get order using Order ID
    Order getOrderById(int orderId);

    // Get all orders of a user
    List<Order> getOrdersByUserId(int userId);

}