package com.Quiz.QuizWebsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Quiz.QuizWebsite.entity.Question;



@Repository
public interface QuestionRepository  extends JpaRepository<Question,Long>{
	   	
	public List<Question> findByQuestionname(String questionname) ;

	public List<Question> findBySubject_SubjectnameIgnoreCase(String subjectname);

	
	List<Question> findByUploadedBy_Username(String username);

}

