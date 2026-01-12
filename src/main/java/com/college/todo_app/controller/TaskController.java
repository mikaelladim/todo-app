package com.college.todo_app.controller;

import com.college.todo_app.model.Task;
import com.college.todo_app.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    // Ενημερωμένο Search στην αρχική σελίδα (συμπεριλαμβάνει το φίλτρο)
    @GetMapping("/")
    public String viewHomePage(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        List<Task> listTasks;
        if (keyword != null && !keyword.isEmpty()) {
            listTasks = taskRepository.findByTitleContainingIgnoreCase(keyword);
        } else {
            listTasks = taskRepository.findAll();
        }
        model.addAttribute("listTasks", listTasks);
        return "index";
    }

    @PostMapping("/saveTask")
    public String saveTask(@ModelAttribute("task") Task task) {
        taskRepository.save(task);
        return "redirect:/";
    }

    @GetMapping("/deleteTask/{id}")
    public String deleteTask(@PathVariable(value = "id") long id) {
        taskRepository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/completeTask/{id}")
    public String completeTask(@PathVariable long id) {
        Task task = taskRepository.findById(id).orElseThrow();
        // Αντιστρέφει την κατάσταση (αν ήταν false γίνεται true και αντίστροφα)
        task.setCompleted(!task.isCompleted());
        taskRepository.save(task);
        return "redirect:/";
    }
}