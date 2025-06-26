package com.crio.rent_read.Service;

import com.crio.rent_read.DTO.RequestDTO.BookRequestDto;
import com.crio.rent_read.DTO.RequestDTO.BookRequestWithIdDto;
import com.crio.rent_read.Entity.Book;
import com.crio.rent_read.Entity.Enum.AvailabilityStatus;
import com.crio.rent_read.Entity.Enum.Genre;
import com.crio.rent_read.Exceptions.ResourceNotFoundException;
import com.crio.rent_read.Repository.BookRepository;
import com.crio.rent_read.Repository.RentalRepository;
import com.crio.rent_read.Service.Implementation.BookServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BookServiceImplTest {
    @InjectMocks
    private BookServiceImpl bookService;

    @Mock
    private BookRepository bookRepository;

    @Mock
    private RentalRepository rentalRepository;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
    //test for creating book
    @Test
    void testCreateBook_ShouldSaveAndReturnBook() {
        BookRequestDto request = new BookRequestDto();
        request.setAuthor("J.K. Rowling");
        request.setTitle("Harry Potter");
        request.setGenre(Genre.FICTION);
        request.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        Book savedBook = new Book();
        savedBook.setId(1L);
        savedBook.setAuthor("J.K. Rowling");
        savedBook.setTitle("Harry Potter");
        savedBook.setGenre(Genre.FICTION);
        savedBook.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        when(bookRepository.save(any(Book.class))).thenReturn(savedBook);

        Book result = bookService.createBook(request);

        assertNotNull(result);
        assertEquals("Harry Potter", result.getTitle());
        verify(bookRepository).save(any(Book.class));
    }
    //test for updating book
    @Test
    void testUpdateBook_ShouldUpdateFieldsAndSave() {
        Long bookId = 1L;

        Book existing = new Book();
        existing.setId(bookId);
        existing.setAuthor("Old Author");
        existing.setTitle("Old Title");
        existing.setGenre(Genre.FICTION);
        existing.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        BookRequestWithIdDto updateRequest = new BookRequestWithIdDto();
        updateRequest.setId(bookId);
        updateRequest.setAuthor("New Author");
        updateRequest.setTitle("New Title");
        updateRequest.setGenre(Genre.NON_FICTION);
        updateRequest.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(existing));
        when(bookRepository.save(any(Book.class))).thenAnswer(i -> i.getArgument(0));

        Book updated = bookService.updateBook(bookId, updateRequest);

        assertEquals("New Author", updated.getAuthor());
        assertEquals("New Title", updated.getTitle());
        assertEquals(Genre.NON_FICTION, updated.getGenre());
        assertEquals(AvailabilityStatus.AVAILABLE,updated.getAvailabilityStatus());
        verify(bookRepository).save(existing);
    }
    //test for deleting the book
    @Test
    void testUpdateBook_BookNotFound_ShouldThrowException() {
        Long bookId = 999L;
        when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

        BookRequestWithIdDto updateRequest = new BookRequestWithIdDto();
        updateRequest.setId(bookId);

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.updateBook(bookId, updateRequest);
        });
    }

    //test for when book get deleted rentals too
    @Test
    void testDeleteBook_ShouldDeleteBookAndRentals() {
        Long bookId = 1L;
        Book book = new Book();
        book.setId(bookId);

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(book));

        bookService.deleteBook(bookId);

        verify(rentalRepository).deleteByBook(book);
        verify(bookRepository).delete(book);
    }
    // test for book not found
    @Test
    void testDeleteBook_BookNotFound_ShouldThrowException() {
        Long bookId = 999L;
        when(bookRepository.findById(bookId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.deleteBook(bookId);
        });

        verify(rentalRepository, never()).deleteByBook(any());
        verify(bookRepository, never()).delete(any());
    }
}
