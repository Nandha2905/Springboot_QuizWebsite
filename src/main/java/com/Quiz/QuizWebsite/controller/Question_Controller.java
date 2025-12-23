package com.Quiz.QuizWebsite.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Quiz.QuizWebsite.entity.Question;
import com.Quiz.QuizWebsite.entity.Subject;
import com.Quiz.QuizWebsite.service.Question_Service;
import com.Quiz.QuizWebsite.service.Subject_Service;


	@Controller
	@RequestMapping("/question")
	public class Question_Controller {

	    @Autowired
	    private Question_Service questionService;

	    @Autowired
	    private Subject_Service subjectService;

	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/manage")
	    public String manageQuestions(Model model,Principal principal) {
	        model.addAttribute("questionList", questionService.getAllQuestion_uploadedAdmin(principal.getName()));
	        return "ManageQuestion";
	    }
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/manage")
	    public String manageQuestionsSA(Model model) {
	        model.addAttribute("questionList", questionService.getAllQuestion());
	        return "ManageQuestionSA";
	    }

	  
	    @GetMapping("/quiz")
	    public String getAllQuestions(Model model) {
	        model.addAttribute("questionList", questionService.getAllQuestion());
	        return "QuizPage";
	    }

	  
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/add")
	    public String addQuestionForm(Model model) {
	        model.addAttribute("topicList", subjectService.getAllSubjects());
	        model.addAttribute("questionEntity", new Question());
	        return "AddQuestion";
	    }

	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @PostMapping("/admin/add")
	    public String addQuestion(@ModelAttribute Question questionEntity,
	                              @RequestParam("subjectId") Long subjectId,Principal principal) {
	    	Subject subject = subjectService.getSubjetcById(subjectId);
	        questionEntity.setSubject(subject);
	        questionService.addQuestion(questionEntity,principal.getName());
	        return "redirect:/question/admin/manage";
	    }

	    
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/add")
	    public String addQuestionFormSA(Model model) {
	        model.addAttribute("topicList", subjectService.getAllSubjects());
	        model.addAttribute("questionEntity", new Question());
	        return "AddQuestionSA";
	    }

	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @PostMapping("/superadmin/add")
	    public String addQuestionSA(@ModelAttribute Question questionEntity,
	                              @RequestParam("subjectId") Long subjectId,Principal principal) {
	    	Subject subject = subjectService.getSubjetcById(subjectId);
	        questionEntity.setSubject(subject);
	        questionService.addQuestion(questionEntity,principal.getName());
	        return "redirect:/question/superadmin/manage";
	    }
	    
	    
	    
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/update/{id}")
	    public String updateQuestionForm(@PathVariable Long id, Model model) {
	        model.addAttribute("question", questionService.getQuestionById(id));
	        model.addAttribute("topicList", subjectService.getAllSubjects());
	        return "UpdateQuestion";
	    }

	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @PostMapping("/admin/update")
	    public String updateQuestion(@ModelAttribute Question questionEntity,
	                                 @RequestParam("subjectId") Long subjectId) {

	        Subject subject = subjectService.getSubjetcById(subjectId);
	        questionEntity.setSubject(subject);

	        questionService.updateQuestion(questionEntity);
	        return "redirect:/question/admin/manage";
	    }

	    
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/update/{id}")
	    public String updateQuestionFormSA(@PathVariable Long id, Model model) {
	        model.addAttribute("question", questionService.getQuestionById(id));
	        model.addAttribute("topicList", subjectService.getAllSubjects());
	        return "UpdateQuestionSA";
	    }

	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @PostMapping("/superadmin/update")
	    public String updateQuestionSA(@ModelAttribute Question questionEntity,
	                                 @RequestParam("subjectId") Long subjectId) {

	        Subject subject = subjectService.getSubjetcById(subjectId);
	        questionEntity.setSubject(subject);

	        questionService.updateQuestion(questionEntity);
	        return "redirect:/question/superadmin/manage";
	    }
	    
	
	    
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/delete/{id}")
	    public String deleteQuestion(@PathVariable Long id) {
	        questionService.deleteQuestion(id);
	        return "redirect:/question/admin/manage";
	    }
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/delete/{id}")
	    public String deleteQuestionSA(@PathVariable Long id) {
	        questionService.deleteQuestion(id);
	        return "redirect:/question/superadmin/manage";
	    }

	}


