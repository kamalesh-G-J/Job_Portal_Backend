package com.example.JobPortal.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int jobID;
    private String job_title;
    private String description;
    private String location;
    private String company;
    private double salary;
    private String jobType;
    private LocalDate postedDate;


    @ManyToOne
    @JoinColumn(name = "employer_id")
    private User employer;


}
