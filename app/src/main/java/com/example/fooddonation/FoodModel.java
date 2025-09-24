package com.example.fooddonation;

public class FoodModel {
    private String id;
    private String pickupAddress;
    private String foodItem;
    private String pickupDateTime;
    private int quantity;

    // Empty constructor required for Firebase
    public FoodModel() {}

    public FoodModel(String id, String pickupAddress, String foodItem, String pickupDateTime, int quantity) {
        this.id = id;
        this.pickupAddress = pickupAddress;
        this.foodItem = foodItem;
        this.pickupDateTime = pickupDateTime;
        this.quantity = quantity;
    }

    // Getters & Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getPickupAddress() { return pickupAddress; }
    public void setPickupAddress(String pickupAddress) { this.pickupAddress = pickupAddress; }

    public String getFoodItem() { return foodItem; }
    public void setFoodItem(String foodItem) { this.foodItem = foodItem; }

    public String getPickupDateTime() { return pickupDateTime; }
    public void setPickupDateTime(String pickupDateTime) { this.pickupDateTime = pickupDateTime; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}
