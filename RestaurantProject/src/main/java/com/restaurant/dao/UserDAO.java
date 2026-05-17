package com.restaurant.dao;

import java.util.List;
import com.restaurant.Model.User;

public interface UserDAO {

    int addUser(User user);

    User getUser(int userId);

    void updateUser(User user);

    void deleteUser(int userId);

    List<User> getAllUser();

    
}
