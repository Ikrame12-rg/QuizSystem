package com.example.quizcore.interfaces;

import java.util.List;

public interface Quiz<T extends Question> {

    String getTitle();
    List<T> getQuestions();
    void addQuestion(T question);
}
