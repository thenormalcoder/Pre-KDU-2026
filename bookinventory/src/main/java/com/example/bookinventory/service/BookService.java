package com.example.bookinventory.service;

import com.example.bookinventory.model.Book;
import com.example.bookinventory.repository.BookRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.math.BigDecimal;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book addBook(Book book) {

        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new IllegalArgumentException("Title is mandatory");
        }

        if (book.getPrice() == null || book.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        
        return repository.save(book);
    }
    public List<Book> getAllBooks() {
    return repository.findAll();
}
    public Book getBook(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));
    }

    public void deleteBook(Long id) {
    repository.deleteById(id);
}

   public List<Book> findbooksbyauthor(string author){
    return repository.findAll().stream()
            .filter(book-> book.getAuthor().equalsIgnoreCase(author))
            .collect(Collectors.toList())
   }
}
