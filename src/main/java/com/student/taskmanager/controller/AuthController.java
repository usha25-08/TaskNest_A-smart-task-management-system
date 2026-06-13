package com.student.taskmanager.controller;

import com.student.taskmanager.model.User;
import com.student.taskmanager.repository.TaskRepository;
import com.student.taskmanager.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    @Autowired
    private UserRepository userRepo;

    @Autowired
    private TaskRepository taskRepo;

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        userRepo.save(user);

        session.setAttribute("loggedUser", user);

        return "redirect:/dashboard";
    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String email,
            @RequestParam String password,
            HttpSession session) {

        User user =
                userRepo.findByEmailAndPassword(email,password);

        if(user!=null) {

            session.setAttribute("loggedUser", user);

            return "redirect:/dashboard";
        }

        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(
            Model model,
            HttpSession session) {

        User user =
                (User) session.getAttribute("loggedUser");

        if(user==null) {
            return "redirect:/login";
        }

        model.addAttribute(
                "tasks",
                taskRepo.findByUser(user));

        model.addAttribute("user", user);

        return "dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {

        session.invalidate();

        return "redirect:/";
    }
}