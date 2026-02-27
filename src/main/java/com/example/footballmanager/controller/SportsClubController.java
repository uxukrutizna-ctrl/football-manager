package com.example.footballmanager.controller;

import com.example.footballmanager.model.SportsClub;
import com.example.footballmanager.service.SportsClubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SportsClubController {

    @Autowired
    private SportsClubService service;

    // Home
    @GetMapping("/clubs")
    public String viewClubs(Model model) {
        model.addAttribute("clubs", service.findAll());
        model.addAttribute("newClub", new SportsClub());
        return "clubs";
    }

    // Add
    @PostMapping("/clubs/save")
    public String saveClub(@ModelAttribute("newClub") SportsClub club) {
        service.save(club);
        return "redirect:/clubs";
    }

    // Edit
    @GetMapping("/clubs/edit/{id}")
    public String editClubForm(@PathVariable Long id, Model model) {
        SportsClub club = service.findById(id);
        model.addAttribute("club", club);
        return "club-edit";
    }

    // данные клуба
    @PostMapping("/clubs/update/{id}")
    public String updateClub(@PathVariable Long id, @ModelAttribute("club") SportsClub club) {
        club.setId(id);
        service.save(club);
        return "redirect:/clubs";
    }

    // Удаление клуба
    @GetMapping("/clubs/delete/{id}")
    public String deleteClub(@PathVariable Long id) {
        service.deleteById(id);
        return "redirect:/clubs";
    }


    @GetMapping("/clubs/{id}")
    public String viewClubDetails(@PathVariable Long id, Model model) {
        SportsClub club = service.findById(id);
        model.addAttribute("club", club);

        // Создаем пустого игрока для формы добавления прямо на странице клуба
        model.addAttribute("newPlayer", new com.example.footballmanager.model.Player());

        return "club-details";
    }
}