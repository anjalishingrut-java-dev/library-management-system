package com.example.library_management_system.controller;

import com.example.library_management_system.entity.User;
import com.example.library_management_system.repository.UserRepository;
import com.example.library_management_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PageController {


    @GetMapping("/login")
    public String loginPage(){

        return "login";
    }

    @GetMapping("/register")
    public String registerPage(){

        return "register";
    }

    @GetMapping("/home")
    public String homePage(){

        return "home";
    }

    @GetMapping("/addBook")
    public String addBookPage(){

        return "add-book";
    }

    @GetMapping("/bookList")
    public String bookListPage(){

        return "book-list";
    }

    @GetMapping("/updateBook/{id}")
    public String updateBookPage(){

        return "update-book";
    }

    @GetMapping("/bookDetails/{id}")
    public String bookDetailsPage(){

        return "book-details";
    }

}
