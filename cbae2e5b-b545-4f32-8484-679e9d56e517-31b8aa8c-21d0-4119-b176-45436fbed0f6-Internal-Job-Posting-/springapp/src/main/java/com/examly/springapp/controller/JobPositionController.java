package com.examly.springapp.controller;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/job-positions")
public class JobPositionController {
    
    @Autowired
    private JobPositionService jobPositionService;
    
    @PostMapping
    public ResponseEntity<JobPosition> createJobPosition(@RequestBody JobPosition jobPosition) {
        JobPosition savedPosition = jobPositionService.saveJobPosition(jobPosition);
        return new ResponseEntity<>(savedPosition, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<JobPosition>> getAllJobPositions() {
        List<JobPosition> positions = jobPositionService.getAllJobPositions();
        return new ResponseEntity<>(positions, HttpStatus.OK);
    }
    
    @GetMapping("/{positionId}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long positionId) {
        Optional<JobPosition> position = jobPositionService.getJobPositionById(positionId);
        if (position.isPresent()) {
            return new ResponseEntity<>(position.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @PutMapping("/{positionId}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long positionId, @RequestBody JobPosition jobPosition) {
        JobPosition updatedPosition = jobPositionService.updateJobPosition(positionId, jobPosition);
        if (updatedPosition != null) {
            return new ResponseEntity<>(updatedPosition, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{positionId}")
    public ResponseEntity<Void> deleteJobPosition(@PathVariable Long positionId) {
        jobPositionService.deleteJobPosition(positionId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchJobPositions(@PathVariable String keyword) {
        List<JobPosition> positions = jobPositionService.searchJobPositions(keyword);
        return new ResponseEntity<>(positions, HttpStatus.OK);
    }
}
