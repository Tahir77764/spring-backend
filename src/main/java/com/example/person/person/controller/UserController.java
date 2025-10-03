package com.example.person.person.controller;

import com.example.person.person.model.User;
import com.example.person.person.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@CrossOrigin("http://localhost:5173")
public class UserController {
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/postData")
    public User inputData(@RequestBody User stu){
        return userRepository.save(stu);
    }
    @GetMapping("/getData")
    public Iterable<User> getData() {
        return userRepository.findAll();
    }
    @GetMapping("/findData/{id}")
    public Optional<User> findData(@PathVariable Long id) {
        return userRepository.findById(id);
    }
    @DeleteMapping("/deleteData/{id}")
    public String deleteData(@PathVariable Long id) {
        userRepository.deleteById(id);
        return "Data Deleted";
    }
    @PutMapping("/updateData/{id}")
    public User updateData(@RequestBody User stu) {
        return userRepository.save(stu);
    }
}
