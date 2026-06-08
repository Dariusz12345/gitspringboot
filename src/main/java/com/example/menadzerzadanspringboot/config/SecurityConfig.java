package com.example.menadzerzadanspringboot.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class SecurityConfig {



    @Bean

    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
@Bean

public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{

        http.authorizeHttpRequests(authorizeHttpRequest ->
                authorizeHttpRequest
                        .requestMatchers("/users/**").hasRole("ADMIN")
                        .requestMatchers("/tasks/**").hasAnyRole("ADMIN", "USER")
                        .anyRequest().permitAll()
                )
//                .formLogin(Customizer.withDefaults());

                .formLogin(formLogin -> formLogin.loginPage("/login")
                        .defaultSuccessUrl("/tasks").permitAll());


return http.build();


}


}
