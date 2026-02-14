package com.example.demo.service;

import com.example.demo.entity.Leaderboard;
import com.example.demo.repository.LeaderboardRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LeaderboardService {

    private final LeaderboardRepository leaderboardRepository;

    public LeaderboardService(LeaderboardRepository leaderboardRepository) {
        this.leaderboardRepository = leaderboardRepository;
    }

    // Update or create leaderboard entry
    public Leaderboard updateLeaderboard(Long userId, int score) {

        Leaderboard leaderboard = leaderboardRepository.findByUserId(userId)
                .orElseGet(() -> {
                    Leaderboard newBoard = new Leaderboard();
                    newBoard.setUserId(userId);
                    newBoard.setTotalScore(0);  // initialize properly
                    return newBoard;
                });

        leaderboard.setTotalScore(leaderboard.getTotalScore() + score);

        return leaderboardRepository.save(leaderboard);
    }

    // Get leaderboard sorted by total score (descending)
    public List<Leaderboard> getLeaderboard() {
        return leaderboardRepository.findAllByOrderByTotalScoreDesc();
    }
}
