package com.example.footballmanager.service;

import com.example.footballmanager.model.Player;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class SquadAnalysisService {

    private final ReportFactory reportFactory;

    @Autowired
    public SquadAnalysisService(ReportFactory reportFactory) {
        this.reportFactory = reportFactory;
    }

    public String generatePlayerStatsReport(List<Player> players) {
        return reportFactory.generateReport(players);
    }

    public Optional<Player> getBestPlayerOfTheSeason(List<Player> players) {
        return players.stream()
                .max(Comparator.comparingInt(p -> p.getGoals() + p.getAssists()));
    }
}