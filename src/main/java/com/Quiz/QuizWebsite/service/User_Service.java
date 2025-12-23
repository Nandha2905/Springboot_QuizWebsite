package com.Quiz.QuizWebsite.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.repository.UserRepository;

@Service
public class User_Service {

    
    private UserRepository userRepository;

    private BCryptPasswordEncoder passwordEncoder;
    @Autowired
    public User_Service(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    // ✔ Get all users (Admin only)
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    // ✔ Get user by ID
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User id " + id + " not found"));
    }

    // ✔ Create user (password encoded)
    public void createUser(User user) {
    	// user.setRole("USER"); 
//        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
    }

    // ✔ Get user by username (for login)
    public User getByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    // ✔ Update logged-in user's own profile
    public void updateUserProfile(String username, User newData) {

        User existing = userRepository.findByUsername(username);

        if (existing == null) {
            throw new RuntimeException("User not found");
        }

        if (newData.getName() != null && !newData.getName().isEmpty()) {
            existing.setName(newData.getName());
        }

        if (newData.getPassword() != null && !newData.getPassword().isEmpty()) {
            existing.setPassword(passwordEncoder.encode(newData.getPassword()));
        }

        userRepository.save(existing);
    }

    // ✔ Delete user by ID
    public void deleteUser(Long id) {
        userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User id " + id + " not found"));
        userRepository.deleteById(id);
    }


	public List<User> getUsersByRole(String string) {
		return userRepository.findByRole(string);
		
	}
	public void updateUserById(Long id, User form) {

	    User user = userRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("User not found"));

	    user.setName(form.getName());
	    
//	    user.setRole(form.getRole()); // If applicable
	    // Add any other fields

	    userRepository.save(user);
	}

}
