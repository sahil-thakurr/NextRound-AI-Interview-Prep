package com.interviewprep.dto;

public class InterviewRequest {

    private String category;

    private String difficulty;

    public InterviewRequest() {
    }

    public InterviewRequest(String category, String difficulty) {
        this.category = category;
        this.difficulty = difficulty;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}