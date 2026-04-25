package com.example.footballmanager.service;

import com.example.footballmanager.model.AppUser;
import com.example.footballmanager.model.Player;
import com.example.footballmanager.repository.PlayerRepository;
import com.example.footballmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository repository;

    @Autowired
    private UserRepository userRepository;

    public List<Player> findAll() { return repository.findAll(); }
    public void save(Player player) { repository.save(player); }
    public Player findById(Long id) { return repository.findById(id).orElse(null); }
    public void deleteById(Long id) { repository.deleteById(id); }


    public void updateStats(Long id, int goals, int assists, int pace, String photoUrl) {
        Player player = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Футболист не найден"));

        player.setGoals(goals);
        player.setAssists(assists);
        player.setPace(pace);
        if (photoUrl != null) {
            player.setPhotoUrl(photoUrl.trim().isEmpty() ? null : photoUrl.trim());
        }

        repository.save(player);
    }


    public void toggleFavorite(String username, Long playerId) {
        AppUser user = userRepository.findByUsername(username);
        Player player = repository.findById(playerId)
                .orElseThrow(() -> new RuntimeException("Игрок не найден"));

        if (user.getFavoritePlayers().contains(player)) {
            user.getFavoritePlayers().remove(player);
        } else {
            user.getFavoritePlayers().add(player);
        }
        userRepository.save(user);
    }

    public java.util.List<Long> getFavoritePlayerIds(String username) {
        AppUser user = userRepository.findByUsername(username);
        if (user == null || user.getFavoritePlayers() == null) return java.util.Collections.emptyList();
        java.util.List<Long> ids = new java.util.ArrayList<>();
        for (Player p : user.getFavoritePlayers()) ids.add(p.getId());
        return ids;
    }


    public List<Player> search(String name, String position, Long clubId) {
        String searchName = (name != null && !name.trim().isEmpty()) ? name.trim() : null;
        String searchPosition = (position != null && !position.trim().isEmpty()) ? position.trim() : null;

        if (searchName == null && searchPosition == null && clubId == null) {
            return repository.findAll();
        }

        return repository.searchPlayers(searchName, searchPosition, clubId);
    }

    /**
     * Returns the best player by a simple scoring formula (weights: goals=4, assists=3, pace=1).
     * If no players present returns null.
     */
    public Player getBestPlayer() {
        return repository.findAll().stream()
                .max((p1, p2) -> {
                    int s1 = p1.getGoals() * 4 + p1.getAssists() * 3 + p1.getPace();
                    int s2 = p2.getGoals() * 4 + p2.getAssists() * 3 + p2.getPace();
                    return Integer.compare(s1, s2);
                }).orElse(null);
    }
}