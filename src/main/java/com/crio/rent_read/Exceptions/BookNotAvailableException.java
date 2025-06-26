package com.crio.rent_read.Exceptions;
//exception for book not available for rent
public class BookNotAvailableException extends RuntimeException{
    public BookNotAvailableException(String message){
        super(message);
    }
}
