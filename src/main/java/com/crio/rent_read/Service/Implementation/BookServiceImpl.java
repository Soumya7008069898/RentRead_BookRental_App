package com.crio.rent_read.Service.Implementation;

import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Exceptions.ResourceNotFoundException;
import com.crio.rent_read.Repository.BookRepository;
import com.crio.rent_read.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public Book createBook(BookRequestDto request) {
        // TODO Auto-generated method stub
        Book book=new Book();
        book.setAuthor(request.getAuthor());
        book.setTitle(request.getTitle());
        book.setGenre(request.getGenre());
        book.setAvailabilityStatus(request.getAvailabilityStatus());
        return bookRepository.save(book);
    }

    @Override
    public Book updateBook(Long Id,BookRequestWithIdDto book) {
        // TODO Auto-generated method stub
        Book b=bookRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("Book not found of id: "+Id));
        b.setAuthor(book.getAuthor());
        b.setTitle(book.getTitle());
        b.setAvailabilityStatus(book.getAvailabilityStatus());
        b.setGenre(book.getGenre());
        return bookRepository.save(b);
    }

    @Override
    public void deleteBook(Long bookId) {
        // TODO Auto-generated method stub
        Book book=bookRepository.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("book not found of id: "+bookId));
        bookRepository.delete(book);
    }
    
}
