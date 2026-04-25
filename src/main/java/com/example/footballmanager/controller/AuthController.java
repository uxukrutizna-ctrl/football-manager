package com.example.footballmanager.controller;

import com.example.footballmanager.model.AppUser;
import com.example.footballmanager.repository.UserRepository;
import com.example.footballmanager.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new AppUser());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(@Valid @ModelAttribute("user") AppUser user, BindingResult result) {
        if (result.hasErrors()) {
            return "register";
        }
        try {
            userService.registerNewUser(user);
            return "redirect:/login?success";
        } catch (RuntimeException e) {
            return "redirect:/register?error";
        }
    }


    @GetMapping("/favorites")
    public String viewFavorites(Model model, Authentication authentication) {
        if (authentication == null) {
            return "redirect:/login"; // Если не залогинен — в сад
        }


        String username = authentication.getName();


        AppUser currentUser = userRepository.findByUsername(username);


        model.addAttribute("favoritePlayers", currentUser.getFavoritePlayers());
        model.addAttribute("username", username);

        return "favorites"; // Будем создавать этот файл
    }
}