package com.restaurant.dao;

import java.util.List;
import com.restaurant.Model.Menu;

public interface MenuDAO {

    void addMenu(Menu menu);

    void updateMenu(Menu menu);

    void deleteMenu(int menuId);

    Menu getMenuById(int menuId);

    List<Menu> getAllMenu();

    List<Menu> getAllMenuByRestaurant(int restaurantId);
}