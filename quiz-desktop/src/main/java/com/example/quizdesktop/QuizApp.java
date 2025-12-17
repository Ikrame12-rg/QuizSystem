package com.example.quizdesktop;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import com.example.quizcore.model.MultipleChoiceAnswer;
import com.example.quizcore.model.MultipleChoiceQuestion;
import com.example.quizcore.model.SimpleQuiz;
import com.example.quizcore.service.QuizFileService;



public class QuizApp extends Application {

    @Override

    public void start(Stage stage) {

        SimpleQuiz quiz = loadQuizFromJson();

        Label titleLabel = new Label(quiz.getTitle());
        Label questionLabel = new Label();
        Label scoreLabel = new Label("Score: 0");

        VBox answersBox = new VBox(10);
        Button nextButton = new Button("Next");

        VBox root = new VBox(15);
        root.getChildren().addAll(titleLabel, questionLabel, answersBox, nextButton, scoreLabel);

        Scene scene = new Scene(root, 450, 300);
        stage.setTitle("Quiz System");
        stage.setScene(scene);
        stage.show();

        // ---- QUIZ STATE ----
        final int[] currentIndex = {0};
        final int[] score = {0};
        final boolean[] answered = {false};

        // ---- METHOD TO LOAD QUESTION ----
        Runnable loadQuestion = () -> {

            answered[0] = false;
            answersBox.getChildren().clear();

            // ---- END OF QUIZ ----
            if (currentIndex[0] >= quiz.getQuestions().size()) {

                questionLabel.setText("Quiz Finished 🎉");

                Label finalScoreLabel = new Label(
                        "Your final score is: " + score[0] + " / " + quiz.getQuestions().size()
                );

                finalScoreLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");

                answersBox.getChildren().add(finalScoreLabel);

                nextButton.setDisable(true);
                scoreLabel.setVisible(false);

                return;
            }

            // ---- NORMAL QUESTION ----
            MultipleChoiceQuestion q = quiz.getQuestions().get(currentIndex[0]);
            questionLabel.setText(q.getText());

            for (MultipleChoiceAnswer answer : q.getAnswers()) {
                Button answerButton = new Button(answer.getText());

                answerButton.setOnAction(e -> {
                    if (!answered[0]) {
                        if (answer.isCorrect()) {
                            score[0]++;
                            questionLabel.setText("Correct ✅");
                        } else {
                            questionLabel.setText("Wrong ❌");
                        }
                        answered[0] = true;
                    }
                });

                answersBox.getChildren().add(answerButton);
            }
        };


        // ---- NEXT BUTTON ----
        nextButton.setOnAction(e -> {
            currentIndex[0]++;
            loadQuestion.run();
        });

        // Load first question
        loadQuestion.run();
    }

    private SimpleQuiz loadQuizFromJson() {
        try {
            return QuizFileService.loadQuizFromResource(
                    "quiz.json",
                    SimpleQuiz.class
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }





    public static void main(String[] args) {
        launch(args);
    }
}
