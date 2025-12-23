package com.Quiz.QuizWebsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Quiz.QuizWebsite.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

	public User findByUsername(String username);

	public List<User> findByRole(String string);
}
