package com.restaurant.daoimpl;


	

	import java.sql.Connection;
	import java.sql.PreparedStatement;

	import com.restaurant.Model.Register;
	import com.restaurant.dao.RegisterDAO;
	import com.restaurant.util.DbConnectionn;

	public class RegisterDAOImpl implements RegisterDAO {

	    public void addUser(Register user) {

	        try (Connection con = DbConnectionn.getDbConnectionn()) {

	            String sql = "INSERT INTO users(name,email,age,address,password) VALUES(?,?,?,?,?)";

	            PreparedStatement ps = con.prepareStatement(sql);

	            ps.setString(1, user.getName());
	            ps.setString(2, user.getEmail());
	            ps.setInt(3, user.getAge());
	            ps.setString(4, user.getAddress());
	            ps.setString(5, user.getPassword());

	            ps.executeUpdate();

	            System.out.println("User Registered Successfully");

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}


