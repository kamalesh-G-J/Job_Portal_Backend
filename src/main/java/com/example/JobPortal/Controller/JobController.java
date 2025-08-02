package com.example.JobPortal.Controller;

import com.example.JobPortal.Service.JobService;
import com.example.JobPortal.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/job")
public class JobController {

    @Autowired
    private JobService jobService;

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public Job getJobById(@PathVariable int jobID) {
        return jobService.getJobById(jobID);
    }

    @GetMapping("/{employerId}")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public List<Job> getJobsByEmployerId(@PathVariable int employerId) {
        return jobService.getJobsByEmployerId(employerId);
    }

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public String addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public String updateJob(@PathVariable int jobID, @RequestBody Job updatedJob) {
        return jobService.updateJob(jobID, updatedJob);
    }

    @DeleteMapping("/del/{id}")
    @PreAuthorize("hasAnyRole('ROLE_EMPLOYER', 'ROLE_ADMIN')")
    public String deleteJob(@PathVariable int jobID) {
        return jobService.deleteJob(jobID);
    }
}
