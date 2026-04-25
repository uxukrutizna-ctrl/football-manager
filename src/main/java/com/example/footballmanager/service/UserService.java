package com.example.footballmanager.service;

import com.example.footballmanager.model.AppUser;
import com.example.footballmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    public void registerNewUser(AppUser user) {
        //чекаем логин
        if (userRepository.findByUsername(user.getUsername()) != null) {
            throw new RuntimeException("Пользователь с таким логином уже существует!");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        user.setRole("ROLE_USER");
        userRepository.save(user);

        try {
            emailService.sendEmail(
                    user.getEmail(),
                    "Успешная регистрация",
                    "Добро пожаловать в Football Manager, " + user.getUsername() + "!"
            );
        } catch (Exception e) {
            System.err.println("Почта не ушла, но юзер сохранен: " + e.getMessage());
        }
    }
}