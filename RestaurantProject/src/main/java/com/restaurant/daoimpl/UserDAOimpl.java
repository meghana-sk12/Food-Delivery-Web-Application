package com.restaurant.daoimpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.restaurant.Model.User;
import com.restaurant.dao.UserDAO;
import com.restaurant.util.DbConnectionn;

public class UserDAOimpl implements UserDAO {

    // ✅ INSERT (NO user_id)
    private static final String INSERT =
            "INSERT INTO user (username,password,email,phone,address,role,created_at,last_login_date) VALUES (?,?,?,?,?,?,?,?)";

    private static final String SELECT =
            "SELECT * FROM user WHERE user_id=?";

    private static final String UPDATE =
            "UPDATE user SET username=?, password=?, email=?, phone=?, address=?, role=?, last_login_date=? WHERE user_id=?";

    private static final String DELETE =
            "DELETE FROM user WHERE user_id=?";

    // ✅ ADD USER
    @Override
    public int addUser(User user) {

        int res = 0;

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(INSERT)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setString(6, "customer"); // default role
            ps.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            ps.setTimestamp(8, new Timestamp(System.currentTimeMillis()));

            res = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return res;
    }

    // ✅ VALIDATE LOGIN
    public boolean validateUser(String username, String password) {

        boolean isValid = false;

        String sql = "SELECT * FROM user WHERE username=? AND password=?";

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                isValid = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return isValid;
    }

    // ✅ CHECK USER EXISTS
    public boolean isUserExists(String username) {

        boolean exists = false;

        String sql = "SELECT * FROM user WHERE username=?";

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                exists = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    // ✅ GET USER BY ID
    @Override
    public User getUser(int userId) {

        User user = null;

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(SELECT)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("address"),
                        rs.getString("role"),
                        rs.getTimestamp("created_at"),
                        rs.getTimestamp("last_login_date")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    // ✅ UPDATE USER
    @Override
    public void updateUser(User user) {

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(UPDATE)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPhone());
            ps.setString(5, user.getAddress());
            ps.setString(6, user.getRole());
            ps.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
            ps.setInt(8, user.getUserId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ DELETE USER
    @Override
    public void deleteUser(int userId) {

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(DELETE)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ GET ALL USERS
    @Override
    public List<User> getAllUser() {

        List<User> users = new ArrayList<>();

        String sql = "SELECT * FROM user";

        try (Connection con = DbConnectionn.getDbConnectionn();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User u = new User();

                u.setUserId(rs.getInt("user_id"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setEmail(rs.getString("email"));
                u.setPhone(rs.getString("phone"));
                u.setAddress(rs.getString("address"));
                u.setRole(rs.getString("role"));

                users.add(u);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }
}
