package com.example.bookinventory.repository;

import com.example.bookinventory.model.Book;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class BookRepository {

    private final Map<Long, Book> storage = new HashMap<>();
    private long idCounter = 1;

    public Book save(Book book) {
        book.setId(idCounter++);
        storage.put(book.getId(), book);
        System.out.println("Current books: " + storage);
        return book;
    }
    
    public List<Book> findAll() {
    return new ArrayList<>(storage.values());
}
    public Optional<Book> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    public void deleteById(Long id) {
    if (!storage.containsKey(id)) {
        throw new RuntimeException("Book not found");
    }
    storage.remove(id);
}
   public List<Book> findbyauthor(string author);
   

}


