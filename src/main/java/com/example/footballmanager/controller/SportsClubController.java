package com.example.footballmanager.controller;

import com.example.footballmanager.model.SportsClub;
import com.example.footballmanager.service.SportsClubService;
import com.example.footballmanager.service.PlayerService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class SportsClubController {

    @Autowired
    private SportsClubService service;

    @Autowired
    private PlayerService playerService;

    @Value("${file.upload-dir:#{systemProperties['user.home'] + '/football-manager/uploads'}}")
    private String uploadDir;

    // Home
    @GetMapping("/clubs")
    public String viewClubs(Model model) {
        model.addAttribute("clubs", service.findAll());
        model.addAttribute("newClub", new SportsClub());
        model.addAttribute("bestPlayer", playerService.getBestPlayer());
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
    public String updateClub(@PathVariable Long id, @ModelAttribute("club") SportsClub club,
                             @RequestParam(required = false) MultipartFile logoFile) {
        club.setId(id);

        // handle uploaded logo file
        if (logoFile != null && !logoFile.isEmpty()) {
            try {
                java.nio.file.Path uploadPath = java.nio.file.Paths.get(uploadDir, "clubs");
                if (!java.nio.file.Files.exists(uploadPath)) {
                    java.nio.file.Files.createDirectories(uploadPath);
                }
                String original = logoFile.getOriginalFilename();
                String ext = "";
                if (original != null && original.contains(".")) {
                    ext = original.substring(original.lastIndexOf('.'));
                }
                String filename = "club-" + id + "-" + System.currentTimeMillis() + ext;
                java.nio.file.Path filePath = uploadPath.resolve(filename);
                java.nio.file.Files.copy(logoFile.getInputStream(), filePath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                club.setLogoUrl("/uploads/clubs/" + filename);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        }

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

        // Создаем пустого игрока
        model.addAttribute("newPlayer", new com.example.footballmanager.model.Player());

        return "club-details";
    }
}