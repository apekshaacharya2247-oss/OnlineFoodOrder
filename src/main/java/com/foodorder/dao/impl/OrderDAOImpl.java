package com.foodorder.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodorder.DBUtil.DBConnection;
import com.foodorder.dao.OrderDAO;
import com.foodorder.model.Order;

public class OrderDAOImpl implements OrderDAO {

    Connection con = DBConnection.getConnection();

    // Insert Order
    @Override
    public int addOrder(Order order) {

        int orderId = 0;

        String query = "INSERT INTO orders "
                + "(user_id,total_amount,order_status,payment_mode,delivery_address) "
                + "VALUES(?,?,?,?,?)";

        try {

            PreparedStatement pstmt =
                    con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);

            pstmt.setInt(1, order.getUserId());
            pstmt.setDouble(2, order.getTotalAmount());
            pstmt.setString(3, order.getOrderStatus());
            pstmt.setString(4, order.getPaymentMode());
            pstmt.setString(5, order.getDeliveryAddress());

            pstmt.executeUpdate();

            // Get Generated Order ID
            ResultSet rs = pstmt.getGeneratedKeys();

            if (rs.next()) {

                orderId = rs.getInt(1);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orderId;

    }

    // Get Order By ID
    @Override
    public Order getOrderById(int orderId) {

        Order order = null;

        String query = "SELECT * FROM orders WHERE order_id=?";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, orderId);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {

                order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return order;

    }

    // Get Orders of One User
    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orders = new ArrayList<>();

        String query = "SELECT * FROM orders WHERE user_id=? ORDER BY order_date DESC";

        try {

            PreparedStatement pstmt = con.prepareStatement(query);

            pstmt.setInt(1, userId);

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {

                Order order = new Order();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setOrderStatus(rs.getString("order_status"));
                order.setPaymentMode(rs.getString("payment_mode"));
                order.setDeliveryAddress(rs.getString("delivery_address"));
                order.setOrderDate(rs.getTimestamp("order_date"));

                orders.add(order);

            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return orders;

    }

}