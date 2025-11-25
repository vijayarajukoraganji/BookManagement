package com.codehunter.BookManagement.Service;

import com.codehunter.BookManagement.Entity.Book;
import com.codehunter.BookManagement.Repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book getBookByName(String bookName) {
        return bookRepository.findBookByTitle(bookName);
    }

    public Book updateBook(Book book) {
        return bookRepository.save(book);
    }

    public void deleteBook(Integer id) {
         bookRepository.deleteById(id);
    }
}
