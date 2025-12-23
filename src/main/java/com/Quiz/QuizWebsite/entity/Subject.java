package com.Quiz.QuizWebsite.entity;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="Subjects")
public class Subject {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	 private Long id;
	 private String subjectname;
	 private String description;
	
	 @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL, orphanRemoval = true)
	 private List<Question> questions;

	 @OneToMany(mappedBy = "subject", cascade = CascadeType.REMOVE, orphanRemoval = true)
	 private List<Quiz> quizz;
	 @ManyToOne
	 @JoinColumn(name = "uploaded_by")
	 private User uploadedBy;  // ✔️ CLEAN, STANDARD

	 public Subject(Long id, String subjectname, String description) {
			super();
			this.id = id;
			this.subjectname = subjectname;
			this.description = description;
		}
	  
	 
	 
	public Subject() {
		super();
		// TODO Auto-generated constructor stub
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	

	public String getSubjectname() {
		return subjectname;
	}

	public void setSubjectname(String subjectname) {
		this.subjectname = subjectname;
	}

	public List<Question> getQuestions() {
		return questions;
	}

	public void setQuestions(List<Question> questions) {
		this.questions = questions;
	}

	public List<Quiz> getQuizz() {
		return quizz;
	}

	public void setQuizz(List<Quiz> quizz) {
		this.quizz = quizz;
	}



	public User getUploadedBy() {
		return uploadedBy;
	}



	public void setUploadedBy(User uploadedBy) {
		this.uploadedBy = uploadedBy;
	}





	
	 
}
