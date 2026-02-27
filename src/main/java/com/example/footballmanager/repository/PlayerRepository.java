package com.example.footballmanager.repository;

import com.example.footballmanager.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PlayerRepository extends JpaRepository<Player, Long> {

    // для поиска игроков
    @Query("SELECT p FROM Player p WHERE " +
            "(:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:position IS NULL OR LOWER(p.position) LIKE LOWER(CONCAT('%', :position, '%'))) AND " +
            "(:clubId IS NULL OR p.sportsClub.id = :clubId)")
    List<Player> searchPlayers(@Param("name") String name,
                               @Param("position") String position,
                               @Param("clubId") Long clubId);
}