package com.Quiz.QuizWebsite.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Quiz.QuizWebsite.entity.Question;
import com.Quiz.QuizWebsite.entity.Quiz;
import com.Quiz.QuizWebsite.repository.QuestionRepository;
import com.Quiz.QuizWebsite.repository.QuizRepository;

@Service
public class Quiz_Service {

	
	 @Autowired
	    private QuizRepository quizRepo;

	    @Autowired
	    private QuestionRepository questionRepo;

	    public List<Quiz> getAllQuiz() {
	        return quizRepo.findAll();
	    }

	    public Quiz getQuizById(Long id) {
	        return quizRepo.findById(id)
	                       .orElseThrow(() -> new RuntimeException("Quiz not found with id: " + id));
	    }

	    public Quiz addQuiz(Quiz quizEntity) {
	        return quizRepo.save(quizEntity);
	    }

	    public void updateQuiz(Quiz quizEntity) {
	    	Quiz existing = quizRepo.findById(quizEntity.getId())
	                                      .orElseThrow(() -> new RuntimeException("Quiz id " + quizEntity.getId() + " not found"));
	        existing.setQuizname(quizEntity.getQuizname());
	        quizRepo.save(existing);
	    }

	    public void deleteQuiz(Long id) {
	        quizRepo.findById(id)
	                                  .orElseThrow(() -> new RuntimeException("Quiz id " + id + " not found"));
	        quizRepo.deleteById(id);
	    }

	    public int calculateScore(Map<Long, String> userAnswers) {
	        int score = 0;

	        List<Long> questionIds = new ArrayList<>(userAnswers.keySet());
	        List<Question> questions = questionRepo.findAllById(questionIds);

	        for (Question question : questions) {
	            String correct = question.getCorrectAns();
	            String submittedKey = userAnswers.get(question.getId()); // e.g., "B"
	            String submittedValue = null;

	            if (submittedKey != null) {
	                if ("A".equalsIgnoreCase(submittedKey)) {
	                    submittedValue = question.getOptionA();
	                } else if ("B".equalsIgnoreCase(submittedKey)) {
	                    submittedValue = question.getOptionB();
	                } else if ("C".equalsIgnoreCase(submittedKey)) {
	                    submittedValue = question.getOptionC();
	                } else if ("D".equalsIgnoreCase(submittedKey)) {
	                    submittedValue = question.getOptionD();
	                }
	            }

	            if (correct != null && submittedValue != null &&
	                correct.trim().equalsIgnoreCase(submittedValue.trim())) {
	                score++;
	            }
	        }

	        return score;
	    }
	    public  String getAnswerText(Question q, String optionKey) {
	        if (optionKey == null) return "Not Attempted";

	        switch (optionKey) {
	            case "A":
	                return q.getOptionA();
	            case "B":
	                return q.getOptionB();
	            case "C":
	                return q.getOptionC();
	            case "D":
	                return q.getOptionD();
	            default:
	                return "Invalid Option";
	        }
	    }


	    public List<Quiz> getQuizByUserId(Long userId) {
	        return quizRepo.findByUserId(userId);
	    }

}
