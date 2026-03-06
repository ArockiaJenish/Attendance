package com.jenish.demo.model;

import java.sql.Date;
import java.sql.Time;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

//@Data
@Entity
public class Attendance {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String status;
	private Time logIn;
	private Time logOut;
	private Time workedTime;
	private Date date;
	private int stuId;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Time getLogIn() {
		return logIn;
	}

	public void setLogIn(Time logIn) {
		this.logIn = logIn;
	}

	public Time getLogOut() {
		return logOut;
	}

	public void setLogOut(Time logOut) {
		this.logOut = logOut;
	}

	public Time getWorkedTime() {
		return workedTime;
	}

	public void setWorkedTime(Time workedTime) {
		this.workedTime = workedTime;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public int getStuId() {
		return stuId;
	}

	public void setStuId(int stuId) {
		this.stuId = stuId;
	}

	public Attendance(int id, String status, Time logIn, Time logOut, Time workedTime, Date date, int stuId) {
		super();
		this.id = id;
		this.status = status;
		this.logIn = logIn;
		this.logOut = logOut;
		this.workedTime = workedTime;
		this.date = date;
		this.stuId = stuId;
	}

	public Attendance() {
		super();
	}

}
