package com.example.menadzerzadanspringboot.controller;

import com.example.menadzerzadanspringboot.model.Task;
import com.example.menadzerzadanspringboot.model.User;
import com.example.menadzerzadanspringboot.service.TaskService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")

public class TaskController {

    public final TaskService taskService;

    public TaskController(TaskService taskService) {

        this.taskService = taskService;
    }

    @GetMapping
    public List<Task> getTasksForUser(@AuthenticationPrincipal User user) {

return taskService.getTasksForUser(user);
    }

    @PostMapping
    public Task addTask(@RequestBody Task task, @AuthenticationPrincipal User user) {

     return taskService.addTask(task, user);
    }

@DeleteMapping("/{taskId}")
    public void deleteTask(@PathVariable int taskId, @AuthenticationPrincipal User user){


        taskService.deleteTask(taskId, user);
}



}
