package com.market.util;

public class BookingConflictException extends Exception {
	
	private String message;
	
	public BookingConflictException(String message) {
		this.message= message;
	}
	
	public String toString() {
		return message;
	}
}
