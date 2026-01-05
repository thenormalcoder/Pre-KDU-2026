package com.example.bookinventory.controller;

import java.util.List;
import com.example.bookinventory.model.Book;
import com.example.bookinventory.service.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;
    
    public BookController(BookService service) {
        this.service = service;
    }
    
    @GetMapping("/ping")
    public String ping() {
        return "BookController is working";
    }
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(service.getAllBooks());
    }
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book saved = service.addBook(book);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBook(id));
    }
    
    @DeleteMapping("/{id}")
public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
    service.deleteBook(id);
    return ResponseEntity.noContent().build();
}

  @GetMapping("/search")
    public ResponseEntity<List<Book>> searchBooksByAuthor(@RequestParam String author) {
        List<Book> matchingBooks = service.findbooksbyauthor(author);
        
        if (matchingBooks.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(matchingBooks); 
    }
}


// {
//   "title": "Effective Java",
//   "author": "Joshua Bloch",
//   "price": 650
// }