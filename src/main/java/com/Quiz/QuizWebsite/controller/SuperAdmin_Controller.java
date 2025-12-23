package com.Quiz.QuizWebsite.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.service.User_Service;

@Controller
@RequestMapping("/superadmin")
@PreAuthorize("hasRole('SUPERADMIN')")
public class SuperAdmin_Controller {

	@Autowired
	private User_Service userService;
	@Autowired
	 private BCryptPasswordEncoder passwordEncoder;
    @GetMapping("/dashboard")
    public String dashboard() {
        return "superDashboard"; // superDashboard.html
    }
    
    
    @GetMapping("/add/user")
    public String  addUserForm()
    {
    	return "AddUser";
    }
    @PostMapping("/add/user")
    public String addtheUser(User user, RedirectAttributes ra)
    {
    	
    	if( user.getRole().equals("USER"))
    	{
    	 user.setPassword(passwordEncoder.encode("user@123"));
    	ra.addFlashAttribute("msg","User Added Sucessfully");
    	}
    	
    	if(user.getRole().equals("ADMIN") ){
    		user.setPassword(passwordEncoder.encode("admin@123"));
    		ra.addFlashAttribute("msg","User Added Sucessfully");
    	}
    	userService.createUser(user);
    	return "redirect:/superadmin/dashboard";
    }
    
    
    @GetMapping("/profile")
    public String showProfile(Principal principal ,Model model)
    {
    	User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("superadmin", loggedUser);
        return "SuperadminProfile";
    }
    
  

  
    @GetMapping("/edit-profile")
    public String editProfilePage(Principal principal, Model model) {
        User loggedUser = userService.getByUsername(principal.getName());
        model.addAttribute("superadmin", loggedUser);
        return "editSuperadminProfile";
    }

    
    @PostMapping("/update-profile")
    public String updateProfile(User userForm, Principal principal) {

        userService.updateUserProfile(principal.getName(), userForm);

        return "redirect:/superadmin/dashboard?updated=true";
    }
    
    @GetMapping("/mange-users")
    public String ShowUserManagementPage(Model model)
    {
    	List<User> userList = userService.getUsersByRole("USER");
        model.addAttribute("users", userList);
    	return "ManageUsers";
    }
    
    @GetMapping("/mange-admins")
    public String ShowAdminManagementPage(Model model)
    {
    	List<User> adminList = userService.getUsersByRole("ADMIN");
        model.addAttribute("admins", adminList);
    	return "ManageAdmins";
    }
    
    @GetMapping("/delete-users/{id}")
    public String DeleteUsers(@PathVariable  Long id)
    {
    	userService.deleteUser(id);
    	return "redirect:/superadmin/mange-users";
    }
    @GetMapping("/delete-admin/{id}")
    public String DeleteAdmins(@PathVariable Long id)
    {
    	userService.deleteUser(id);
    	return "redirect:/superadmin/mange-admins";
    }
    
    
    @GetMapping("/update-user/{id}")
    public String UpdateUserForm(@PathVariable Long id,Model model)
    {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        return "UpadteUser";
    }
    
    @PostMapping("/update-user")
    public String UpdateUser(@ModelAttribute("users") User user)
    {
    	userService.updateUserById(user.getId(), user);
    	return "redirect:/superadmin/mange-users";
    }
    
    @GetMapping("/update-admin/{id}")
    public String UpdateAdminForm(@PathVariable Long id,Model model)
    {
        User admin = userService.getUserById(id);
        model.addAttribute("admin", admin);
        return "UpadteAdmin";
    }
    
    @PostMapping("/update-admin")
    public String UpdateAdmin(@ModelAttribute("admin") User user)
    {
    	userService.updateUserById(user.getId(), user);
    	return "redirect:/superadmin/mange-admins";
    }
}

