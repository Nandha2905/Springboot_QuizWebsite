package com.Quiz.QuizWebsite.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.service.User_Service;

@Controller
public class LoginController {

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	
	@Autowired
	private User_Service userService;
	
    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html
    }
    @GetMapping("/register")
    public String createUserForm(Model model) {
    	 model.addAttribute("user",new User());
        return "Register";
    }

    @PostMapping("/register")
    public String createUser(User userEntity, RedirectAttributes redirectAttributes) {
      	
    	 userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword())); 
    	userService.createUser(userEntity);
        redirectAttributes.addFlashAttribute("msg", "Registered Successfully");
        return "redirect:/login";
    }


   
}
