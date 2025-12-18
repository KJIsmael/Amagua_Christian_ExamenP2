package com.BanQuito.Feriado.demo.exception;

public class HolidayAlreadyExistsException extends RuntimeException {

    public HolidayAlreadyExistsException(String message) {
        super(message);
    }
}
