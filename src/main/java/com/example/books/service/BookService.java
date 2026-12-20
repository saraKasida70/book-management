package com.example.books.service;

import com.example.books.model.Book;
import com.example.books.repository.IBookRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class BookService implements IBookService {

    private final IBookRepository bookRepository;

    public BookService(IBookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book addBook(Book book) {

        if (book.getTitle() == null ||
                book.getTitle().isBlank()) {
            throw new IllegalArgumentException(
                    "Book title must not be empty");
        }

        if (book.getAuthor() == null ||
                book.getAuthor().isBlank()) {
            throw new IllegalArgumentException(
                    "Book author must not be empty");
        }

        return bookRepository.save(book);
    }

    @Override
    public void deleteBook(Long id) {

        if (!bookRepository.deleteById(id)) {
            throw new NoSuchElementException(
                    "Book with id " + id + " not found");
        }
    }
}