package com.example.quizcore.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class QuizFileService {

    private static final ObjectMapper mapper = new ObjectMapper();

    public static <T> T loadQuizFromResource(String resourcePath, Class<T> clazz) throws Exception {
        InputStream is = QuizFileService.class
                .getClassLoader()
                .getResourceAsStream(resourcePath);

        if (is == null) {
            throw new RuntimeException("Resource not found: " + resourcePath);
        }

        return mapper.readValue(is, clazz);
    }
}
