package com.crio.rent_read.Mapper;

import com.crio.rent_read.DTO.ResponseDTO.RentalResponseDto;
import com.crio.rent_read.Entity.Rental;

public class RentalMapper {
    public static RentalResponseDto converToDto(Rental rental) {
        RentalResponseDto response = new RentalResponseDto();
        response.setId(rental.getId());
        response.setBook(BookMapper.convertToDto(rental.getBook()));
        response.setRentedAt(rental.getRentedAt());
        response.setReturnDate(rental.getReturnDate());
        return response;
    }
}
