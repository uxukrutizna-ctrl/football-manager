package com.example.footballmanager.service;

import com.example.footballmanager.model.Player;

import java.util.List;

public interface ReportFactory {
    String generateReport(List<Player> players);
}