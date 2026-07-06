
package com.foodorder.model;

public class Cart {

    // Menu Item Details
    private int menuId;
    private String itemName;
    private double price;
    private int quantity;
    private String imageUrl;

    // Default Constructor
    public Cart() {

    }

    // Parameterized Constructor
    public Cart(int menuId, String itemName,
            double price, int quantity,
            String imageUrl) {

        this.menuId = menuId;
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
        this.imageUrl = imageUrl;
    }

    // Returns Total Price of One Cart Item
    public double getTotalPrice() {
        return price * quantity;
    }

    // Getters and Setters

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

}