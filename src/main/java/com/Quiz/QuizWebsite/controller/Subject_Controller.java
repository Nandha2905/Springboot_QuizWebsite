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

import com.Quiz.QuizWebsite.entity.Subject;

import com.Quiz.QuizWebsite.service.Subject_Service;

@Controller
@RequestMapping("/subjects")
public class Subject_Controller {

	@Autowired
	private Subject_Service sub_Ser;
	

	
	@GetMapping("/list")
	public String listOfSubject(Model model) {
		
		model.addAttribute("listofSub",sub_Ser.getAllSubjects());
		return"ListOfSubject";
	}
	 @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/add")
	    public String addSubjectForm(Model model) {
	        model.addAttribute("subject", new Subject());
	        return "AddSubject";
	    }

	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @PostMapping("/admin/add")
	    public String addSubjectSubmit(@ModelAttribute Subject subjectEntity,Model model,Principal principal) {
	    	sub_Ser.addSubject(subjectEntity,principal.getName());
	    	 model.addAttribute("msg", "Subject Added Successfully!");
	        return "redirect:/subjects/admin/manage";
	    }
	    
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/add")
	    public String addSubjectFormSA(Model model) {
	        model.addAttribute("subject", new Subject());
	        return "AddSubjectSA";
	    }

	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @PostMapping("/superadmin/add")
	    public String addSubjectSubmitSA(@ModelAttribute Subject subjectEntity,Model model,Principal principal) {
	    	sub_Ser.addSubject(subjectEntity,principal.getName());
	    	 model.addAttribute("msg", "Subject Added Successfully!");
	        return "redirect:/subjects/superadmin/manage";
	    }

	 
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/update/{id}")
	    public String updateSubjectForm(@PathVariable Long id, Model model) {
	        model.addAttribute("subject", sub_Ser.getSubjetcById(id));
	        return "UpdateSubject";
	    }

	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @PostMapping("/admin/update/{id}")
	    public String updateSubjectSubmit(@PathVariable Long id,@ModelAttribute Subject subjectEntity) {
	    	subjectEntity.setId(id);
	    	sub_Ser.updateSubject(subjectEntity);
	        return "redirect:/subjects/admin/manage";
	    }
	    
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/update/{id}")
	    public String updateSubjectFormSA(@PathVariable Long id, Model model) {
	        model.addAttribute("subject", sub_Ser.getSubjetcById(id));
	        return "UpdateSubjectSA";
	    }

	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @PostMapping("/superadmin/update/{id}")
	    public String updateSubjectSubmitSA(@ModelAttribute Subject subjectEntity) {
	    	sub_Ser.updateSubject(subjectEntity);
	        return "redirect:/subjects/superadmin/manage";
	    }

	    /* ---------------------------------------------------------
	       DELETE SUBJECT (ADMIN + SUPERADMIN)
	    --------------------------------------------------------- */
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/delete/{id}")
	    public String deleteSubject(@PathVariable Long id) {
	    	sub_Ser.deleteSubject(id);
	        return "redirect:/subjects/admin/manage";
	    }
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/delete/{id}")
	    public String deleteSubjectSA(@PathVariable Long id) {
	    	sub_Ser.deleteSubject(id);
	        return "redirect:/subjects/superadmin/manage";
	    }

	    /* ---------------------------------------------------------
	       MANAGE PAGE (ADMIN + SUPERADMIN)
	    --------------------------------------------------------- */
	    @PreAuthorize("hasAnyRole('ADMIN')")
	    @GetMapping("/admin/manage")
	    public String manageSubjects(Model model,Principal principal) {
	        model.addAttribute("subjects", sub_Ser.getAllSubjects_uploadedAdmin(principal.getName()));
	        return "ManageSubject";
	    }
	    @PreAuthorize("hasAnyRole('SUPERADMIN')")
	    @GetMapping("/superadmin/manage")
	    public String manageSubjectsSA(Model model) {
	        model.addAttribute("subjects", sub_Ser.getAllSubjects());
	        return "ManageSubjectSA";
	    }
	
}
