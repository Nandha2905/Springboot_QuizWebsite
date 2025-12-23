package com.Quiz.QuizWebsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Quiz.QuizWebsite.entity.Quiz;



@Repository
public interface QuizRepository  extends JpaRepository<Quiz,Long>{
	   	
	 List<Quiz> findByQuizname(String quizname) ;

	public List<Quiz> findByUserId(Long userId);

	

}
