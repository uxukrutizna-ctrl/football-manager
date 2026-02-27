package com.example.footballmanager.controller;

import com.example.footballmanager.model.SportsClub;
import com.example.footballmanager.service.SportsClubService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController

@RequestMapping("/api/clubs")
public class SportsClubRestController {

    @Autowired
    private SportsClubService service;


    @GetMapping
    public List<SportsClub> getAllClubs() {
        return service.findAll();
    }


    @GetMapping("/{id}")
    public SportsClub getClubById(@PathVariable Long id) {
        return service.findById(id);
    }
}