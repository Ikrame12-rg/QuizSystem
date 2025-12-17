package com.example.quizcore.model;

import com.example.quizcore.interfaces.Quiz;
import java.util.ArrayList;
import java.util.List;

public class SimpleQuiz implements Quiz<MultipleChoiceQuestion> {

    private String title;
    private List<MultipleChoiceQuestion> questions = new ArrayList<>();

    // REQUIRED by Jackson
    public SimpleQuiz() {}

    public SimpleQuiz(String title) {
        this.title = title;
    }

    @Override
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public List<MultipleChoiceQuestion> getQuestions() {
        return questions;
    }

    public void setQuestions(List<MultipleChoiceQuestion> questions) {
        this.questions = questions;
    }

    @Override
    public void addQuestion(MultipleChoiceQuestion question) {
        questions.add(question);
    }
}
