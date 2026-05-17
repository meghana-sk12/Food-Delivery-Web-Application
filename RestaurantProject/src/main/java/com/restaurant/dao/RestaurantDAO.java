package com.restaurant.dao;

import java.util.List;
import com.restaurant.Model.Restaurant;

public interface RestaurantDAO {

    void addRestaurant(Restaurant restaurant);

    void updateRestaurant(Restaurant restaurant);

    void deleteRestaurant(int restaurantId);

    Restaurant getRestaurantById(int restaurantId);

    List<Restaurant> getAllRestaurants();
}