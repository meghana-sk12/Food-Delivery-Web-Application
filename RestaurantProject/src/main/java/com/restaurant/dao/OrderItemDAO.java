package com.restaurant.dao;

import java.util.List;
import com.restaurant.Model.OrderItem;

public interface OrderItemDAO {

    void addOrderItem(OrderItem item);

    void updateOrderItem(OrderItem item);

    void deleteOrderItem(int orderItemId);

    OrderItem getOrderItemById(int orderItemId);

    List<OrderItem> getAllOrderItems();
}