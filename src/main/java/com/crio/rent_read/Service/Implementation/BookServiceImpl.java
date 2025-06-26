package com.crio.rent_read.Service.Implementation;

import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.Entity.Book;
import org.springframework.transaction.annotation.Transactional;
import com.crio.rent_read.Exceptions.ResourceNotFoundException;
import com.crio.rent_read.Repository.BookRepository;
import com.crio.rent_read.Repository.RentalRepository;
import com.crio.rent_read.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private RentalRepository rentalRepository;
    //service method for creating the book and returning it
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
    //service method for updating the book and saving it 
    @Override
    public Book updateBook(Long Id,BookRequestWithIdDto book) {
        // TODO Auto-generated method stub
        //finds the book if present in repository or not
        Book b=bookRepository.findById(Id).orElseThrow(()->new ResourceNotFoundException("Book not found of id: "+Id));
        b.setAuthor(book.getAuthor());
        b.setTitle(book.getTitle());
        b.setAvailabilityStatus(book.getAvailabilityStatus());
        b.setGenre(book.getGenre());
        return bookRepository.save(b);
    }
    //service method to delete the book.
    @Transactional
    @Override
    public void deleteBook(Long bookId) {   //add remove of rentals along with books and modify the repo method.
        // TODO Auto-generated method stub
        Book book=bookRepository.findById(bookId).orElseThrow(()-> new ResourceNotFoundException("book not found of id: "+bookId));
        rentalRepository.deleteByBook(book);
        bookRepository.delete(book);
    }
    
}
