package com.archana.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.archana.model.QuestionWrapper;
import com.archana.model.Quiz;
import com.archana.model.QuizDto;
import com.archana.model.Response;
import com.archana.service.QuizService;

@RestController
@RequestMapping("quiz")
public class QuizController {
	
	@Autowired
	QuizService service;
	
	@PostMapping("create")
	public ResponseEntity<String> createQuiz(@RequestBody QuizDto quizDto)
	{
		service.createQuiz(quizDto);
		return new ResponseEntity<String>("Quiz Created", HttpStatus.CREATED);
	}
	
	@GetMapping("quizSet/{id}")
	public ResponseEntity<List<QuestionWrapper>> getAllQuizQuestions(@PathVariable Integer id)
	{
		ResponseEntity<List<QuestionWrapper>> allQuizQuestions = service.getAllQuizQuestions(id);
		return allQuizQuestions;
	}
	
	@PostMapping("submit")
	public ResponseEntity<Integer> submitQuiz(@RequestBody List<Response> response)
	{
		ResponseEntity<Integer> score = service.calculateScore(response);
		return score;
	}

}
