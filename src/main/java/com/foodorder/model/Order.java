package com.foodorder.model;

import java.sql.Timestamp;

public class Order {

    // Instance Variables
    private int orderId;
    private int userId;
    private double totalAmount;
    private String orderStatus;
    private String paymentMode;
    private String deliveryAddress;
    private Timestamp orderDate;

    // Default Constructor
    public Order() {

    }

    // Parameterized Constructor (Without Order ID)
    public Order(int userId, double totalAmount, String orderStatus,
            String paymentMode, String deliveryAddress) {

        this.userId = userId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentMode = paymentMode;
        this.deliveryAddress = deliveryAddress;
    }

    // Parameterized Constructor (With Order ID)
    public Order(int orderId, int userId, double totalAmount,
            String orderStatus, String paymentMode,
            String deliveryAddress, Timestamp orderDate) {

        this.orderId = orderId;
        this.userId = userId;
        this.totalAmount = totalAmount;
        this.orderStatus = orderStatus;
        this.paymentMode = paymentMode;
        this.deliveryAddress = deliveryAddress;
        this.orderDate = orderDate;
    }

    // Getters and Setters

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentMode() {
        return paymentMode;
    }

    public void setPaymentMode(String paymentMode) {
        this.paymentMode = paymentMode;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

}