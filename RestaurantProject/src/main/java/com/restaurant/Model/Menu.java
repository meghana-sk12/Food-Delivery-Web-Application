package com.restaurant.Model;

public class Menu {

    private int menuId;
    private int restaurantId;
    private String itemName;
    private String description;
    private double price;
    private boolean isavailable;
    private String imagePath;  // NEW FIELD
    private String category;

    public Menu() {
    }

    public Menu(int menuId, int restaurantId, String itemName, String description, double price, boolean isavailable, String imagePath) {
        this.menuId = menuId;
        this.restaurantId = restaurantId;
        this.itemName = itemName;
        this.description = description;
        this.price = price;
        this.isavailable = isavailable;
        this.imagePath = imagePath;
    }

    public int getMenuId() {
        return menuId;
    }

    public void setMenuId(int menuId) {
        this.menuId = menuId;
    }

    public int getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isIsavailable() {
        return isavailable;
    }

    public void setIsavailable(boolean isavailable) {
        this.isavailable = isavailable;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }   
    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
    
    
        @Override 
      public  String toString() {
            return "Menu{" +
                    "menuId=" + menuId +
                    ", restaurantId=" + restaurantId +
                    ", itemName='" + itemName + '\'' +
                    ", description='" + description + '\'' +
                    ", price=" + price +
                    ", isAvailable=" + isavailable +
                    ", imagePath='" + imagePath + '\'' +
                    
                    '}';
        }  
        
        
    }
