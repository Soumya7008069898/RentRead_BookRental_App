package com.crio.rent_read.Service.Implementation;

import java.time.LocalDate;
import java.util.List;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Entity.Rental;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Exceptions.BookNotAvailableException;
import com.crio.rent_read.Exceptions.RentalLimitExceededException;
import com.crio.rent_read.Exceptions.ResourceNotFoundException;
import com.crio.rent_read.Repository.BookRepository;
import com.crio.rent_read.Repository.RentalRepository;
import com.crio.rent_read.Repository.UserRepository;
import com.crio.rent_read.Service.RentalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RentalServiceImpl implements RentalService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private RentalRepository rentalRepository;

    @Override
    public Rental rentBook(Long userId, Long bookId) {
        // TODO Auto-generated method stub
        Book book=bookRepository.findById(bookId).orElseThrow(()->new ResourceNotFoundException("Book not found"));
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found"));

        if(book.getAvailabilityStatus()==AvailabilityStatus.NOT_AVAILABLE){
            throw new BookNotAvailableException("book is not available for rent");
        }

        int count=rentalRepository.countByUserAndReturnDateIsNull(user);
        if(count>=2){
            throw new RentalLimitExceededException("User has already reached maximum book rental limit!");
        }

        Rental rental=new Rental();
        rental.setUser(user);
        rental.setBook(book);
        rental.setRentedAt(LocalDate.now());
        rental.setReturnDate(null);

        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        bookRepository.save(book);

        return rentalRepository.save(rental);
    }

    @Override
    public void returnBook(Long rentalId) {
        // TODO Auto-generated method stub
        Rental rental = rentalRepository.findById(rentalId)
            .orElseThrow(() -> new ResourceNotFoundException("Rental not found with ID: " + rentalId));

        if (rental.getReturnDate() != null) {
            throw new IllegalStateException("Book has already been returned.");
        }

        rental.setReturnDate(LocalDate.now());

        Book book = rental.getBook();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        bookRepository.save(book);
        rentalRepository.save(rental);
    }

    @Override
    public List<Rental> getActiveRentalsByUser(Long userId) {
        // TODO Auto-generated method stub
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found with id: "+userId));
        return rentalRepository.findByUserAndReturnDateIsNull(user);
    }
      
}
