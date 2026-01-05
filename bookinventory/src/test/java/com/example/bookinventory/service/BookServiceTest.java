package com.example.bookinventory.service;

import com.example.bookinventory.model.Book;
import com.example.bookinventory.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class BookServiceTest {

    private BookService bookService;

    @BeforeEach
    void setUp() {
        BookRepository repository = new BookRepository();
        bookService = new BookService(repository);
    }

    @Test
    void addBook_success() {
        Book book = new Book(null, "Clean Code", "Robert Martin", BigDecimal.valueOf(500));
        Book saved = bookService.addBook(book);

        assertNotNull(saved.getId());
        assertEquals("Clean Code", saved.getTitle());
    }

    @Test
    void addBook_missingTitle_shouldThrowException() {
        Book book = new Book(null, "", "Author", BigDecimal.valueOf(100));
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));
    }

    @Test
    void addBook_negativePrice_shouldThrowException() {
        Book book = new Book(null, "Java", "Author", BigDecimal.valueOf(-10));
        assertThrows(IllegalArgumentException.class,
                () -> bookService.addBook(book));
    }

    @Test
    void getBook_notFound_shouldThrowException() {
        assertThrows(RuntimeException.class,
                () -> bookService.getBook(999L));
    }
}
