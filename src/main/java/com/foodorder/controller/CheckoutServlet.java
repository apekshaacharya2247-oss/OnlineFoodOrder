package com.foodorder.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.List;

import com.foodorder.DBUtil.DBConnection;
import com.foodorder.model.Cart;
import com.foodorder.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/CheckoutServlet")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Get logged-in user
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getUserId();

        // Get cart
        List<Cart> cart = (List<Cart>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        // Read checkout details
        String address = request.getParameter("address");
        String paymentMode = request.getParameter("paymentMode");

        // Calculate total amount
        double totalAmount = 0;

        for (Cart c : cart) {
            totalAmount += c.getPrice() * c.getQuantity();
        }

        try {

            Connection con = DBConnection.getConnection();

            // Insert Order
            String orderSql =
                    "INSERT INTO orders(user_id,total_amount,order_status,payment_mode,delivery_address) VALUES(?,?,?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);

            ps.setInt(1, userId);
            ps.setDouble(2, totalAmount);
            ps.setString(3, "Pending");
            ps.setString(4, paymentMode);
            ps.setString(5, address);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            int orderId = 0;

            if (rs.next()) {
                orderId = rs.getInt(1);
            }

            // Insert Order Items
            String itemSql =
                    "INSERT INTO order_items(order_id,menu_id,quantity,subtotal) VALUES(?,?,?,?)";

            PreparedStatement ips = con.prepareStatement(itemSql);

            for (Cart c : cart) {

                ips.setInt(1, orderId);
                ips.setInt(2, c.getMenuId());
                ips.setInt(3, c.getQuantity());
                ips.setDouble(4, c.getPrice() * c.getQuantity());

                ips.addBatch();
            }

            ips.executeBatch();

            // Clear Cart
            session.removeAttribute("cart");

            // Redirect to Success Page
            response.sendRedirect("orderSuccess.jsp?orderId=" + orderId);

        }
        catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println("<h2>Order Failed!</h2>");
            response.getWriter().println(e.getMessage());

        }

    }
}