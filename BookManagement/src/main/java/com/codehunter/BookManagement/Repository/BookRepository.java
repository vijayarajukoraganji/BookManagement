package com.codehunter.BookManagement.Repository;

import com.codehunter.BookManagement.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
    Book findBookByTitle(String bookName);
}
