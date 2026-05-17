package com.restaurant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.Orders;
import com.restaurant.dao.OrdersDAO;
import com.restaurant.util.DbConnectionn;

public class OrdersDAOimpl implements OrdersDAO {

    // ADD ORDER
    public void addOrder(Orders order) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "INSERT INTO orders(user_id,restaurant_id,order_date,total_amount,status,payment_mode) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setTimestamp(3, new java.sql.Timestamp(System.currentTimeMillis()));
            ps.setDouble(4, order.getTotalAmount());
            ps.setString(5, order.getStatus());
            ps.setString(6, order.getPaymentMode());

            ps.executeUpdate();

            System.out.println("Order Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE ORDER
    public void updateOrder(Orders order) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "UPDATE orders SET user_id=?, restaurant_id=?, total_amount=?, status=?, payment_mode=? WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setDouble(3, order.getTotalAmount());
            ps.setString(4, order.getStatus());
            ps.setString(5, order.getPaymentMode());
            ps.setInt(6, order.getOrderId());

            ps.executeUpdate();

            System.out.println("Order Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE ORDER
    public void deleteOrder(int orderId) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "DELETE FROM orders WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);

            ps.executeUpdate();

            System.out.println("Order Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET ORDER BY ID
    public Orders getOrderById(int orderId) {

        Orders order = null;

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM orders WHERE order_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                order = new Orders();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("payment_mode"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return order;
    }

    // GET ALL ORDERS
    public List<Orders> getAllOrders() {

        List<Orders> list = new ArrayList<>();

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM orders";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Orders order = new Orders();

                order.setOrderId(rs.getInt("order_id"));
                order.setUserId(rs.getInt("user_id"));
                order.setRestaurantId(rs.getInt("restaurant_id"));
                order.setTotalAmount(rs.getDouble("total_amount"));
                order.setStatus(rs.getString("status"));
                order.setPaymentMode(rs.getString("payment_mode"));

                list.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}