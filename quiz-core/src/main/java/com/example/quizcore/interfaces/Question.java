package com.example.quizcore.interfaces;

import java.util.List;

public interface Question {
    String getText();
    List<? extends Answer> getAnswers();
}

