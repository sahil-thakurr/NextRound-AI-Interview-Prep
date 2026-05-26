package com.interviewprep.controller;

import com.interviewprep.dto.InterviewRequest;
import com.interviewprep.entity.Question;
import com.interviewprep.service.InterviewService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.interviewprep.dto.AnswerRequest;
import com.interviewprep.entity.InterviewAnswer;

import java.util.List;
import com.interviewprep.dto.PerformanceResponse;
@RestController
@RequestMapping("/api/interview")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @PostMapping("/start")
    public List<Question> startInterview(
            @RequestBody InterviewRequest request
    ) {

        return interviewService.startInterview(request);
    }
    @PostMapping("/answer")
public InterviewAnswer submitAnswer(
        @RequestBody AnswerRequest request
) {
    System.out.println("ANSWER API HIT");

    return interviewService.submitAnswer(request);
}
@GetMapping("/performance/summary")
public PerformanceResponse getPerformanceSummary() {

    return interviewService.getPerformanceSummary();
}
@GetMapping("/history")
public List<InterviewAnswer> getUserHistory() {

    return interviewService.getUserHistory();
}
@GetMapping("/leaderboard")
public List<InterviewAnswer> getLeaderboard() {

    return interviewService.getLeaderboard();
}
@GetMapping("/recent")
public List<InterviewAnswer> getRecentActivity() {

    return interviewService.getRecentActivity();
}
}