package com.example.footballmanager.service;

import com.example.footballmanager.model.SportsClub;
import com.example.footballmanager.repository.SportsClubRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SportsClubService {

    @Autowired
    private SportsClubRepository repository;

    // @ clubs
    public List<SportsClub> findAll() {
        return repository.findAll();
    }

    // сейв ор обновить
    public void save(SportsClub club) {
        repository.save(club);
    }

    // файнд бай айди
    public SportsClub findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // дел клуб
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}