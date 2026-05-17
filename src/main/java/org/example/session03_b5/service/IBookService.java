package org.example.session03_b5.service;

import org.example.session03_b5.model.entity.Book;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IBookService {
    List<Book> getAllBook();
    Book getBookById(Long id);
    Book addBook(Book book);
    ResponseEntity<?> updateBook(Book book);
    String deleteBookById(Long id);
    List<Book> findAllBookAndSearchAuthor(String authorName);
}
