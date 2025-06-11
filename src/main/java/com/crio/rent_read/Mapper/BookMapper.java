package com.crio.rent_read.Mapper;

import com.crio.rent_read.DTO.ResponseDTO.BookResponseDto;
import com.crio.rent_read.Entity.Book;

public class BookMapper {
    public static BookResponseDto convertToDto(Book book){
        BookResponseDto response=new BookResponseDto();
        response.setAuthor(book.getAuthor());
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setAvailabilityStatus(book.getAvailabilityStatus());
        response.setGenre(book.getGenre());
        return response;
    }
}
