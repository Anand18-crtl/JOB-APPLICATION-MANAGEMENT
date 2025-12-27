package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InterviewFeedbackServiceImpl implements InterviewFeedbackService {
    
    @Autowired
    private InterviewFeedbackRepository interviewFeedbackRepository;
    
    @Override
    public InterviewFeedback saveInterviewFeedback(InterviewFeedback interviewFeedback) {
        return interviewFeedbackRepository.save(interviewFeedback);
    }
    
    @Override
    public List<InterviewFeedback> getAllInterviewFeedbacks() {
        return interviewFeedbackRepository.findAll();
    }
    
    @Override
    public Optional<InterviewFeedback> getInterviewFeedbackById(Long feedbackId) {
        return interviewFeedbackRepository.findById(feedbackId);
    }
    
    @Override
    public InterviewFeedback updateInterviewFeedback(Long feedbackId, InterviewFeedback interviewFeedback) {
        Optional<InterviewFeedback> existingFeedback = interviewFeedbackRepository.findById(feedbackId);
        if (existingFeedback.isPresent()) {
            InterviewFeedback feedbackToUpdate = existingFeedback.get();
            if (interviewFeedback.getContent() != null) feedbackToUpdate.setContent(interviewFeedback.getContent());
            if (interviewFeedback.getInterviewRound() != null) feedbackToUpdate.setInterviewRound(interviewFeedback.getInterviewRound());
            feedbackToUpdate.setIsInternal(interviewFeedback.getIsInternal());
            return interviewFeedbackRepository.save(feedbackToUpdate);
        }
        return null;
    }
    
    @Override
    public void deleteInterviewFeedback(Long feedbackId) {
        interviewFeedbackRepository.deleteById(feedbackId);
    }
    
    @Override
    public List<InterviewFeedback> getFeedbacksByJobApplication(Long applicationId) {
        return interviewFeedbackRepository.findAll().stream()
            .filter(feedback -> feedback.getJobApplication() != null && 
                    feedback.getJobApplication().getApplicationId().equals(applicationId))
            .collect(Collectors.toList());
    }
}
