package com.restaurant.dao;

import java.util.List;
import com.restaurant.Model.Orders;

public interface OrdersDAO {

    void addOrder(Orders order);

    void updateOrder(Orders order);

    void deleteOrder(int orderId);

    Orders getOrderById(int orderId);

    List<Orders> getAllOrders();
}

