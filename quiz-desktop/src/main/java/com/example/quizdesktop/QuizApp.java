package com.example.quizdesktop;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

import com.example.quizcore.model.MultipleChoiceAnswer;
import com.example.quizcore.model.MultipleChoiceQuestion;
import com.example.quizcore.model.SimpleQuiz;
import com.example.quizcore.service.ConcurrentQuizLoader;

import java.util.concurrent.Future;

public class QuizApp extends Application {

    @Override
    public void start(Stage stage) {

        Label titleLabel = new Label("Loading quiz...");
        Label timerLabel = new Label("Time: 10");
        Label questionLabel = new Label();
        Label scoreLabel = new Label("Score: 0");

        VBox answersBox = new VBox(10);
        Button nextButton = new Button("Next");
        nextButton.setDisable(true); // disabled until quiz loads

        VBox root = new VBox(15);
        root.getChildren().addAll(
                titleLabel,
                timerLabel,
                questionLabel,
                answersBox,
                nextButton,
                scoreLabel
        );

        Scene scene = new Scene(root, 450, 300);
        stage.setTitle("Quiz System");
        stage.setScene(scene);
        stage.show();

        // ---- LOAD QUIZ CONCURRENTLY ----
        new Thread(() -> {
            try {
                Future<SimpleQuiz> futureQuiz =
                        ConcurrentQuizLoader.loadQuizAsync("quiz.json", SimpleQuiz.class);

                SimpleQuiz quiz = futureQuiz.get(); // waits for background thread

                Platform.runLater(() ->
                        initQuizUI(quiz, titleLabel, timerLabel, questionLabel,
                                answersBox, nextButton, scoreLabel)
                );

            } catch (Exception e) {
                e.printStackTrace();
                Platform.runLater(() -> titleLabel.setText("Failed to load quiz"));
            }
        }).start();
    }

    // ---- INITIALIZE QUIZ AFTER LOADING ----
    private void initQuizUI(SimpleQuiz quiz,
                            Label titleLabel,
                            Label timerLabel,
                            Label questionLabel,
                            VBox answersBox,
                            Button nextButton,
                            Label scoreLabel) {

        titleLabel.setText(quiz.getTitle());
        nextButton.setDisable(false);

        // ---- QUIZ STATE ----
        final int[] currentIndex = {0};
        final int[] score = {0};
        final boolean[] answered = {false};
        final int[] timeLeft = {10};

        // ---- METHOD TO LOAD QUESTION ----
        Runnable loadQuestion = () -> {

            // Reset timer for each question
            timeLeft[0] = 10;
            timerLabel.setText("Time: 10");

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
                timerLabel.setVisible(false);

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

                        // Disable all answers after one click
                        for (Node node : answersBox.getChildren()) {
                            node.setDisable(true);
                        }

                        answered[0] = true;
                    }
                });

                answersBox.getChildren().add(answerButton);
            }
        };

        // ---- TIMER (JavaFX Timeline) ----
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    timeLeft[0]--;
                    timerLabel.setText("Time: " + timeLeft[0]);

                    if (timeLeft[0] <= 0) {
                        currentIndex[0]++;
                        loadQuestion.run();
                    }
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        // ---- NEXT BUTTON ----
        nextButton.setOnAction(e -> {
            currentIndex[0]++;
            loadQuestion.run();
        });

        // Load first question
        loadQuestion.run();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
