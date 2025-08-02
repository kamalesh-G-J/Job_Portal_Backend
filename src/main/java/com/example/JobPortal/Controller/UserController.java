package com.example.JobPortal.Controller;

import com.example.JobPortal.Service.UserService;
import com.example.JobPortal.model.User;
import com.example.JobPortal.model.UserDetailsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    UserService userservice;

    @GetMapping("/get")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<User> getUsers() {
        return userservice.getMethod();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_JOBSEEKER', 'ROLE_EMPLOYER')")
    public User getUserById(@PathVariable int userID) {
        return userservice.getUserById(userID);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ROLE_JOBSEEKER', 'ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public String updateUserById(@PathVariable int userID, @RequestBody UserDetailsDto userDetailsDto) {
        return userservice.updateUserById(userID, userDetailsDto);
    }

    @DeleteMapping("/del/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteUserById(@PathVariable int userID) {
        return userservice.deleteUserById(userID);
    }

    @PostMapping("/add")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String addUser(@RequestBody UserDetailsDto userDetailsDto) {
        return userservice.addUser(userDetailsDto);
    }
}
