package com.archana.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import com.archana.model.QuestionWrapper;
import com.archana.model.Quiz;
import com.archana.model.QuizDto;
import com.archana.model.Response;
import com.archana.repository.QuizFeign;
import com.archana.repository.QuizRepo;
@Service
public class QuizService {
	
	@Autowired
	QuizRepo quizRepo;
	
	@Autowired
	QuizFeign feign;
	

	public void createQuiz(QuizDto quizDto) {
		
		List<Integer> questionId = feign.getQuestionForQuiz(quizDto.getCategory(), quizDto.getNumberOfQuestion()).getBody();
		

		
		Quiz quiz= new Quiz();
		quiz.setTitle(quizDto.getTitle());
		quiz.setQuestionsId(questionId);
		
		quizRepo.save(quiz);
		
	}


	public ResponseEntity<List<QuestionWrapper>> getAllQuizQuestions(Integer id) {
		Quiz quiz = quizRepo.findById(id).get();
		List<Integer> questionsId = quiz.getQuestionsId();
		ResponseEntity<List<QuestionWrapper>> questionWrapper = feign.getQuestionFromId(questionsId);
		
		return questionWrapper;
	}


	public ResponseEntity<Integer> calculateScore( List<Response> response) {
		// TODO Auto-generated method stub
		
		ResponseEntity<Integer> score = feign.getScore(response);
			
		return score;
	}

}
