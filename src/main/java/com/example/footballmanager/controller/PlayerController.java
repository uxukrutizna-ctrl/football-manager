package com.example.footballmanager.controller;

import com.example.footballmanager.model.Player;
import com.example.footballmanager.service.PlayerService;
import com.example.footballmanager.service.SportsClubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PlayerController {

    @Autowired
    private PlayerService playerService;

    @Autowired
    private SportsClubService clubService;


    @GetMapping("/players")
    public String viewPlayers(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String position,
            @RequestParam(required = false) Long clubId,
            Model model) {

        // Вызываем поиск
        model.addAttribute("players", playerService.search(name, position, clubId));
        model.addAttribute("clubs", clubService.findAll());


        model.addAttribute("searchName", name);
        model.addAttribute("searchPosition", position);
        model.addAttribute("searchClubId", clubId);

        return "players";
    }

    @PostMapping("/players/save")
    public String savePlayer(@ModelAttribute("newPlayer") Player player) {
        playerService.save(player);
        // игрок добавлен значит идем на хоум клуба
        if (player.getSportsClub() != null) {
            return "redirect:/clubs/" + player.getSportsClub().getId();
        }
        return "redirect:/players";
    }

    @GetMapping("/players/edit/{id}")
    public String editPlayerForm(@PathVariable Long id, Model model) {
        model.addAttribute("player", playerService.findById(id));
        model.addAttribute("clubs", clubService.findAll());
        return "player-edit";
    }

    @PostMapping("/players/update/{id}")
    public String updatePlayer(@PathVariable Long id, @ModelAttribute("player") Player player) {
        player.setId(id);
        playerService.save(player);
        return "redirect:/players";
    }

    @GetMapping("/players/delete/{id}")
    public String deletePlayer(@PathVariable Long id) {
        playerService.deleteById(id);
        return "redirect:/players";
    }
}