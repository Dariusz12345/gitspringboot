package com.example.menadzerzadanspringboot.service;


import com.example.menadzerzadanspringboot.model.Task;
import com.example.menadzerzadanspringboot.model.User;
import com.example.menadzerzadanspringboot.repository.TaskRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;


    public TaskService(TaskRepository taskRepository) {

        this.taskRepository = taskRepository;
    }

    public List<Task> getTasksForUser(User user){

        return taskRepository.findByUser(user);
    }

    public Task addTask(Task task, User user){

        task.setUser(user);

        return taskRepository.save(task);
    }

public void deleteTask(int taskId, User user) {

        Task task = taskRepository.findById(taskId).orElseThrow(() -> new IllegalArgumentException("Użytkownik nie istnieje"));

        if(!task.getUser().getUsername().equals(user.getUsername())) throw new IllegalArgumentException("Możesz usuwać tylko swoje zadania");


        taskRepository.delete(task);
}


}
