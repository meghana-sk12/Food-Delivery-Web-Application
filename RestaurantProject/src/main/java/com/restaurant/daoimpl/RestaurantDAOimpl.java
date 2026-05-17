package com.restaurant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.Restaurant;
import com.restaurant.dao.RestaurantDAO;
import com.restaurant.util.DbConnectionn;

public class RestaurantDAOimpl implements RestaurantDAO {

    // ADD
    public void addRestaurant(Restaurant r) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "INSERT INTO restaurant (restaurant_id,name,cuisine_type,delivery_time,address,admin_user_id,rating,is_active,image_path) VALUES (?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, r.getRestaurantId());
            ps.setString(2, r.getName());
            ps.setString(3, r.getCuisineType());
            ps.setInt(4, r.getDeliveryTime());
            ps.setString(5, r.getAddress());
            ps.setInt(6, r.getAdminUserId());
            ps.setDouble(7, r.getRating());
            ps.setBoolean(8, r.isActive());
            ps.setString(9, r.getImagePath());

            ps.executeUpdate();

            System.out.println("Restaurant Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET BY ID
    public Restaurant getRestaurantById(int id) {

        Restaurant r = null;

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM restaurant WHERE restaurant_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                r = new Restaurant();

                r.setRestaurantId(rs.getInt("restaurant_id"));
                r.setName(rs.getString("name"));
                r.setCuisineType(rs.getString("cuisine_type"));
                r.setDeliveryTime(rs.getInt("delivery_time"));
                r.setAddress(rs.getString("address"));
                r.setAdminUserId(rs.getInt("admin_user_id"));
                r.setRating(rs.getDouble("rating"));
                r.setActive(rs.getBoolean("is_active"));
                r.setImagePath(rs.getString("image_path"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return r;
    }

    // GET ALL
    public List<Restaurant> getAllRestaurants() {

        List<Restaurant> list = new ArrayList<>();

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM restaurant";
            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Restaurant r = new Restaurant();

                r.setRestaurantId(rs.getInt("restaurant_id"));
                r.setName(rs.getString("name"));
                r.setCuisineType(rs.getString("cuisine_type"));
                r.setDeliveryTime(rs.getInt("delivery_time"));
                r.setAddress(rs.getString("address"));
                r.setAdminUserId(rs.getInt("admin_user_id"));
                r.setRating(rs.getDouble("rating"));
                r.setActive(rs.getBoolean("is_active"));
                r.setImagePath(rs.getString("image_path"));

                list.add(r);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // DELETE
    public void deleteRestaurant(int id) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "DELETE FROM restaurant WHERE restaurant_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Restaurant Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		// TODO Auto-generated method stub
		
	}
}

