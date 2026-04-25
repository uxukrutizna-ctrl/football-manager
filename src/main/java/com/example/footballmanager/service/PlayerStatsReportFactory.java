package com.example.footballmanager.service;

import com.example.footballmanager.model.Player;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PlayerStatsReportFactory implements ReportFactory {
    @Override
    public String generateReport(List<Player> players) {
        StringBuilder report = new StringBuilder("Player Statistics Report:\n");
        for (Player player : players) {
            report.append(String.format("  - %s (Position: %s, Goals: %d, Assists: %d, Pace: %d)\n",
                    player.getName(), player.getPosition(), player.getGoals(), player.getAssists(), player.getPace()));
        }
        return report.toString();
    }
}