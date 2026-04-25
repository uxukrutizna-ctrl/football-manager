package com.example.footballmanager.controller;

import com.example.footballmanager.model.Player;
import com.example.footballmanager.model.SportsClub;
import com.example.footballmanager.repository.PlayerRepository;
import com.example.footballmanager.repository.SportsClubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private PlayerRepository playerRepository;

    @Autowired
    private SportsClubRepository sportsClubRepository;

    @Value("${file.upload-dir:#{systemProperties['user.home'] + '/football-manager/uploads'}}")
    private String uploadDir;

    @GetMapping
    public String adminPanel(Model model) {
        model.addAttribute("players", playerRepository.findAll());
        model.addAttribute("clubs", sportsClubRepository.findAll());
        // collect uploaded media lists for admin
        try {
            java.nio.file.Path playersPath = java.nio.file.Paths.get(uploadDir, "players");
            java.nio.file.Path clubsPath = java.nio.file.Paths.get(uploadDir, "clubs");
            java.util.List<String> playersFiles = new java.util.ArrayList<>();
            java.util.List<String> clubsFiles = new java.util.ArrayList<>();
            if (java.nio.file.Files.exists(playersPath)) {
                try (java.util.stream.Stream<java.nio.file.Path> s = java.nio.file.Files.list(playersPath)) {
                    s.forEach(p -> playersFiles.add(p.getFileName().toString()));
                }
            }
            if (java.nio.file.Files.exists(clubsPath)) {
                try (java.util.stream.Stream<java.nio.file.Path> s = java.nio.file.Files.list(clubsPath)) {
                    s.forEach(p -> clubsFiles.add(p.getFileName().toString()));
                }
            }
            model.addAttribute("playersFiles", playersFiles);
            model.addAttribute("clubsFiles", clubsFiles);
        } catch (Exception e) {
            // ignore listing errors for now
        }
        return "admin-panel";
    }

    // Player CRUD
    @PostMapping("/players/add")
    public String addPlayer(Player player) {
        playerRepository.save(player);
        return "redirect:/admin";
    }

    @GetMapping("/players/delete/{id}")
    public String deletePlayer(@PathVariable("id") long id) {
        Player player = playerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid player Id:" + id));
        playerRepository.delete(player);
        return "redirect:/admin";
    }

    @PostMapping("/players/assign-photo")
    public String assignPlayerPhoto(@RequestParam("id") long id, @RequestParam("filename") String filename) {
        Player player = playerRepository.findById(id).orElse(null);
        if (player != null && filename != null && !filename.trim().isEmpty()) {
            player.setPhotoUrl("/uploads/players/" + java.nio.file.Paths.get(filename).getFileName().toString());
            playerRepository.save(player);
        }
        return "redirect:/admin";
    }

    // Club CRUD
    @PostMapping("/clubs/add")
    public String addClub(SportsClub club) {
        sportsClubRepository.save(club);
        return "redirect:/admin";
    }

    @GetMapping("/clubs/delete/{id}")
    public String deleteClub(@PathVariable("id") long id) {
        SportsClub club = sportsClubRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid club Id:" + id));
        sportsClubRepository.delete(club);
        return "redirect:/admin";
    }

    @PostMapping("/clubs/assign-logo")
    public String assignClubLogo(@RequestParam("id") long id, @RequestParam("filename") String filename) {
        SportsClub club = sportsClubRepository.findById(id).orElse(null);
        if (club != null && filename != null && !filename.trim().isEmpty()) {
            club.setLogoUrl("/uploads/clubs/" + java.nio.file.Paths.get(filename).getFileName().toString());
            sportsClubRepository.save(club);
        }
        return "redirect:/admin";
    }

    @PostMapping("/media/delete")
    public String deleteMedia(@RequestParam("type") String type, @RequestParam("filename") String filename) {
        if (type == null || filename == null) return "redirect:/admin";
        String safeName = java.nio.file.Paths.get(filename).getFileName().toString();
        java.nio.file.Path target = java.nio.file.Paths.get(uploadDir, type, safeName);
        try {
            java.nio.file.Files.deleteIfExists(target);
            // clear references in DB
            String url = "/uploads/" + type + "/" + safeName;
            if ("players".equals(type)) {
                java.util.List<Player> all = playerRepository.findAll();
                for (Player p : all) {
                    if (url.equals(p.getPhotoUrl())) {
                        p.setPhotoUrl(null);
                        playerRepository.save(p);
                    }
                }
            } else if ("clubs".equals(type)) {
                java.util.List<SportsClub> all = sportsClubRepository.findAll();
                for (SportsClub c : all) {
                    if (url.equals(c.getLogoUrl())) {
                        c.setLogoUrl(null);
                        sportsClubRepository.save(c);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin";
    }
}