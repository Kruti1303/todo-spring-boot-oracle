package com.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.models.Tasks;
import com.services.TaskServices;

@Controller
@RequestMapping("/tasks")
public class TaskController {
    private final TaskServices taskServices;

    public TaskController(TaskServices taskServices) {
        this.taskServices = taskServices;
    }

    @GetMapping
    public String getTasks(Model model) {
        List<Tasks> tasks = taskServices.getAllTasks();
        model.addAttribute("tasks", tasks);
        return "tasks";
    }
    
    @PostMapping
    public String createTask(@RequestParam String title) {
        taskServices.createTask(title);
        
        return "redirect:/tasks";
    }
    @GetMapping("/{id}/delete")
    public String deleteTasks(@PathVariable Long id) {
        taskServices.deleteTasks(id);
        return "redirect:/tasks";
    }
    
    @GetMapping("/{id}/toggle")
    public String toggleTasks(@PathVariable Long id) {
        taskServices.toggleTasks(id);
        return "redirect:/tasks";
    }
}