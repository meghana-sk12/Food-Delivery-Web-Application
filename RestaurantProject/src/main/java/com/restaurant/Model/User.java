package com.restaurant.Model;

import java.sql.Timestamp;



public class User {
private int userId;
private String username;
private String password;
private String email;
private String phone;
private String address;
private String role;
private Timestamp createdAt;
private Timestamp lastLoginDate;


	
public User() {
    	
    }



//✅ Constructor for Register
public User(String username, String password, String email,
        String phone, String address) {

this.username = username;
this.password = password;
this.email = email;
this.phone = phone;
this.address = address;
}

	
	public User(int userId, String username, String password, String email, String phone, String address, String role) {
		super();
		this.userId = userId;
		this.username = username;
		this.password = password;
		this.email = email;
		this.phone = phone;
		this.address = address;
		this.role = role;
	}
	

    

    public User(int userId, String username, String password, String email,
                String phone, String address, String role,
               Timestamp createdAt, Timestamp lastLoginDate) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.role = role;
        this.createdAt = createdAt;
        this.lastLoginDate = lastLoginDate;
    }

    public int getUserId() 
    {
    	return userId;
    }
    public void setUserId(int userId)
    { 
    	this.userId = userId; 
    }

    public String getUsername()
    { 
    	return username;
    }
    public void setUsername(String username)
    { 
    	this.username = username; 
    }

    public String getPassword() 
    {	
    return password; 
    }
    public void setPassword(String password)
    { 
    	this.password = password; 
    }

    public String getEmail() 
    { 
    	return email; 
    }
    public void setEmail(String email)
    { 
    	this.email = email; 
    }

    public String getPhone() 
    { 
    	return phone; 
    }
    public void setPhone(String phone)
    {
    	this.phone = phone; 
    }

    public String getAddress()
    { 
    	return address; 
    }
    public void setAddress(String address)
    { 
    	this.address = address; 
    }

    public String getRole() 
    {
    	return role; 
    }
    public void setRole(String role) 
    { 
    	this.role = role;
    }

    public Timestamp getCreatedAt() 
    {
    	return createdAt; 
    }
    public void setCreatedAt(Timestamp createdAt) 
    { 
    	this.createdAt = createdAt;
    }

    public Timestamp getLastLoginDate()
    { 
    	return lastLoginDate; 
    }
    public void setLastLoginDate(Timestamp lastLoginDate) 
    { 
    	this.lastLoginDate = lastLoginDate; 
    }
}



