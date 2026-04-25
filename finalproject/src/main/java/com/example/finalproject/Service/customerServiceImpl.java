package com.example.finalproject.Service;

import com.example.finalproject.Model.Book;
import com.example.finalproject.Repository.customerRepository;
import org.springframework.stereotype.Service;
import com.example.finalproject.Service.customersService;

import java.util.List;
import java.util.Optional;

@Service

public class customerServiceImpl implements customersService {
    private final customerRepository customerRepository;
    public customerServiceImpl(customerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Book> getAllcustomers() {
        return customerRepository.findAll();
    }

    @Override
    public Optional<Book> getcustomerbyid(int id) {
        return customerRepository.findById(id);
    }

    @Override
    public Book save(Book book) {
        return customerRepository.save(book);
    }

    @Override
    public void delete(int id) {
        customerRepository.deleteById(id);
    }
}
