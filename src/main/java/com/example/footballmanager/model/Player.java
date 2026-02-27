package com.example.footballmanager.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore; // <-- 1. ДОБАВИТЬ ЭТОТ ИМПОРТ

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String position;

    @ManyToOne
    @JoinColumn(name = "club_id")
    @JsonIgnore
    private SportsClub sportsClub;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public SportsClub getSportsClub() { return sportsClub; }
    public void setSportsClub(SportsClub sportsClub) { this.sportsClub = sportsClub; }
}