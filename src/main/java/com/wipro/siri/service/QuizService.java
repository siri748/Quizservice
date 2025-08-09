package com.wipro.siri.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.wipro.siri.entities.QuestionWrapper;
import com.wipro.siri.entities.Quiz;
import com.wipro.siri.entities.Response;
import com.wipro.siri.feign.QuizInterface;
import com.wipro.siri.repos.QuizRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class QuizService {

	private final QuizRepository quizRepository;
	private final QuizInterface quizInterface;

	public Quiz createQuiz(String category, String level, String title) {

		List<Integer> questionIdsForQuiz = quizInterface.getQuestionsForQuiz(category, level);

		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestionsIds(questionIdsForQuiz);
		return quizRepository.save(quiz);
	}

	public List<QuestionWrapper> getQuizQuestions(Integer id) {
		Quiz quiz =quizRepository.findById(id).get();
		List<Integer> questionIds = quiz.getQuestionsIds();
		
		return quizInterface.getQuestionforQuizbyQuizID(questionIds);
		
	}

	public Integer calculateResult(Integer id, List<Response> responses) {
		// TODO Auto-generated method stub
		return quizInterface.getScoreQuiz(responses);
		
	}

	

}
