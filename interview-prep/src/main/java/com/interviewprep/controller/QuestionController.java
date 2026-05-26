package com.interviewprep.controller;

import com.interviewprep.entity.Question;
import com.interviewprep.service.QuestionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @PostMapping
    public Question createQuestion(@RequestBody Question question) {

        return questionService.createQuestion(question);
    }

    @GetMapping
    public List<Question> getAllQuestions() {

        return questionService.getAllQuestions();
    }

    @GetMapping("/category/{category}")
    public List<Question> getQuestionsByCategory(
            @PathVariable String category
    ) {

        return questionService.getQuestionsByCategory(category);
    }

    @GetMapping("/difficulty/{difficulty}")
    public List<Question> getQuestionsByDifficulty(
            @PathVariable String difficulty
    ) {

        return questionService.getQuestionsByDifficulty(difficulty);
    }
}