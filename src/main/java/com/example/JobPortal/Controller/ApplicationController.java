package com.example.JobPortal.Controller;

import com.example.JobPortal.Service.ApplicationService;
import com.example.JobPortal.model.Application;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/app")
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @GetMapping("/all")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public List<Application> getAllApplications() {
        return applicationService.getAllApplications();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_JOBSEEKER', 'ROLE_EMPLOYER')")
    public Application getApplicationById(@PathVariable int id) {
        return applicationService.getApplicationById(id);
    }

    @PostMapping("/apply")
    @PreAuthorize("hasRole('ROLE_JOBSEEKER')")
    public String applyForJob(@RequestBody Application application) {
        return applicationService.applyForJob(application);
    }

    @GetMapping("/user/{userId}")
    @PreAuthorize("hasAnyRole('ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public List<Application> getApplicationsByUser(@PathVariable int userId) {
        return applicationService.getApplicationsByUserId(userId);
    }

    @GetMapping("/job/{jobId}")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public List<Application> getApplicationsByJob(@PathVariable int jobId) {
        return applicationService.getApplicationsByJobId(jobId);
    }

    @DeleteMapping("/delete/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteApplication(@PathVariable int id) {
        return applicationService.deleteApplication(id);
    }
}
