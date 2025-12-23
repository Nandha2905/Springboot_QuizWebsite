package com.Quiz.QuizWebsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Quiz.QuizWebsite.entity.Subject;



@Repository
public interface SubjectRepository  extends JpaRepository<Subject,Long>{
	   	
	public Subject findBySubjectname(String subjectname) ;
	
	public List<Subject> findByUploadedBy_Username(String username);

}

