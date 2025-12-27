package com.examly.springapp.service;

import com.examly.springapp.model.JobPosition;
import java.util.List;
import java.util.Optional;

public interface JobPositionService {
    JobPosition saveJobPosition(JobPosition jobPosition);
    List<JobPosition> getAllJobPositions();
    Optional<JobPosition> getJobPositionById(Long positionId);
    JobPosition updateJobPosition(Long positionId, JobPosition jobPosition);
    void deleteJobPosition(Long positionId);
    List<JobPosition> searchJobPositions(String keyword);
}
