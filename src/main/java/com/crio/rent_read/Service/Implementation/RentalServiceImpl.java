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

    //service method for creating rent which takes userId and BookId
    @Override
    public Rental rentBook(Long userId, Long bookId) {
        // TODO Auto-generated method stub
        //checks wheter both book and user data are in repository
        Book book=bookRepository.findById(bookId).orElseThrow(()->new ResourceNotFoundException("Book not found"));
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found"));

        //checks the availability status of book
        if(book.getAvailabilityStatus()==AvailabilityStatus.NOT_AVAILABLE){
            throw new BookNotAvailableException("book is not available for rent");
        }

        //checks the total rental of user which should go above 2
        int count=rentalRepository.countByUserAndReturnDateIsNull(user);
        if(count>=2){
            throw new RentalLimitExceededException("User has already reached maximum book rental limit!");
        }
        //setting up the rental data
        Rental rental=new Rental();
        rental.setUser(user);
        rental.setBook(book);
        rental.setRentedAt(LocalDate.now());
        rental.setReturnDate(null);
        //updating the book status and saving it
        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        bookRepository.save(book);
        //saving the rental in repository and return it
        return rentalRepository.save(rental);
    }

    //service method for returning the book
    @Override
    public void returnBook(Long rentalId) {
        // TODO Auto-generated method stub
        //find rental with help of rentalID
        Rental rental = rentalRepository.findById(rentalId)
            .orElseThrow(() -> new ResourceNotFoundException("Rental not found with ID: " + rentalId));

        //checks the return date
        if (rental.getReturnDate() != null) {
            throw new IllegalStateException("Book has already been returned.");
        }
        //set the return date
        rental.setReturnDate(LocalDate.now());
        //update the status of book and save
        Book book = rental.getBook();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        bookRepository.save(book);
        rentalRepository.save(rental);
    }
    //return the list of active rentals
    @Override
    public List<Rental> getActiveRentalsByUser(Long userId) {
        // TODO Auto-generated method stub
        User user=userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User not found with id: "+userId));
        return rentalRepository.findByUserAndReturnDateIsNull(user);
    }
      
}
