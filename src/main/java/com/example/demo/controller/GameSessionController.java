package com.example.demo.controller;

import com.example.demo.entity.GameSession;
import com.example.demo.service.GameSessionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/sessions")
public class GameSessionController {

    private final GameSessionService gameSessionService;

    public GameSessionController(GameSessionService gameSessionService) {
        this.gameSessionService = gameSessionService;
    }

    @PostMapping("/start")
    public GameSession startSession(@RequestParam Long userId,
                                    @RequestParam String gameMode) {
        return gameSessionService.startSession(userId, gameMode);
    }

    @GetMapping("/user/{userId}")
    public List<GameSession> getUserSessions(@PathVariable Long userId) {
        return gameSessionService.getUserSessions(userId);
    }

    // ✅ Added Update Score API
    @PostMapping("/update")
    public GameSession updateScore(@RequestParam Long sessionId,
                                   @RequestParam int score) {
        return gameSessionService.updateScore(sessionId, score);
    }
}

