package com.examly.springapp.controller;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.service.InterviewFeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
    
    @Autowired
    private InterviewFeedbackService interviewFeedbackService;
    
    @PostMapping
    public ResponseEntity<InterviewFeedback> createInterviewFeedback(@RequestBody InterviewFeedback interviewFeedback) {
        InterviewFeedback savedFeedback = interviewFeedbackService.saveInterviewFeedback(interviewFeedback);
        return new ResponseEntity<>(savedFeedback, HttpStatus.CREATED);
    }
    
    @GetMapping
    public ResponseEntity<List<InterviewFeedback>> getAllInterviewFeedbacks() {
        List<InterviewFeedback> feedbacks = interviewFeedbackService.getAllInterviewFeedbacks();
        return new ResponseEntity<>(feedbacks, HttpStatus.OK);
    }
    
    @GetMapping("/{feedbackId}")
    public ResponseEntity<InterviewFeedback> getInterviewFeedbackById(@PathVariable Long feedbackId) {
        Optional<InterviewFeedback> feedback = interviewFeedbackService.getInterviewFeedbackById(feedbackId);
        if (feedback.isPresent()) {
            return new ResponseEntity<>(feedback.get(), HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @PutMapping("/{feedbackId}")
    public ResponseEntity<InterviewFeedback> updateInterviewFeedback(@PathVariable Long feedbackId, @RequestBody InterviewFeedback interviewFeedback) {
        InterviewFeedback updatedFeedback = interviewFeedbackService.updateInterviewFeedback(feedbackId, interviewFeedback);
        if (updatedFeedback != null) {
            return new ResponseEntity<>(updatedFeedback, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Void> deleteInterviewFeedback(@PathVariable Long feedbackId) {
        interviewFeedbackService.deleteInterviewFeedback(feedbackId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    
    @GetMapping("/application/{applicationId}")
    public ResponseEntity<List<InterviewFeedback>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
        List<InterviewFeedback> feedbacks = interviewFeedbackService.getFeedbacksByJobApplication(applicationId);
        return new ResponseEntity<>(feedbacks, HttpStatus.OK);
    }
}
