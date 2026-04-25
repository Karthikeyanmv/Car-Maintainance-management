package com.example.finalproject.Repository;


import com.example.finalproject.Model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface customerRepository extends JpaRepository<Book,Integer>
{

}
