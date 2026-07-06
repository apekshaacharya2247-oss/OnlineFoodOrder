package com.foodorder.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodorder.DBUtil.DBConnection;
import com.foodorder.dao.OrderItemDAO;
import com.foodorder.model.OrderItem;

public class OrderItemDAOImpl implements OrderItemDAO {

    Connection con = DBConnection.getConnection();

    // Insert Order Item
    @Override
    public void addOrderItem(OrderItem orderItem) {

        String query = "INSERT INTO order_items "
                + "(order_id,menu_id,quantity,subtotal) "
                + "VALUES(?,?,?,?)";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderItem.getOrderId());
            pstmt.setInt(2, orderItem.getMenuId());
            pstmt.setInt(3, orderItem.getQuantity());
            pstmt.setDouble(4, orderItem.getSubtotal());

            pstmt.executeUpdate();

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

    // Get Order Items
    @Override
    public List<OrderItem> getOrderItemsByOrderId(int orderId) {

        List<OrderItem> items = new ArrayList<>();

        String query = "SELECT * FROM order_items WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setSubtotal(rs.getDouble("subtotal"));

                items.add(item);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return items;

    }

}