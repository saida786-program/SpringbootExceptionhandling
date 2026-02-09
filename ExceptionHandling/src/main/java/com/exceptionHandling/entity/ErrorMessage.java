package com.exceptionHandling.entity;

import java.sql.Timestamp;
import java.time.LocalDate;

public class ErrorMessage {
	
	private LocalDate time;
	
	private String message;
	
	private String detls;

	public LocalDate getTime() {
		return time;
	}

	public void setTime(LocalDate time) {
		this.time = time;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getDetls() {
		return detls;
	}

	public void setDetls(String detls) {
		this.detls = detls;
	}

	public ErrorMessage(LocalDate time, String message, String detls) {
		super();
		this.time = time;
		this.message = message;
		this.detls = detls;
	}
	
	
	

}
