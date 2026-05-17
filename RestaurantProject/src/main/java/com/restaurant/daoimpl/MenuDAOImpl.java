package com.restaurant.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.Menu;
import com.restaurant.dao.MenuDAO;
import com.restaurant.util.DbConnectionn;

public class MenuDAOImpl implements MenuDAO {

    // ADD MENU
    @Override
    public void addMenu(Menu menu) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            // 🔴 CHANGED: removed menu_id, added category
            String sql = "INSERT INTO menu(restaurant_id, item_name, description, price, is_available, image_path, category) VALUES(?,?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            // 🔴 CHANGED: shifted index
            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setDouble(4, menu.getPrice());
            ps.setBoolean(5, menu.isIsavailable());
            ps.setString(6, menu.getImagePath());

            ps.setString(7, menu.getCategory()); // 🔴 NEW

            ps.executeUpdate();

            System.out.println("Menu Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE MENU
    @Override
    public void updateMenu(Menu menu) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            // 🔴 CHANGED: added category
            String sql = "UPDATE menu SET restaurant_id=?, item_name=?, description=?, price=?, is_available=?, image_path=?, category=? WHERE menu_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menu.getRestaurantId());
            ps.setString(2, menu.getItemName());
            ps.setString(3, menu.getDescription());
            ps.setDouble(4, menu.getPrice());
            ps.setBoolean(5, menu.isIsavailable());
            ps.setString(6, menu.getImagePath());

            ps.setString(7, menu.getCategory()); // 🔴 NEW

            ps.setInt(8, menu.getMenuId());

            ps.executeUpdate();

            System.out.println("Menu Updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE MENU (NO CHANGE)
    @Override
    public void deleteMenu(int menuId) {

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "DELETE FROM menu WHERE menu_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menuId);

            ps.executeUpdate();

            System.out.println("Menu Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // GET MENU BY ID
    @Override
    public Menu getMenuById(int menuId) {

        Menu menu = null;

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            String sql = "SELECT * FROM menu WHERE menu_id=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, menuId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                menu = new Menu();

                menu.setMenuId(rs.getInt("menu_id"));
                menu.setRestaurantId(rs.getInt("restaurant_id"));
                menu.setItemName(rs.getString("item_name"));
                menu.setDescription(rs.getString("description"));
                menu.setPrice(rs.getDouble("price"));
                menu.setIsavailable(rs.getBoolean("is_available"));
                menu.setImagePath(rs.getString("image_path"));

                menu.setCategory(rs.getString("category")); // 🔴 NEW
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return menu;
    }

    // GET ALL MENU
    @Override
    public List<Menu> getAllMenu() {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            // 🔴 OPTIONAL: added ORDER BY category
            String sql = "SELECT * FROM menu ORDER BY category";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu m = new Menu();

                m.setMenuId(rs.getInt("menu_id"));
                m.setRestaurantId(rs.getInt("restaurant_id"));
                m.setItemName(rs.getString("item_name"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getDouble("price"));
                m.setIsavailable(rs.getBoolean("is_available"));
                m.setImagePath(rs.getString("image_path"));

                m.setCategory(rs.getString("category")); // 🔴 NEW

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // ⭐ SIR METHOD
    @Override
    public List<Menu> getAllMenuByRestaurant(int restaurantId) {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DbConnectionn.getDbConnectionn()) {

            // 🔴 IMPORTANT: ORDER BY category
            String sql = "SELECT * FROM menu WHERE restaurant_id=? ORDER BY category";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu m = new Menu();

                m.setMenuId(rs.getInt("menu_id"));
                m.setRestaurantId(rs.getInt("restaurant_id"));
                m.setItemName(rs.getString("item_name"));
                m.setDescription(rs.getString("description"));
                m.setPrice(rs.getDouble("price"));
                m.setIsavailable(rs.getBoolean("is_available"));
                m.setImagePath(rs.getString("image_path"));

                m.setCategory(rs.getString("category")); // 🔴 NEW

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}