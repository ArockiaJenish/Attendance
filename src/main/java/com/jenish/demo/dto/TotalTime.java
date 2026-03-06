package com.jenish.demo.dto;

import java.sql.Date;
import java.sql.Time;
import java.util.List;

import com.jenish.demo.model.TimeLogs;

import lombok.Data;

@Data
public class TotalTime {

	private String status;
	private Time loginTime;
	private Time logoutTime;
	private Date date;
	private Time workedTime;
	private Time loggedInTime;
	// private String overAllTime;
	private List<TimeLogs> timeLog;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Time getLoginTime() {
		return loginTime;
	}

	public void setLoginTime(Time loginTime) {
		this.loginTime = loginTime;
	}

	public Time getLogoutTime() {
		return logoutTime;
	}

	public void setLogoutTime(Time logoutTime) {
		this.logoutTime = logoutTime;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Time getWorkedTime() {
		return workedTime;
	}

	public void setWorkedTime(Time workedTime) {
		this.workedTime = workedTime;
	}

	public Time getLoggedInTime() {
		return loggedInTime;
	}

	public void setLoggedInTime(Time loggedInTime) {
		this.loggedInTime = loggedInTime;
	}

	public List<TimeLogs> getTimeLog() {
		return timeLog;
	}

	public TotalTime() {
		super();
	}

	public TotalTime(String status, Time loginTime, Time logoutTime, Date date, Time workedTime, Time loggedInTime,
			List<TimeLogs> timeLog) {
		super();
		this.status = status;
		this.loginTime = loginTime;
		this.logoutTime = logoutTime;
		this.date = date;
		this.workedTime = workedTime;
		this.loggedInTime = loggedInTime;
		this.timeLog = timeLog;
	}

	public void setTimeLog(List<TimeLogs> timeLog) {
		this.timeLog = timeLog;
	}

}
