package com.foodorder.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.foodorder.dao.RestaurantDAO;
import com.foodorder.DBUtil.DBConnection;
import com.foodorder.model.Restaurant;

public class RestaurantDAOImpl implements RestaurantDAO {
	@Override
	public int addRestaurant(Restaurant restaurant) {

	    int result = 0;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "INSERT INTO restaurant(restaurant_name,cuisine,address,phone,rating,image_url,is_active) VALUES(?,?,?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, restaurant.getRestaurantName());
	        ps.setString(2, restaurant.getCuisine());
	        ps.setString(3, restaurant.getAddress());
	        ps.setString(4, restaurant.getPhone());
	        ps.setDouble(5, restaurant.getRating());
	        ps.setString(6, restaurant.getImageUrl());
	        ps.setBoolean(7, restaurant.isActive());

	        result = ps.executeUpdate();

	    }

	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}
	@Override
	public Restaurant getRestaurantById(int restaurantId) {

	    Restaurant restaurant = null;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM restaurant WHERE restaurant_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, restaurantId);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {

	            restaurant = new Restaurant();

	            restaurant.setRestaurantId(rs.getInt("restaurant_id"));
	            restaurant.setRestaurantName(rs.getString("restaurant_name"));
	            restaurant.setCuisine(rs.getString("cuisine"));
	            restaurant.setAddress(rs.getString("address"));
	            restaurant.setPhone(rs.getString("phone"));
	            restaurant.setRating(rs.getDouble("rating"));
	            restaurant.setImageUrl(rs.getString("image_url"));
	            restaurant.setActive(rs.getBoolean("is_active"));

	        }

	    }

	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return restaurant;

	}
	@Override
	public List<Restaurant> getAllRestaurants() {

	    List<Restaurant> list = new ArrayList<>();

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "SELECT * FROM restaurant";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            Restaurant restaurant = new Restaurant();

	            restaurant.setRestaurantId(rs.getInt("restaurant_id"));
	            restaurant.setRestaurantName(rs.getString("restaurant_name"));
	            restaurant.setCuisine(rs.getString("cuisine"));
	            restaurant.setAddress(rs.getString("address"));
	            restaurant.setPhone(rs.getString("phone"));
	            restaurant.setRating(rs.getDouble("rating"));
	            restaurant.setImageUrl(rs.getString("image_url"));
	            restaurant.setActive(rs.getBoolean("is_active"));

	            list.add(restaurant);

	        }

	    }

	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;

	}
	@Override
	public int updateRestaurant(Restaurant restaurant) {

	    int result = 0;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "UPDATE restaurant SET restaurant_name=?, cuisine=?, address=?, phone=?, rating=?, image_url=?, is_active=? WHERE restaurant_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, restaurant.getRestaurantName());
	        ps.setString(2, restaurant.getCuisine());
	        ps.setString(3, restaurant.getAddress());
	        ps.setString(4, restaurant.getPhone());
	        ps.setDouble(5, restaurant.getRating());
	        ps.setString(6, restaurant.getImageUrl());
	        ps.setBoolean(7, restaurant.isActive());
	        ps.setInt(8, restaurant.getRestaurantId());

	        result = ps.executeUpdate();

	    }

	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;

	}
	@Override
	public int deleteRestaurant(int restaurantId) {

	    int result = 0;

	    try {

	        Connection con = DBConnection.getConnection();

	        String sql = "DELETE FROM restaurant WHERE restaurant_id=?";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setInt(1, restaurantId);

	        result = ps.executeUpdate();

	    }

	    catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;

	}

}