package com.Quiz.QuizWebsite.controller;



import java.security.Principal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Quiz.QuizWebsite.entity.Question;
import com.Quiz.QuizWebsite.entity.Quiz;
import com.Quiz.QuizWebsite.entity.Subject;
import com.Quiz.QuizWebsite.entity.User;
import com.Quiz.QuizWebsite.service.Question_Service;
import com.Quiz.QuizWebsite.service.Quiz_Service;
import com.Quiz.QuizWebsite.service.Subject_Service;
import com.Quiz.QuizWebsite.service.User_Service;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/quiz")
public class Quiz_Controller {

    @Autowired
    private Quiz_Service quizService;

    @Autowired
    private Question_Service questionService;

    @Autowired
    private Subject_Service subjectService;

    @Autowired
    private User_Service userService;

   
    @GetMapping("/list")
    public String getAllQuizzes(Model model) {
        model.addAttribute("quizzes", quizService.getAllQuiz());
        return "QuizPage";
    }

  
    @PreAuthorize("hasRole('USER')")
    @GetMapping("/start")
    public String startQuiz(@RequestParam("subject") String subject, Model model) {

        List<Question> questions = questionService.getQuestionsBySubject(subject);

        model.addAttribute("questionList", questions);
        model.addAttribute("subject", subject);

        return "QuizStart";
    }

   
    @PreAuthorize("hasRole('USER')")
    @PostMapping("/submit")
    public String submitQuiz(
            @RequestParam Map<String, String> formData,
            @RequestParam("subject") String subject,
            Model model,
            HttpSession session) {

        // Get all questions from subject
        List<Question> questions = questionService.getQuestionsBySubject(subject);

        Map<Long, String> userAnswers = new HashMap<>();

        for (Map.Entry<String, String> entry : formData.entrySet()) {
            try {
                Long id = Long.parseLong(entry.getKey());
                userAnswers.put(id, entry.getValue());
            } catch (Exception ignored) {}
        }

        int total = questions.size();
        int score = quizService.calculateScore(userAnswers);

        // ⭐ Build Result List
        List<Map<String, Object>> resultList = new ArrayList<>();

        for (Question q : questions) {
            Map<String, Object> row = new HashMap<>();

            row.put("question", q.getQuestionname());

            String selectedOption = userAnswers.get(q.getId());
            String userAnswerText = quizService.getAnswerText(q, selectedOption);

            row.put("userAnswer", userAnswerText);
            row.put("correctAnswer", q.getCorrectAns());

            boolean isCorrect = userAnswerText.equals(q.getCorrectAns());
            row.put("isCorrect", isCorrect);

            resultList.add(row);
        }


        model.addAttribute("resultList", resultList);

        // Show result
        model.addAttribute("score", score);
        model.addAttribute("total", total);

        // Save quiz result
        Quiz quiz = new Quiz();
        quiz.setQuizname(subject + "_Quiz");
        quiz.setScore(score);
        quiz.setTotalQuestion(total);

        Subject subjectEntity = subjectService.getSubjetcByName(subject);
        quiz.setSubject(subjectEntity);

        Long userId = (Long) session.getAttribute("userId");
        User user = userService.getUserById(userId);
        quiz.setUser(user);

        quizService.addQuiz(quiz);

        return "QuizResult";
    }
    @GetMapping("/results")
    public String showResult(Model model, Principal principal) {

        // Get logged-in username
        String loggedUserName = principal.getName();

        // Get user object
        User user = userService.getByUsername(loggedUserName);

        // Fetch ALL quiz results by user ID
        List<Quiz> resultList = quizService.getQuizByUserId(user.getId());

        // Add to model
        model.addAttribute("user_info", user);
        model.addAttribute("quiz_info", resultList);

        return "resultPage";
    }

    
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/admin/manage")
    public String manageQuiz(Model model) {
        model.addAttribute("quizList", quizService.getAllQuiz());
        return "ManageQuiz";
    }
    @PreAuthorize("hasAnyRole('SUPERADMIN')")
    @GetMapping("/superadmin/manage")
    public String manageQuizSA(Model model) {
        model.addAttribute("quizList", quizService.getAllQuiz());
        return "ManageQuizSA";
    }

  
    @PreAuthorize("hasAnyRole('ADMIN')")
    @GetMapping("/admin/delete/{id}")
    public String deleteQuiz(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return "redirect:/quiz/admin/manage";
    }
    @PreAuthorize("hasAnyRole('SUPERADMIN')")
    @GetMapping("/superadmin/delete/{id}")
    public String deleteQuizSA(@PathVariable Long id) {
        quizService.deleteQuiz(id);
        return "redirect:/quiz/superadmin/manage";
    }
}
