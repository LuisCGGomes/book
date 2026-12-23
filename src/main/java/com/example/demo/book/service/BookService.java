package com.example.demo.book.service;

import com.example.demo.book.dto.BookRequest;
import com.example.demo.book.dto.BookResponse;
import com.example.demo.book.entity.Book;
import com.example.demo.book.repository.BookRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book createBook (@Valid BookRequest bookRequest) {
        if (bookRepository.existsByIsbn(bookRequest.isbn())) {
            return null;
        }

        Book newBook = new Book();
        newBook.setAuthor(bookRequest.author());
        newBook.setTitle(bookRequest.title());
        newBook.setIsbn(bookRequest.isbn());
        newBook.setPublishYear(bookRequest.publishYear());
        return bookRepository.save(newBook);
    }

    public Book getBookById(Long id) {
        Optional<Book> book = bookRepository.findById(id);
        return book.orElse(null);
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book updateBook(Long id, BookRequest bookRequest) {
        return null;
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}
