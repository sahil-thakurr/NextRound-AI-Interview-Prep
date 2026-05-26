package com.interviewprep.dto;

public class PerformanceResponse {

    private long totalAnswers;

    private double averageScore;

    private int highestScore;

    private int lowestScore;

    public PerformanceResponse() {
    }

    public PerformanceResponse(long totalAnswers,
                               double averageScore,
                               int highestScore,
                               int lowestScore) {

        this.totalAnswers = totalAnswers;
        this.averageScore = averageScore;
        this.highestScore = highestScore;
        this.lowestScore = lowestScore;
    }

    public long getTotalAnswers() {
        return totalAnswers;
    }

    public void setTotalAnswers(long totalAnswers) {
        this.totalAnswers = totalAnswers;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    public int getHighestScore() {
        return highestScore;
    }

    public void setHighestScore(int highestScore) {
        this.highestScore = highestScore;
    }

    public int getLowestScore() {
        return lowestScore;
    }

    public void setLowestScore(int lowestScore) {
        this.lowestScore = lowestScore;
    }
}