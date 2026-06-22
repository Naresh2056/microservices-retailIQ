package com.example.controller;

import com.example.entity.User;
import com.example.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final UserService service;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public User add(@RequestBody @Valid User user) {
        if (user.getPassword() != null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return service.save(user);
    }

    @GetMapping("/find/{id}")
    public User get(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping("/fetchAll")
    public List<User> fetchAll() {
        return service.getAllUsers();
    }

    @GetMapping("/fetchAllPaginated")
    public Page<User> getAll(
            @RequestParam int pgno,
            @RequestParam int size,
            @RequestParam String sorting,
            @RequestParam boolean asc) {
        return service.getAll(
                PageRequest.of(pgno, size,
                        asc ? Sort.by(sorting).ascending()
                                : Sort.by(sorting).descending()));
    }

    @PutMapping("/update/{id}")
    public User update(@PathVariable Long id,
                       @RequestBody @Valid User user) {
        return service.update(
                id,
                user.getName(),
                user.getEmail(),
                user.getPhone(),
                user.getRole()
        );
    }

    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "User deleted successfully";
    }

    @PutMapping("/approve/{id}")
    public String approve(@PathVariable Long id) {
        service.approveUser(id);
        return "User approved";
    }

    @PutMapping("/reject/{id}")
    public String reject(@PathVariable Long id) {
        service.rejectUser(id);
        return "User rejected";
    }

    @GetMapping("/pending")
    public List<User> pending() {
        return service.getPendingUsers();
    }
}