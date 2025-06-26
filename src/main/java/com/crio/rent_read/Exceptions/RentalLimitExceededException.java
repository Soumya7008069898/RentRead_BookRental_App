package com.crio.rent_read.Exceptions;
//exception when rental limit of user exceeded
public class RentalLimitExceededException extends RuntimeException {
    public RentalLimitExceededException(String message){
        super(message);
    }
}
