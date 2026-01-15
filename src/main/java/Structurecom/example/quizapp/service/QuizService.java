package Structurecom.example.quizapp.service;

import Structurecom.example.quizapp.model.QuizQuestion;
import Structurecom.example.quizapp.repository.QuizRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class QuizService {

    private final QuizRepository quizRepository;

    public QuizService(QuizRepository quizRepository) {
        this.quizRepository = quizRepository;
    }


    public ResponseEntity<Map<String, Object>> addQuestion(QuizQuestion quizQuestion) {
        Map<String, Object> response = new HashMap<>();

        try {

            if (quizQuestion.getQuestion() == null || quizQuestion.getQuestion().length() < 10) {
                response.put("message", "Enter a valid question (at least 10 characters)");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }


            if (quizQuestion.getOptionA() == null || quizQuestion.getOptionA().isEmpty() ||
                    quizQuestion.getOptionB() == null || quizQuestion.getOptionB().isEmpty() ||
                    quizQuestion.getOptionC() == null || quizQuestion.getOptionC().isEmpty() ||
                    quizQuestion.getOptionD() == null || quizQuestion.getOptionD().isEmpty() ||
                    quizQuestion.getCorrectOption() == null || quizQuestion.getCorrectOption().isEmpty()) {

                response.put("message", "All options and correct answer must be provided");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }


            boolean added = quizRepository.addQuestion(quizQuestion);
            if (added) {
                response.put("message", "Question added successfully");
                return ResponseEntity.status(HttpStatus.CREATED).body(response);
            } else {
                response.put("message", "Failed to add question");
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
            }

        } catch (Exception e) {
            response.put("message", "Error adding question: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }


    public ResponseEntity<List<QuizQuestion>> getQuestion() {
        try {
            List<QuizQuestion> questions = quizRepository.getQuestion();
            if (questions == null || questions.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            }
            return ResponseEntity.ok(questions);
        } catch (Exception e) {
            System.out.println("Error fetching questions: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // Calculate student score
    public ResponseEntity<Map<String, Integer>> getResult(Map<String, String> studentAnswers) {
        try {
            List<String> correctAnswers = quizRepository.getCorrectAnswers();

            if (correctAnswers == null || correctAnswers.isEmpty()) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
            }

            int score = 0;
            int i = 0;

            for (String key : studentAnswers.keySet()) {
                if (i < correctAnswers.size() && studentAnswers.get(key).equalsIgnoreCase(correctAnswers.get(i))) {
                    score++;
                }
                i++;
            }

            Map<String, Integer> response = new HashMap<>();
            response.put("score", score);
            response.put("total", correctAnswers.size());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            System.out.println("Error calculating result: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
