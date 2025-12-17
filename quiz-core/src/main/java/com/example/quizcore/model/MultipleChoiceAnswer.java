package quizcore.model;

import quizcore.interfaces.Answer;

public class MultipleChoiceAnswer implements Answer {

    private String text;
    private boolean correct;

    public MultipleChoiceAnswer() {
    }

    public MultipleChoiceAnswer(String text, boolean correct) {
        this.text = text;
        this.correct = correct;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public boolean isCorrect() {
        return correct;
    }
}

