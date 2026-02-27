package com.example.footballmanager.repository;

import com.example.footballmanager.model.SportsClub;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SportsClubRepository extends JpaRepository<SportsClub, Long> {
}