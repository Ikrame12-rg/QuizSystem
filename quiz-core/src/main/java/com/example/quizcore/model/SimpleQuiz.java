package quizcore.model;

import quizcore.interfaces.Quiz;
import quizcore.interfaces.Question;
import java.util.ArrayList;
import java.util.List;

public class SimpleQuiz<T extends Question> implements Quiz<T> {

    private String title;
    private List<T> questions = new ArrayList<>();

    public SimpleQuiz() {
    }

    public SimpleQuiz(String title) {
        this.title = title;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public List<T> getQuestions() {
        return questions;
    }

    @Override
    public void addQuestion(T question) {
        questions.add(question);
    }
}
