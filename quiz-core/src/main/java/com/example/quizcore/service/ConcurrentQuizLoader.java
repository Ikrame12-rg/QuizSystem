package com.example.quizcore.service;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ConcurrentQuizLoader {

    private static final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    public static <T> Future<T> loadQuizAsync(String resourcePath, Class<T> clazz) {

        Callable<T> task = () -> {
            // Simulate slow external source (optional)
            Thread.sleep(1000);

            return QuizFileService.loadQuizFromResource(resourcePath, clazz);
        };

        return executor.submit(task);
    }
}
