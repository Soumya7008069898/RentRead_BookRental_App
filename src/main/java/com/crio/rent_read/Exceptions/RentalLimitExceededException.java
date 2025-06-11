package com.crio.rent_read.Exceptions;

public class RentalLimitExceededException extends RuntimeException {
    public RentalLimitExceededException(String message){
        super(message);
    }
}
