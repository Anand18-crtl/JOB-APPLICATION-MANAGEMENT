package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import com.examly.springapp.repository.JobApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {
    
    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    
    @Override
    public JobApplication saveJobApplication(JobApplication jobApplication) {
        return jobApplicationRepository.save(jobApplication);
    }
    
    @Override
    public List<JobApplication> getAllJobApplications() {
        return jobApplicationRepository.findAll();
    }
    
    @Override
    public Optional<JobApplication> getJobApplicationById(Long applicationId) {
        return jobApplicationRepository.findById(applicationId);
    }
    
    @Override
    public JobApplication updateJobApplication(Long applicationId, JobApplication jobApplication) {
        Optional<JobApplication> existingApplication = jobApplicationRepository.findById(applicationId);
        if (existingApplication.isPresent()) {
            JobApplication applicationToUpdate = existingApplication.get();
            if (jobApplication.getCoverLetter() != null) applicationToUpdate.setCoverLetter(jobApplication.getCoverLetter());
            if (jobApplication.getResumeUrl() != null) applicationToUpdate.setResumeUrl(jobApplication.getResumeUrl());
            if (jobApplication.getStatus() != null) applicationToUpdate.setStatus(jobApplication.getStatus());
            if (jobApplication.getPriority() != null) applicationToUpdate.setPriority(jobApplication.getPriority());
            if (jobApplication.getCandidate() != null) applicationToUpdate.setCandidate(jobApplication.getCandidate());
            if (jobApplication.getJobPosition() != null) applicationToUpdate.setJobPosition(jobApplication.getJobPosition());
            return jobApplicationRepository.save(applicationToUpdate);
        }
        return null;
    }
    
    @Override
    public void deleteJobApplication(Long applicationId) {
        jobApplicationRepository.deleteById(applicationId);
    }
}
