package com.restaurant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.OrderItem;
import com.restaurant.dao.OrderItemDAO;
import com.restaurant.util.DbConnectionn;

public class OrderItemDAOImpl implements OrderItemDAO {

    // ADD
    public void addOrderItem(OrderItem item) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "INSERT INTO order_item(order_id,menu_id,quantity,total_price) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getTotalPrice());

            ps.executeUpdate();

            System.out.println("Order Item Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateOrderItem(OrderItem item) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "UPDATE order_item SET order_id=?,menu_id=?,quantity=?,total_price=? WHERE order_item_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getOrderId());
            ps.setInt(2, item.getMenuId());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getTotalPrice());
            ps.setInt(5, item.getOrderItemId());

            ps.executeUpdate();

            System.out.println("Order Item Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteOrderItem(int orderItemId) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "DELETE FROM order_item WHERE order_item_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemId);

            ps.executeUpdate();

            System.out.println("Order Item Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET BY ID
    public OrderItem getOrderItemById(int orderItemId) {

        OrderItem item = null;

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM order_item WHERE order_item_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                item = new OrderItem();

                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setTotalPrice(rs.getDouble("total_price"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return item;
    }

    // GET ALL
    public List<OrderItem> getAllOrderItems() {

        List<OrderItem> list = new ArrayList<>();

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM order_item";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                OrderItem item = new OrderItem();

                item.setOrderItemId(rs.getInt("order_item_id"));
                item.setOrderId(rs.getInt("order_id"));
                item.setMenuId(rs.getInt("menu_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setTotalPrice(rs.getDouble("total_price"));

                list.add(item);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}

