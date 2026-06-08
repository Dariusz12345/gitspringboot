package com.example.menadzerzadanspringboot.repository;

import com.example.menadzerzadanspringboot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.menadzerzadanspringboot.model.Task;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    // pobierz zadania danego użytkownika

    List<Task> findByUser(User user);

}
