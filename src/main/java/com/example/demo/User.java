package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class User {
	
	@Id
	private long Id;
	private String username;
	private String password;
	
	public User() {
		System.out.println("This is the Default Constructor in the following parameters");
	}

	public User(long id, String username, String password) {
		super();
		Id = id;
		this.username = username;
		this.password = password;
		System.out.println("This is the parameterized constructor in the parameters filed");
	}

	public long getId() {
		return Id;
	}

	public void setId(long id) {
		Id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	

}
