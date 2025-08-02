package com.example.JobPortal.Repository;


import com.example.JobPortal.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application,Integer> {

    List<Application> findByApplicant_UserID(int userId);

    List<Application> findByJob_JobID(int jobId);

}
