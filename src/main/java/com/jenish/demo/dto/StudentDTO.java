package com.jenish.demo.dto;

import java.sql.Time;

import lombok.Data;

//@Data
public class StudentDTO {

	private int id;
	private String name;
	private String email;
	private boolean isCheckIn;
	private Time loginTime;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public boolean isCheckIn() {
		return isCheckIn;
	}

	public void setCheckIn(boolean isCheckIn) {
		this.isCheckIn = isCheckIn;
	}

	public Time getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(Time loginTime) {
		this.loginTime = loginTime;
	}

	public StudentDTO(int id, String name, String email, boolean isCheckIn, Time loginTime) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.isCheckIn = isCheckIn;
		this.loginTime = loginTime;
	}

	public StudentDTO() {
		super();
	}

}
