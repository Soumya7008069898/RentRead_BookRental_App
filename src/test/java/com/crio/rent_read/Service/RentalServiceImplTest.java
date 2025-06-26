package com.crio.rent_read.Service;

import com.crio.rent_read.Entity.*;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Exceptions.*;
import com.crio.rent_read.Repository.BookRepository;
import com.crio.rent_read.Repository.RentalRepository;
import com.crio.rent_read.Repository.UserRepository;
import com.crio.rent_read.Service.Implementation.RentalServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDate;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RentalServiceImplTest {
    @InjectMocks
    private RentalServiceImpl rentalService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private RentalRepository rentalRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    //test for book not found
    @Test
    void testRentBook_BookNotFound_ShouldThrowException() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            rentalService.rentBook(1L, 1L);
        });
    }

    //test user not found for renting
    @Test
    void testRentBook_UserNotFound_ShouldThrowException() {
        Book book = new Book();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            rentalService.rentBook(1L, 1L);
        });
    }

    //test for book not available for rental
    @Test
    void testRentBook_BookNotAvailable_ShouldThrowException() {
        Book book = new Book();
        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        assertThrows(BookNotAvailableException.class, () -> {
            rentalService.rentBook(1L, 1L);
        });
    }
    
    //test for user limit exceeded
    @Test
    void testRentBook_UserReachedLimit_ShouldThrowException() {
        Book book = new Book();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(rentalRepository.countByUserAndReturnDateIsNull(user)).thenReturn(2);

        assertThrows(RentalLimitExceededException.class, () -> {
            rentalService.rentBook(1L, 1L);
        });
    }

    //test for successful rental
    @Test
    void testRentBook_SuccessfulRental() {
        Book book = new Book();
        book.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(book));

        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        when(rentalRepository.countByUserAndReturnDateIsNull(user)).thenReturn(1);

        Rental rental = new Rental();
        rental.setBook(book);
        rental.setUser(user);
        rental.setRentedAt(LocalDate.now());

        when(rentalRepository.save(any(Rental.class))).thenReturn(rental);

        Rental result = rentalService.rentBook(1L, 1L);

        assertNotNull(result);
        assertEquals(user, result.getUser());
        assertEquals(book, result.getBook());
        assertEquals(AvailabilityStatus.NOT_AVAILABLE, book.getAvailabilityStatus());
        verify(bookRepository).save(book);
        verify(rentalRepository).save(any(Rental.class));
    }

    //test for rental not found
    @Test
    void testReturnBook_RentalNotFound_ShouldThrowException() {
        when(rentalRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            rentalService.returnBook(1L);
        });
    }
    
    //test for book already returned
    @Test
    void testReturnBook_AlreadyReturned_ShouldThrowException() {
        Rental rental = new Rental();
        rental.setReturnDate(LocalDate.now());
        when(rentalRepository.findById(1L)).thenReturn(Optional.of(rental));

        assertThrows(IllegalStateException.class, () -> {
            rentalService.returnBook(1L);
        });
    }

    //test for returning the book
    @Test
    void testReturnBook_SuccessfulReturn() {
        Book book = new Book();
        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);

        Rental rental = new Rental();
        rental.setBook(book);
        rental.setReturnDate(null);

        when(rentalRepository.findById(1L)).thenReturn(Optional.of(rental));

        rentalService.returnBook(1L);

        assertNotNull(rental.getReturnDate());
        assertEquals(AvailabilityStatus.AVAILABLE, book.getAvailabilityStatus());
        verify(bookRepository).save(book);
        verify(rentalRepository).save(rental);
    }

    //test for getting active rentals
    @Test
    void testGetActiveRentalsByUser_ShouldReturnList() {
        User user = new User();
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        List<Rental> rentals = Arrays.asList(new Rental(), new Rental());
        when(rentalRepository.findByUserAndReturnDateIsNull(user)).thenReturn(rentals);

        List<Rental> result = rentalService.getActiveRentalsByUser(1L);

        assertEquals(2, result.size());
        verify(rentalRepository).findByUserAndReturnDateIsNull(user);
    }
}
