package com.interviewprep.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class AiEvaluationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    public String evaluateAnswer(
            String question,
            String answer
    ) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                        + apiKey;

        String prompt =
        "You are an interview evaluator.\n\n" +

        "Evaluate the following answer professionally.\n\n" +

        "Question: " + question + "\n\n" +

        "Answer: " + answer + "\n\n" +

        "Return response EXACTLY in this format:\n\n" +

        "Score: <number>/100\n" +
        "Strengths: <text>\n" +
        "Weaknesses: <text>\n" +
        "Feedback: <text>";

        Map<String, Object> requestBody = Map.of(
                "contents", new Object[]{
                        Map.of(
                                "parts", new Object[]{
                                        Map.of("text", prompt)
                                }
                        )
                }
        );

        HttpHeaders headers = new HttpHeaders();

        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(requestBody, headers);

        RestTemplate restTemplate = new RestTemplate();

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.POST,
                        entity,
                        String.class
                );

        return response.getBody();
    }
}