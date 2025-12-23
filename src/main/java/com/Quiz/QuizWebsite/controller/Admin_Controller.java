package com.Quiz.QuizWebsite.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.service.User_Service;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class Admin_Controller {

	
	
	@Autowired
	private User_Service userService;
	
    @GetMapping("/dashboard")
    public String dashboard(Principal principal ,Model model) {
    	User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("admin", loggedUser);
        return "dashboard"; // dashboard.html
    }
    
    @GetMapping("/profile")
    public String showProfile(Principal principal ,Model model)
    {
    	User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("admin", loggedUser);
        return "adminProfile";
    }
  

  
    @GetMapping("/edit-profile")
    public String editProfilePage(Principal principal, Model model) {
        User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("admin", loggedUser);
        return "editadminProfile";
    }

    
    @PostMapping("/update-profile")
    public String updateProfile(User userForm, Principal principal) {

        userService.updateUserProfile(principal.getName(), userForm);

        return "redirect:/admin/dashboard?updated=true";
    }
    

}

