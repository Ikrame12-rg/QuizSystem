package quizcore.model;

import quizcore.interfaces.Question;
import java.util.List;

public class MultipleChoiceQuestion implements Question {

    private String text;
    private List<MultipleChoiceAnswer> answers;

    public MultipleChoiceQuestion() {
    }

    public MultipleChoiceQuestion(String text, List<MultipleChoiceAnswer> answers) {
        this.text = text;
        this.answers = answers;
    }

    @Override
    public String getText() {
        return text;
    }

    @Override
    public List<MultipleChoiceAnswer> getAnswers() {
        return answers;
    }
}
