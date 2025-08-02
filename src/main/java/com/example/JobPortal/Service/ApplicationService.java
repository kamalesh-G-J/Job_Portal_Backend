package com.example.JobPortal.Service;

import com.example.JobPortal.Repository.ApplicationRepository;
import com.example.JobPortal.model.Application;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository applicationRepository;

    public List<Application> getAllApplications() {
        return applicationRepository.findAll();
    }

    public Application getApplicationById(int id) {
        return applicationRepository.findById(id).orElseThrow(()->new RuntimeException("No such Application Found"));
    }

    public String applyForJob(Application application) {
        application.setAppliedDate(LocalDate.now());
        application.setStatus("Pending");
        applicationRepository.save(application);
        return "Application submitted successfully.";
    }

    public List<Application> getApplicationsByUserId(int userId) {
        return applicationRepository.findByApplicant_UserID(userId);
    }

    public List<Application> getApplicationsByJobId(int jobId) {
        return applicationRepository.findByJob_JobID(jobId);
    }

    public String deleteApplication(int id) {
        applicationRepository.deleteById(id);
        return "Application deleted successfully";
    }
}
