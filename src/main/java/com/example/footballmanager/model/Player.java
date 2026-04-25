package com.example.footballmanager.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
public class Player {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String position;

    private int goals;
    private int assists;
    private int pace;
    private String photoUrl;

    @ManyToOne
    @JoinColumn(name = "club_id")
    @JsonIgnore
    private SportsClub sportsClub;

    public Player() {
    }

    private Player(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.position = builder.position;
        this.goals = builder.goals;
        this.assists = builder.assists;
        this.pace = builder.pace;
        this.sportsClub = builder.sportsClub;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public int getGoals() { return goals; }
    public void setGoals(int goals) { this.goals = goals; }

    public int getAssists() { return assists; }
    public void setAssists(int assists) { this.assists = assists; }

    public int getPace() { return pace; }
    public void setPace(int pace) { this.pace = pace; }

    public SportsClub getSportsClub() { return sportsClub; }
    public void setSportsClub(SportsClub sportsClub) { this.sportsClub = sportsClub; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public static class Builder {
        private Long id;
        private String name;
        private String position;
        private int goals;
        private int assists;
        private int pace;
        private SportsClub sportsClub;

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder position(String position) {
            this.position = position;
            return this;
        }

        public Builder goals(int goals) {
            this.goals = goals;
            return this;
        }

        public Builder assists(int assists) {
            this.assists = assists;
            return this;
        }

        public Builder pace(int pace) {
            this.pace = pace;
            return this;
        }

        public Builder sportsClub(SportsClub sportsClub) {
            this.sportsClub = sportsClub;
            return this;
        }

        public Player build() {
            return new Player(this);
        }
    }
}