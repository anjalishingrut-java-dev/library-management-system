package com.example.library_management_system.controller;


import com.example.library_management_system.entity.Book;
import com.example.library_management_system.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookRestController {

    @Autowired
    private BookService service;

    @PostMapping("/save")
    public Book saveBook(
            @RequestBody Book book){

        return service.saveBook(book);
    }

    @GetMapping
    public List<Book> getAllBooks(){

        return service.getAllBooks();
    }


    @PutMapping("/update")
    public Book updateBook(
            @RequestBody Book book){

        return service.saveBook(book);
    }

    @GetMapping("/{id}")
    public Book getBookById(
            @PathVariable Long id){

        return service.getBookById(id);
    }



    @DeleteMapping("/{id}")
    public String deleteBook(
            @PathVariable Long id){

        service.deleteBook(id);

        return "Book Deleted";
    }
}
