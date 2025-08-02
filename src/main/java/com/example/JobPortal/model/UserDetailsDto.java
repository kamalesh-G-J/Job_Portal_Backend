package com.example.JobPortal.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserDetailsDto {
    private int userID;
    private String userName;
    private String email;
    private String password;
    private Set<String> roleName;
}
