package com.Quiz.QuizWebsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Quiz.QuizWebsite.entity.Question;
import com.Quiz.QuizWebsite.entity.Subject;
import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.repository.QuestionRepository;
import com.Quiz.QuizWebsite.repository.SubjectRepository;
import com.Quiz.QuizWebsite.repository.UserRepository;



@Service
public class Question_Service {

	
	@Autowired
	private QuestionRepository questionRepo;
	
	@Autowired
	private SubjectRepository subjectRepo;
	@Autowired 
	private UserRepository userRepo;
	 
	public List<Question> getAllQuestion()
	{
		return questionRepo.findAll();
	}
	 public Question getQuestionById(Long id)
	 {
		return questionRepo.findById(id).orElseThrow(() ->  new RuntimeException("Admin id"+id+" not found "));
		
	 }
	 
	 public Question addQuestion(Question questionEntity, String username) {
		    User user = userRepo.findByUsername(username);
		    questionEntity.setUploadedBy(user);
		    attachSubject(questionEntity);
		    return questionRepo.save(questionEntity);
		}


	    // Attach existing subject from DB
	    private void attachSubject(Question questionEntity) {
	        Long subjectId = questionEntity.getSubject().getId();

	        Subject subject = subjectRepo.findById(subjectId)
	                .orElseThrow(() -> new RuntimeException("Subject ID " + subjectId + " not found"));

	        questionEntity.setSubject(subject);
	    }
	 
	 public void updateQuestion(Question questionEntity) {

	        Question existing = questionRepo.findById(questionEntity.getId())
	                .orElseThrow(() -> new RuntimeException("Question ID " + questionEntity.getId() + " not found"));

	        if (questionEntity.getQuestionname() != null) {
	            existing.setQuestionname(questionEntity.getQuestionname());
	        }
	        if (questionEntity.getOptionA() != null) {
	            existing.setOptionA(questionEntity.getOptionA());
	        }
	        if (questionEntity.getOptionB() != null) {
	            existing.setOptionB(questionEntity.getOptionB());
	        }
	        if (questionEntity.getOptionC() != null) {
	            existing.setOptionC(questionEntity.getOptionC());
	        }
	        if (questionEntity.getOptionD() != null) {
	            existing.setOptionD(questionEntity.getOptionD());
	        }
	        if (questionEntity.getCorrectAns() != null) {
	            existing.setCorrectAns(questionEntity.getCorrectAns());
	        }

	        questionRepo.save(existing);
	    } 
	public void deleteQuestion(Long id)	{
		 questionRepo.findById(id).orElseThrow(() ->  new RuntimeException("Question id"+id+" not found "));
		 questionRepo.deleteById(id);
	}


     public List<Question> getQuestionsBySubject(String subject) {
         return questionRepo.findBySubject_SubjectnameIgnoreCase(subject); // Optional: Ignore case
     }
	public List<Question> getAllQuestion_uploadedAdmin(String username) {
		
		return  questionRepo.findByUploadedBy_Username(username);
	}
    
}
