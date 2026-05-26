package com.interviewprep.service;
import com.interviewprep.entity.User;
import com.interviewprep.dto.InterviewRequest;
import com.interviewprep.entity.InterviewSession;
import com.interviewprep.entity.Question;
import com.interviewprep.repository.InterviewAnswerRepository;
import com.interviewprep.repository.InterviewSessionRepository;
import com.interviewprep.repository.QuestionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.interviewprep.dto.AnswerRequest;
import com.interviewprep.entity.InterviewAnswer;
import com.interviewprep.dto.PerformanceResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import com.interviewprep.repository.UserRepository;

import java.util.List;

@Service
public class InterviewService {

    @Autowired
    private InterviewSessionRepository interviewSessionRepository;

    @Autowired
    private QuestionRepository questionRepository;
    @Autowired
    private InterviewAnswerRepository interviewAnswerRepository;
    @Autowired
    private UserRepository userRepository;

    @Autowired
private AiEvaluationService aiEvaluationService;

    public InterviewAnswer submitAnswer(
        AnswerRequest request
) {

    InterviewAnswer answer = new InterviewAnswer();

    answer.setQuestionId(request.getQuestionId());

    answer.setUserAnswer(request.getUserAnswer());

    Authentication authentication =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication();

    String userEmail =
            authentication.getName();

    User user = userRepository
            .findByEmail(userEmail)
            .orElseThrow();

    System.out.println(userEmail);

    try {

        String aiFeedback =
                aiEvaluationService.evaluateAnswer(
                        "Explain JWT authentication flow",
                        request.getUserAnswer()
                );

        answer.setFeedback(aiFeedback);

        answer.setScore(
                extractScore(answer.getFeedback())
        );

    } catch (Exception e) {

        answer.setFeedback(
                "AI evaluation temporarily unavailable. Basic evaluation: Good understanding of JWT authentication concepts."
        );

        answer.setScore(75);
    }

    answer.setUser(user);

    return interviewAnswerRepository.save(answer);
}

    public List<Question> startInterview(
            InterviewRequest request
    ) {

        InterviewSession session = new InterviewSession();

        session.setCategory(request.getCategory());
        session.setDifficulty(request.getDifficulty());

        interviewSessionRepository.save(session);

        return questionRepository.findAll()
                .stream()
                .filter(q ->
                        q.getCategory().equalsIgnoreCase(request.getCategory())
                                &&
                                q.getDifficulty().equalsIgnoreCase(request.getDifficulty())
                )
                .toList();
    }
    public PerformanceResponse getPerformanceSummary() {

    Authentication authentication =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication();

    String userEmail =
            authentication.getName();

    User user = userRepository
            .findByEmail(userEmail)
            .orElseThrow();

    var answers =
            interviewAnswerRepository.findByUser(user);

    long totalAnswers = answers.size();

    double averageScore = answers.stream()
            .mapToInt(InterviewAnswer::getScore)
            .average()
            .orElse(0);

    int highestScore = answers.stream()
            .mapToInt(InterviewAnswer::getScore)
            .max()
            .orElse(0);

    int lowestScore = answers.stream()
            .mapToInt(InterviewAnswer::getScore)
            .min()
            .orElse(0);

    return new PerformanceResponse(
            totalAnswers,
            averageScore,
            highestScore,
            lowestScore
    );
}

public List<InterviewAnswer> getUserHistory() {

    Authentication authentication =
            SecurityContextHolder
                    .getContext()
                    .getAuthentication();

    String userEmail =
            authentication.getName();

    User user = userRepository
            .findByEmail(userEmail)
            .orElseThrow();

    return interviewAnswerRepository.findByUser(user);
}
private int extractScore(String feedback) {

    try {

        String scoreText =
                feedback.split("Score: ")[1]
                        .split("/100")[0]
                        .trim();

        return Integer.parseInt(scoreText);

    } catch (Exception e) {

        return 75;
    }
}
public List<InterviewAnswer> getLeaderboard() {

    return interviewAnswerRepository
            .findTop5ByOrderByScoreDesc();
}
public List<InterviewAnswer> getRecentActivity() {

    return interviewAnswerRepository
            .findTop5ByOrderBySubmittedAtDesc();
}
}