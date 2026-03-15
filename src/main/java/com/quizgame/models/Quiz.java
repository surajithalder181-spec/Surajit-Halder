package com.quizgame.models;

import java.util.List;

public class Quiz {
    private String quizId;
    private String category;
    private List<String> questions;
    private int time;

    // Constructor
    public Quiz(String quizId, String category, List<String> questions, int time) {
        this.quizId = quizId;
        this.category = category;
        this.questions = questions;
        this.time = time;
    }

    // Getters and Setters
    public String getQuizId() {
        return quizId;
    }

    public void setQuizId(String quizId) {
        this.quizId = quizId;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getQuestions() {
        return questions;
    }

    public void setQuestions(List<String> questions) {
        this.questions = questions;
    }

    public int getTime() {
        return time;
    }

    public void setTime(int time) {
        this.time = time;
    }
}