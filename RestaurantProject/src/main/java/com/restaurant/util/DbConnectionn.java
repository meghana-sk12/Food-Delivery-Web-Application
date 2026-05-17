package com.restaurant.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnectionn {
	
	private static final String url="jdbc:mysql://localhost:3306/resturant_db";
	private static final String username="root";
	private static final String password="root";
	private static Connection connection;
	
     public  static  Connection  getDbConnectionn() {
        try {
	
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection connection=DriverManager.getConnection(url,username,password);
		return connection;
	        }
        
        catch(ClassNotFoundException e)
        {
        	e.printStackTrace();
        }
        catch(SQLException e)
        {
        	e.printStackTrace();
        }
     
		return connection;
   }

	
}
