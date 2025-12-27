package com.examly.springapp.service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobPositionServiceImpl implements JobPositionService {
    
    @Autowired
    private JobPositionRepository jobPositionRepository;
    
    @Override
    public JobPosition saveJobPosition(JobPosition jobPosition) {
        return jobPositionRepository.save(jobPosition);
    }
    
    @Override
    public List<JobPosition> getAllJobPositions() {
        return jobPositionRepository.findAll();
    }
    
    @Override
    public Optional<JobPosition> getJobPositionById(Long positionId) {
        return jobPositionRepository.findById(positionId);
    }
    
    @Override
    public JobPosition updateJobPosition(Long positionId, JobPosition jobPosition) {
        Optional<JobPosition> existingPosition = jobPositionRepository.findById(positionId);
        if (existingPosition.isPresent()) {
            JobPosition positionToUpdate = existingPosition.get();
            if (jobPosition.getPositionTitle() != null) positionToUpdate.setPositionTitle(jobPosition.getPositionTitle());
            if (jobPosition.getDescription() != null) positionToUpdate.setDescription(jobPosition.getDescription());
            if (jobPosition.getLocation() != null) positionToUpdate.setLocation(jobPosition.getLocation());
            if (jobPosition.getExperienceRequired() != null) positionToUpdate.setExperienceRequired(jobPosition.getExperienceRequired());
            if (jobPosition.getOpenings() != null) positionToUpdate.setOpenings(jobPosition.getOpenings());
            if (jobPosition.getDepartment() != null) positionToUpdate.setDepartment(jobPosition.getDepartment());
            return jobPositionRepository.save(positionToUpdate);
        }
        return null;
    }
    
    @Override
    public void deleteJobPosition(Long positionId) {
        jobPositionRepository.deleteById(positionId);
    }
    
    @Override
    public List<JobPosition> searchJobPositions(String keyword) {
        return jobPositionRepository.findAll().stream()
            .filter(position -> 
                (position.getPositionTitle() != null && position.getPositionTitle().toLowerCase().contains(keyword.toLowerCase())) ||
                (position.getDescription() != null && position.getDescription().toLowerCase().contains(keyword.toLowerCase()))
            )
            .collect(Collectors.toList());
    }
}
