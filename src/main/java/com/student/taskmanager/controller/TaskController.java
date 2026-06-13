package com.student.taskmanager.controller;

import com.student.taskmanager.model.Task;
import com.student.taskmanager.model.User;
import com.student.taskmanager.repository.TaskRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepo;

    @PostMapping("/addTask")
    public String addTask(
            @RequestParam String title,
            @RequestParam String description,
            HttpSession session) {

        User user =
                (User) session.getAttribute("loggedUser");

        if(user==null) {
            return "redirect:/login";
        }

        Task task = new Task();

        task.setTitle(title);
        task.setDescription(description);
        task.setCompleted(false);
        task.setUser(user);

        taskRepo.save(task);

        return "redirect:/dashboard";
    }

    @GetMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable Long id) {

        taskRepo.deleteById(id);

        return "redirect:/dashboard";
    }

    @GetMapping("/completeTask/{id}")
    public String completeTask(@PathVariable Long id) {

        Task task =
                taskRepo.findById(id).orElse(null);

        if(task!=null) {

            task.setCompleted(
                    !task.isCompleted());

            taskRepo.save(task);
        }

        return "redirect:/dashboard";
    }
}