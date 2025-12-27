package com.examly.springapp.service;

import com.examly.springapp.model.InterviewFeedback;
import java.util.List;
import java.util.Optional;

public interface InterviewFeedbackService {
    InterviewFeedback saveInterviewFeedback(InterviewFeedback interviewFeedback);
    List<InterviewFeedback> getAllInterviewFeedbacks();
    Optional<InterviewFeedback> getInterviewFeedbackById(Long feedbackId);
    InterviewFeedback updateInterviewFeedback(Long feedbackId, InterviewFeedback interviewFeedback);
    void deleteInterviewFeedback(Long feedbackId);
    List<InterviewFeedback> getFeedbacksByJobApplication(Long applicationId);
}
