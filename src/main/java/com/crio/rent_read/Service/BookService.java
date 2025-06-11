package com.crio.rent_read.Service;

import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.Entity.Book;

public interface BookService {
    Book createBook(BookRequestDto request);
    Book updateBook(Long id,BookRequestWithIdDto book);
    void deleteBook(Long bookId);
}
