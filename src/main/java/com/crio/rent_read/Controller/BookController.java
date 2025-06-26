package com.crio.rent_read.Controller;

import jakarta.validation.Valid;
import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.DTO.ResponseDTO.BookResponseDto;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Mapper.BookMapper;
import com.crio.rent_read.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/books")
public class BookController {
    
    @Autowired
    private BookService bookService;
    //controller method which allows only ADMIN to create book
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<BookResponseDto> createBook(@Valid @RequestBody BookRequestDto request){
        Book book=bookService.createBook(request);
        BookResponseDto response=BookMapper.convertToDto(book);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    //controller method which allows only ADMIN to update book
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{bookId}")
    public ResponseEntity<BookResponseDto> updateBook(@PathVariable("bookId") Long bookId,@Valid @RequestBody BookRequestWithIdDto request){
        Book book=bookService.updateBook(bookId, request);
        BookResponseDto response=BookMapper.convertToDto(book);
        return ResponseEntity.status(HttpStatus.OK).body(response);
    } 
    //controller method which allows only ADMIN role to delete book
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable("bookId") Long bookId){
        bookService.deleteBook(bookId);
        return ResponseEntity.noContent().build();
    }
}
