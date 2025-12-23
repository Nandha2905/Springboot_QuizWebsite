package com.Quiz.QuizWebsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Quiz.QuizWebsite.entity.Subject;
import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.repository.SubjectRepository;
import com.Quiz.QuizWebsite.repository.UserRepository;

@Service
public class Subject_Service {
	@Autowired
	  private SubjectRepository subjectRepository;
	
	@Autowired
	private UserRepository userRepo;
	
	  public List<Subject> getAllSubjects()
		{
			return subjectRepository.findAll();
		}
	  
	  public Subject getSubjetcById(Long id)
		 {
			return subjectRepository.findById(id).orElseThrow(() ->  new RuntimeException("Admin id"+id+" not found "));

		 }
		 
	  public Subject getSubjetcByName(String subjectname)
		 {
			return subjectRepository.findBySubjectname( subjectname);

		 }
	  
		public Subject addSubject(Subject subject,String username)
		{
			User uploader=userRepo.findByUsername(username);
			subject.setUploadedBy(uploader);
			  return subjectRepository.save(subject);
		}
		 
		  public void updateSubject(Subject subject) {
		        Subject existing = subjectRepository.findById(subject.getId())
		                .orElseThrow(() -> new RuntimeException("Subject ID " + subject.getId() + " not found"));

		        if (subject.getSubjectname() != null) {
		            existing.setSubjectname(subject.getSubjectname());
		        }

		        if (subject.getDescription() != null) {
		            existing.setDescription(subject.getDescription());
		        }

		        subjectRepository.save(existing);
		    }

		public void deleteSubject(Long id)	{
			
			subjectRepository.findById(id).orElseThrow(() ->  new RuntimeException("Subject id"+id+" not found "));
			subjectRepository.deleteById(id);
		}

		public List<Subject> getAllSubjects_uploadedAdmin(String username) {
			
			return subjectRepository.findByUploadedBy_Username(username);
		}

		
}
