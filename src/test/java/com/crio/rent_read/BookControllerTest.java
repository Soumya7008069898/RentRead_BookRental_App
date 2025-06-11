package com.crio.rent_read;

import com.crio.rent_read.Controller.BookController;
import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.DTO.ResponseDTO.BookResponseDto;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Entity.Enum.Genre;
//import com.crio.rent_read.Mapper.BookMapper;
import com.crio.rent_read.Service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookControllerTest {
    @Mock
    private BookService bookService;

    @InjectMocks
    private BookController bookController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateBook() {
        // Arrange
        BookRequestDto request = new BookRequestDto("Title A", "Author A", Genre.FICTION, AvailabilityStatus.AVAILABLE);
        Book book = Book.builder()
                        .id(1L)
                        .title("Title A")
                        .author("Author A")
                        .genre(Genre.FICTION)
                        .availabilityStatus(AvailabilityStatus.AVAILABLE)
                        .build();

        when(bookService.createBook(request)).thenReturn(book);

        // Act
        ResponseEntity<BookResponseDto> response = bookController.createBook(request);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Title A", response.getBody().getTitle());
        assertEquals("Author A", response.getBody().getAuthor());
    }

    @Test
    void testUpdateBook() {
        // Arrange
        Long bookId = 1L;
        BookRequestWithIdDto request = new BookRequestWithIdDto(bookId, "Title B", "Author B", Genre.NON_FICTION, AvailabilityStatus.NOT_AVAILABLE);
        Book updatedBook = Book.builder()
                               .id(bookId)
                               .title("Title B")
                               .author("Author B")
                               .genre(Genre.NON_FICTION)
                               .availabilityStatus(AvailabilityStatus.NOT_AVAILABLE)
                               .build();

        when(bookService.updateBook(bookId, request)).thenReturn(updatedBook);

        // Act
        ResponseEntity<BookResponseDto> response = bookController.updateBook(bookId, request);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Title B", response.getBody().getTitle());
        assertEquals(Genre.NON_FICTION, response.getBody().getGenre());
    }

    @Test
    void testDeleteBook() {
        // Arrange
        Long bookId = 1L;
        doNothing().when(bookService).deleteBook(bookId);

        // Act
        ResponseEntity<Void> response = bookController.deleteBook(bookId);

        // Assert
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        verify(bookService, times(1)).deleteBook(bookId);
    }
}
