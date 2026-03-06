package com.jenish.demo.dto;

import java.sql.Date;
import java.sql.Time;

import lombok.Data;

//@Data
public class LogDto {

	private Time checkIn;
	private Time checkOut;
	private Date date;
	private Time totTime;

	public LogDto(Time checkIn, Time checkOut, Date date, Time totTime) {
		super();
		this.checkIn = checkIn;
		this.checkOut = checkOut;
		this.date = date;
		this.totTime = totTime;
	}

	public Time getCheckIn() {
		return checkIn;
	}

	public LogDto() {
		super();
	}

	public void setCheckIn(Time checkIn) {
		this.checkIn = checkIn;
	}

	public Time getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(Time checkOut) {
		this.checkOut = checkOut;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Time getTotTime() {
		return totTime;
	}

	public void setTotTime(Time totTime) {
		this.totTime = totTime;
	}

}
