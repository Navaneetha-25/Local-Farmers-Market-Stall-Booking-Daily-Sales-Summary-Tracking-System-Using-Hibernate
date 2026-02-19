package com.market.util;

public class ActiveBookingExistException extends Exception{
    private String message;

    public ActiveBookingExistException(String message) {
        this.message = message;
    }

    public String toString() {
        return message;
    }
}
