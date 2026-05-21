package com.example.library_management_system.controller;
import com.example.library_management_system.entity.User;
import com.example.library_management_system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserRestController {

    @Autowired
    private UserService service;

    @PostMapping("/save")
    public User saveUser(@RequestBody User user){

        return service.saveUser(user);
    }

    @GetMapping
    public List<User> getAllUsers(){

        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public User getUserById(
            @PathVariable Long id){

        return service.getUserById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteUser(
            @PathVariable Long id){

        service.deleteUser(id);

        return "User Deleted";
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(
            @RequestBody User user){

        User existingUser =
                service.loginUser(
                        user.getUsername(),
                        user.getPassword()
                );

        if(existingUser != null){

            return ResponseEntity.ok("Login Success");

        }else{

            return ResponseEntity
                    .badRequest()
                    .body("Invalid Username Or Password");
        }
    }

}