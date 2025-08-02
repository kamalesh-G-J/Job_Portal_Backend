package com.example.JobPortal.Repository;

import com.example.JobPortal.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job,Integer> {
    List<Job> findByEmployer_UserID(int employerId);
}
