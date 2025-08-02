package com.example.JobPortal.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Profile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int profileID;
    private String Name;
    private String phoneNumber;
    private String address;
    private String education;
    private String experience;
    private String skills;
    private String resumeUrl;

    @OneToOne
    @JoinColumn(name="user_id")
    private User user;

}
