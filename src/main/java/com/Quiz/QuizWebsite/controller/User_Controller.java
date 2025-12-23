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

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
@PreAuthorize("hasRole('USER')")
public class User_Controller {

    @Autowired
    private User_Service userService;

    // ✔ USER HOME PAGE
    @GetMapping("/home")
    public String userHome(Principal principal, Model model,HttpSession session) {
        User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("user", loggedUser);
        session.setAttribute("userId", loggedUser.getId());
        return "userHome";
    }
    
    @GetMapping("/profile")
    public String showProfile(Principal principal ,Model model)
    {
    	User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("user", loggedUser);
        return "userProfile";
    }
  

    // ✔ EDIT PROFILE PAGE
    @GetMapping("/edit-profile")
    public String editProfilePage(Principal principal, Model model) {
        User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("user", loggedUser);
        return "editProfile";
    }

    // ✔ UPDATE PROFILE
    @PostMapping("/update-profile")
    public String updateProfile(User userForm, Principal principal) {

        userService.updateUserProfile(principal.getName(), userForm);

        return "redirect:/user/home?updated=true";
    }

    
   
}

