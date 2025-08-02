package com.example.JobPortal.Repository;


import com.example.JobPortal.model.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepository extends JpaRepository<Profile,Integer> {
}
