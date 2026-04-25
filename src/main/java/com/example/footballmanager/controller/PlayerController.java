package com.example.footballmanager.controller;

import com.example.footballmanager.model.Player;
import com.example.footballmanager.service.PlayerService;
import com.example.footballmanager.service.SportsClubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.beans.factory.annotation.Value;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Controller
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private SportsClubService clubService;

    @Value("${file.upload-dir:#{systemProperties['user.home'] + '/football-manager/uploads'}}")
    private String uploadDir;

    @GetMapping("/players")
    public String viewPlayers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) Long clubId,
            Model model,
            Authentication authentication) {

        model.addAttribute("players", playerService.search(name, position, clubId));
        model.addAttribute("clubs", clubService.findAll());

        model.addAttribute("searchName", name);
        model.addAttribute("searchPosition", position);
        model.addAttribute("searchClubId", clubId);
        if (authentication != null && authentication.isAuthenticated()) {
            model.addAttribute("favoriteIds", playerService.getFavoritePlayerIds(authentication.getName()));
        }

        return "players";
    }

    @GetMapping("/players/{id}")
    public String viewPlayerProfile(@PathVariable Long id, Model model) {
        Player player = playerService.findById(id);
        if (player == null) {
            return "redirect:/players"; // or a 404 page
        }
        model.addAttribute("player", player);
        return "player-details";
    }

    @PostMapping("/players/save")
    public String savePlayer(@ModelAttribute("newPlayer") Player player) {
        playerService.save(player);
        if (player.getSportsClub() != null) {
            return "redirect:/clubs/" + player.getSportsClub().getId();
        }
        return "redirect:/players";
    }


    @GetMapping("/players/edit/{id}")
    public String editPlayerForm(@PathVariable Long id, Model model) {
        Player player = playerService.findById(id);
        model.addAttribute("player", player);
        model.addAttribute("clubs", clubService.findAll());
        return "player-edit"; // Убедись, что в этом HTML есть поля для goals, assists и pace
    }


    @PostMapping("/players/update-stats")
    public String updatePlayerStats(@RequestParam Long id,
                                    @RequestParam int goals,
                                    @RequestParam int assists,
                                    @RequestParam int pace,
                                    @RequestParam(required = false) String photoUrl,
                                    @RequestParam(required = false) MultipartFile photoFile) {

        // If a file was uploaded, save it to configured uploads directory and construct a URL
        if (photoFile != null && !photoFile.isEmpty()) {
            try {
                Path uploadPath = Paths.get(uploadDir, "players");
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                String original = photoFile.getOriginalFilename();
                String ext = "";
                if (original != null && original.contains(".")) {
                    ext = original.substring(original.lastIndexOf('.'));
                }
                String filename = "player-" + id + "-" + System.currentTimeMillis() + ext;
                Path filePath = uploadPath.resolve(filename);
                Files.copy(photoFile.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

                // set photoUrl to be served from /uploads/players/
                photoUrl = "/uploads/players/" + filename;
            } catch (IOException e) {
                // log error in real app - for now print stacktrace and proceed with photoUrl if provided
                e.printStackTrace();
            }
        }

        playerService.updateStats(id, goals, assists, pace, photoUrl);
        return "redirect:/players";
    }


    @PostMapping("/players/favorite/{id}")
    public String toggleFavorite(@PathVariable Long id, Authentication authentication) {
        if (authentication != null) {
            String username = authentication.getName();
            playerService.toggleFavorite(username, id);
        }
        return "redirect:/players";
    }

    @GetMapping("/players/delete/{id}")
    public String deletePlayer(@PathVariable Long id) {
        playerService.deleteById(id);
        return "redirect:/players";
    }
}