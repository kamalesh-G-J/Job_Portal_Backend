package com.example.JobPortal.Service;

import com.example.JobPortal.Repository.JobRepository;
import com.example.JobPortal.model.Job;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepository;

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job getJobById(int jobID) {
        return jobRepository.findById(jobID).orElse(new Job());
    }

    public List<Job> getJobsByEmployerId(int employerId) {
        return jobRepository.findByEmployer_UserID(employerId);
    }

    public String addJob(Job job) {
        jobRepository.save(job);
        return "Job Posted Successfully!";
    }

    public String updateJob(int jobID,Job updatedjob){
        Job job = jobRepository.findById(jobID).orElseThrow(()-> new RuntimeException("No Such Job found"));
        job.setJob_title(updatedjob.getJob_title());
        job.setDescription(updatedjob.getDescription());
        job.setJobType(updatedjob.getJobType());
        job.setCompany(updatedjob.getCompany());
        job.setLocation(updatedjob.getLocation());
        job.setSalary(updatedjob.getSalary());
        job.setPostedDate(updatedjob.getPostedDate());

        jobRepository.save(job);

        return "Job Updated Successfully";
    }

    public String deleteJob(int jobID){
        jobRepository.deleteById(jobID);

        return "Job Deleted Successfully";
    }
}
