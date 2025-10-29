package com.example.bookstore.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.bookstore.model.Book;
import com.example.bookstore.repository.BookRepository;

@Service
public class BookService {
    @Autowired
    private BookRepository repo;

    //Get all books
    public List<Book> getAllBooks(){
        return repo.findAll();
    }

    //Get books by id
    public Optional<Book> getBookById(Long id){
        return repo.findById(id);
    }

    //Add or update book
    public Book addBook(Book book){
        return repo.save(book);
    }

    public boolean deleteBook(Long id) {
    if (repo.existsById(id)) {
        repo.deleteById(id);
        return true;
    } else {
        return false;
    }
}

}
