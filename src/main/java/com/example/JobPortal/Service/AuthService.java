package com.example.JobPortal.Service;

import com.example.JobPortal.Jwt.JwtTokenProvider;
import com.example.JobPortal.Repository.RoleRepository;
import com.example.JobPortal.Repository.UserRepository;

import com.example.JobPortal.model.User;
import com.example.JobPortal.model.Roles;
import com.example.JobPortal.model.UserDetailsDto;
import com.example.JobPortal.model.JwtResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository rolesRepository;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider jwtTokenProvider;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String addNewUser(UserDetailsDto userDetailsDto) {
        User user = new User();
        user.setUserName(userDetailsDto.getUserName());
        user.setEmail(userDetailsDto.getEmail());
        user.setPassword(passwordEncoder.encode(userDetailsDto.getPassword()));
        user.setUserName(userDetailsDto.getUserName());

        Set<Roles> roles = new HashSet<>();
        for (String roleName : userDetailsDto.getRoleName()) {
            Roles role = rolesRepository.findByRoleName(roleName)
                    .orElseThrow(() -> new RuntimeException("Role not found: " + roleName));
            roles.add(role);
        }
        user.setRoles(roles);

        userRepository.save(user);
        return "User registered successfully";
    }

    public JwtResponse authenticate(User loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUserName(), loginRequest.getPassword())
        );

        String token = jwtTokenProvider.generateToken(authentication);
        String username = loginRequest.getUserName();
        List<String> roles = authentication.getAuthorities().stream()
                .map(role -> role.getAuthority())
                .collect(Collectors.toList());

        return new JwtResponse(token, username, String.join(",", roles));
    }

    public Optional<User> getUserByUserName(String username) {
        return userRepository.findByUserName(username);
    }
}
