package com.crio.rent_read;

import com.crio.rent_read.Controller.RentalController;
import com.crio.rent_read.DTO.ResponseDTO.RentalResponseDto;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Entity.Rental;
import com.crio.rent_read.Entity.User;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
//import com.crio.rent_read.Mapper.RentalMapper;
import com.crio.rent_read.Service.RentalService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RentalControllerTest {
    @Mock
    private RentalService rentalService;

    @InjectMocks
    private RentalController rentalController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateRental() {
        // Arrange
        Long userId = 1L;
        Long bookId = 2L;
        User user = User.builder().id(userId).build();
        Book book = Book.builder().id(bookId).availabilityStatus(AvailabilityStatus.NOT_AVAILABLE).build();

        Rental rental = Rental.builder()
                              .id(10L)
                              .user(user)
                              .book(book)
                              .rentedAt(LocalDate.now())
                              .returnDate(null)
                              .build();

        when(rentalService.rentBook(userId, bookId)).thenReturn(rental);

        // Act
        ResponseEntity<RentalResponseDto> response = rentalController.createRental(userId, bookId);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(10L, response.getBody().getId());
        // assertEquals(userId, response.getBody().getId());
        // assertEquals(bookId, response.getBody().getId());
    }

    @Test
    void testReturnBook() {
        // Arrange
        Long rentalId = 100L;
        doNothing().when(rentalService).returnBook(rentalId);

        // Act
        ResponseEntity<Void> response = rentalController.returnBook(rentalId);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(rentalService, times(1)).returnBook(rentalId);
    }

    @Test
    void testGetActiveRentals() {
        // Arrange
        Long userId = 1L;
        Book book = Book.builder().id(5L).build();
        Rental rental = Rental.builder()
                              .id(101L)
                              .user(User.builder().id(userId).build())
                              .book(book)
                              .rentedAt(LocalDate.now())
                              .returnDate(null)
                              .build();

        when(rentalService.getActiveRentalsByUser(userId)).thenReturn(List.of(rental));

        // Act
        ResponseEntity<List<RentalResponseDto>> response = rentalController.getActiveRentals(userId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
       // assertEquals(userId, response.getBody().get(0).getId());
    }
}
