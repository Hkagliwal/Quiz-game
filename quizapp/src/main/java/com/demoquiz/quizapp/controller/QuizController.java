package com.demoquiz.quizapp.controller;

import com.demoquiz.quizapp.model.QuestionWrapper;
import com.demoquiz.quizapp.model.Response;
import com.demoquiz.quizapp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> addQuiz(@RequestParam String category, @RequestParam int numQ, @RequestParam String title) {
        return quizService.addQuiz(category, numQ, title);
    }

    @GetMapping("/get/{quizId}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(@PathVariable Integer quizId) {
            return quizService.getQuizQuestions(quizId);
    }

    @PostMapping("/submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses) {
            return quizService.calculateScore(id, responses);
    }

}
