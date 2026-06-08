package com.example.menadzerzadanspringboot.init;

import com.example.menadzerzadanspringboot.model.Role;
import com.example.menadzerzadanspringboot.model.Task;
import com.example.menadzerzadanspringboot.model.User;
import com.example.menadzerzadanspringboot.repository.TaskRepository;
import com.example.menadzerzadanspringboot.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import java.util.List;

import java.util.Date;


@Component


public class DataLoader implements CommandLineRunner {

    private final PasswordEncoder passwordEncoder;

    private final UserRepository userRepository;

    private final TaskRepository taskRepository;

    public DataLoader(PasswordEncoder passwordEncoder, UserRepository userRepository, TaskRepository taskRepository) {

        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
        this.taskRepository = taskRepository;
    }



    @Override
    public void run(String... args) throws Exception {

        User admin = new User("admin", passwordEncoder.encode( "admin123"), "admin@gmail.com", Role.ADMIN);
        User user = new User("user", passwordEncoder.encode("user123"), "email", Role.USER);


        // może być    userRepository.save(admin);
        //        userRepository.save(user);
        // albo

        userRepository.saveAll(List.of(admin, user));
        System.out.println("Users loaded");

        Task adminTask1 = new Task("Pizza", "Przygotuj pizze", admin);
        Task adminTask2 = new Task("Burger", "Przygotuj burgera", admin);


        Task userTask1 = new Task("Makaron", "przygotuj makaron", user);
        Task userTask2 = new Task("Śniadanie", "przygotuj śniadanie", user);


        taskRepository.saveAll(List.of(adminTask1, adminTask2, userTask1, userTask2));
        System.out.println("Tasks loaded");
    }
}
