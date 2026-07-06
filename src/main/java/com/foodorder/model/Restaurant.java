package com.foodorder.model;

/*
 * Restaurant Model Class
 * This class matches the restaurant table in the database.
 */

public class Restaurant {

    // Variables matching the database columns

    private int restaurantId;
    private String restaurantName;
    private String cuisine;
    private String address;
    private String phone;
    private double rating;
    private String imageUrl;
    private boolean active;

    // Default Constructor

    public Restaurant() {

    }

    // Parameterized Constructor

    public Restaurant(int restaurantId, String restaurantName, String cuisine,
            String address, String phone, double rating,
            String imageUrl, boolean active) {

        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.cuisine = cuisine;
        this.address = address;
        this.phone = phone;
        this.rating = rating;
        this.imageUrl = imageUrl;
        this.active = active;
    }

    // Getter and Setter Methods

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getCuisine() {
        return cuisine;
    }

    public void setCuisine(String cuisine) {
        this.cuisine = cuisine;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

}