package com.interviewprep.repository;

import com.interviewprep.entity.InterviewAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.interviewprep.entity.User;

public interface InterviewAnswerRepository
        extends JpaRepository<InterviewAnswer, Long> {
                List<InterviewAnswer> findByUser(User user);
                List<InterviewAnswer> findTop5ByOrderByScoreDesc();
                List<InterviewAnswer> findTop5ByOrderBySubmittedAtDesc();
}