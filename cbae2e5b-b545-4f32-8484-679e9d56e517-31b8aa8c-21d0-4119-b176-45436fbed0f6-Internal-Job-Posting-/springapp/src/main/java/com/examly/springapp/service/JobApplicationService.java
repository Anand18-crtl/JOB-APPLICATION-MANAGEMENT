package com.examly.springapp.service;

import com.examly.springapp.model.JobApplication;
import java.util.List;
import java.util.Optional;

public interface JobApplicationService {
    JobApplication saveJobApplication(JobApplication jobApplication);
    List<JobApplication> getAllJobApplications();
    Optional<JobApplication> getJobApplicationById(Long applicationId);
    JobApplication updateJobApplication(Long applicationId, JobApplication jobApplication);
    void deleteJobApplication(Long applicationId);
}
