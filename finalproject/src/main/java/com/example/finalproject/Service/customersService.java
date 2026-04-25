package com.example.finalproject.Service;

import com.example.finalproject.Model.Book;

import java.util.List;
import java.util.Optional;

public interface customersService {
    List<Book> getAllcustomers();
    Optional<Book> getcustomerbyid(int id);
    Book save(Book book);
    void delete(int id);
}
