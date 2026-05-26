package com.interviewprep.entity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "interview_answers")

public class InterviewAnswer {
    @ManyToOne
@JoinColumn(name = "user_id")
private User user;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long questionId;

    @Column(length = 3000)
    private String userAnswer;

    private Integer score;

    @Column(length = 2000)
    private String feedback;

    private LocalDateTime submittedAt;

    public InterviewAnswer() {
    }

    public InterviewAnswer(Long id,
                           Long questionId,
                           String userAnswer,
                           Integer score,
                           String feedback,
                           LocalDateTime submittedAt) {

        this.id = id;
        this.questionId = questionId;
        this.userAnswer = userAnswer;
        this.score = score;
        this.feedback = feedback;
        this.submittedAt = submittedAt;
    }

    @PrePersist
    public void setSubmittedAt() {

        this.submittedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getUserAnswer() {
        return userAnswer;
    }

    public void setUserAnswer(String userAnswer) {
        this.userAnswer = userAnswer;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }

    public String getFeedback() {
        return feedback;
    }

    public void setFeedback(String feedback) {
        this.feedback = feedback;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }

    public void setSubmittedAt(LocalDateTime submittedAt) {
        this.submittedAt = submittedAt;
    }
    public User getUser() {
    return user;
}

public void setUser(User user) {
    this.user = user;
}
}