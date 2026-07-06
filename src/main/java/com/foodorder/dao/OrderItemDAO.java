package com.foodorder.dao;

import java.util.List;
import com.foodorder.model.OrderItem;

public interface OrderItemDAO {

    // Save Order Item
    void addOrderItem(OrderItem orderItem);

    // Get all items of an order
    List<OrderItem> getOrderItemsByOrderId(int orderId);

}