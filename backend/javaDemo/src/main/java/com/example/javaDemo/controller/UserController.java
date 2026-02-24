package com.example.javaDemo.controller;

import org.springframework.web.bind.annotation.*;
import com.example.javaDemo.model.*;
import com.example.javaDemo.repository.UserRepository;
import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("/users")
public class UserController {
    private final UserRepository repo;
    public UserController(UserRepository repo){this.repo=repo;}

    @PostMapping
    public User createUser(@RequestBody User user){return repo.save(user);}

    @GetMapping
    public List<User> getAllUsers(){return repo.findAll();}

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user){
        User existing = repo.findById(id).orElseThrow(()->new RuntimeException("User not found"));
        existing.setName(user.getName());
        existing.setEmail(user.getEmail());
        return repo.save(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id){repo.deleteById(id);}
}
