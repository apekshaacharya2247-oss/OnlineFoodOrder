package com.foodorder.dao;

import java.util.List;

import com.foodorder.model.Restaurant;

/*
 * Restaurant DAO Interface
 * Here we declare all CRUD methods.
 */

public interface RestaurantDAO {

    // Insert Restaurant
    int addRestaurant(Restaurant restaurant);

    // Get Restaurant using ID
    Restaurant getRestaurantById(int restaurantId);

    // Get All Restaurants
    List<Restaurant> getAllRestaurants();

    // Update Restaurant
    int updateRestaurant(Restaurant restaurant);

    // Delete Restaurant
    int deleteRestaurant(int restaurantId);

}