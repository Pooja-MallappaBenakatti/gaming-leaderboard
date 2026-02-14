package com.example.demo.controller;

import com.example.demo.entity.Leaderboard;
import com.example.demo.service.LeaderboardService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaderboard")
public class LeaderboardController {

    private final LeaderboardService leaderboardService;

    public LeaderboardController(LeaderboardService leaderboardService) {
        this.leaderboardService = leaderboardService;
    }

    // 🔥 Update leaderboard
    @PostMapping("/update")
    public Leaderboard update(@RequestParam Long userId,
                              @RequestParam int score) {
        return leaderboardService.updateLeaderboard(userId, score);
    }

    // 🔥 Get leaderboard
    @GetMapping
    public List<Leaderboard> getLeaderboard() {
        return leaderboardService.getLeaderboard();
    }
}
