package Structurecom.example.quizapp.controller;

import Structurecom.example.quizapp.model.QuizQuestion;
import Structurecom.example.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {
    @Autowired
private QuizService quizService;
    public QuizController(QuizService quizService){
        this.quizService =quizService;
    }
    @PostMapping("/question")

    public ResponseEntity<Map<String, Object>> addQuestion(@RequestBody QuizQuestion question){
        try {
            System.out.println(question+"from controller");
            return quizService.addQuestion(question);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/questions")
    public ResponseEntity<List<QuizQuestion>> getQuestions(){
        try {
            return quizService.getQuestion();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("/submit")
    public ResponseEntity<Map<String, Integer>> getQuestions(@RequestBody Map<String, Object> payload) {
        try {
            Map<String, String> studentAnswers =
                    (Map<String, String>) payload.get("answers");
            return quizService.getResult(studentAnswers);
        } catch (Exception e) {
            throw new RuntimeException("Exam submission failed", e);
        }
    }


}
