package com.example.footballmanager.service;

import com.example.footballmanager.model.Player;
import com.example.footballmanager.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository repository;

    public List<Player> findAll() { return repository.findAll(); }
    public void save(Player player) { repository.save(player); }
    public Player findById(Long id) { return repository.findById(id).orElse(null); }
    public void deleteById(Long id) { repository.deleteById(id); }

    // метод для поиска
    public List<Player> search(String name, String position, Long clubId) {
        // пробелы убираем чтобы не мешало
        String searchName = (name != null && !name.trim().isEmpty()) ? name.trim() : null;
        String searchPosition = (position != null && !position.trim().isEmpty()) ? position.trim() : null;

        // пусто = @
        if (searchName == null && searchPosition == null && clubId == null) {
            return repository.findAll();
        }

        return repository.searchPlayers(searchName, searchPosition, clubId);
    }
}