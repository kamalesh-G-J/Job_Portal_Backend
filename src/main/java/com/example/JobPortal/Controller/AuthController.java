package com.example.JobPortal.Controller;


import com.example.JobPortal.Service.AuthService;
import com.example.JobPortal.model.JwtResponse;
import com.example.JobPortal.model.User;
import com.example.JobPortal.model.UserDetailsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    AuthService authService;

    @PostMapping("/register")
    public String addNewuser(@RequestBody UserDetailsDto register) {
        return authService.addNewUser(register);
    }

    @PostMapping("/login")
    public JwtResponse login(@RequestBody User login) {
        return authService.authenticate(login);
    }
}
