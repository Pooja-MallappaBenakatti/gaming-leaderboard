package com.example.demo.service;

import com.example.demo.entity.GameSession;
import com.example.demo.repository.GameSessionRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class GameSessionService {

    private final GameSessionRepository gameSessionRepository;

    public GameSessionService(GameSessionRepository gameSessionRepository) {
        this.gameSessionRepository = gameSessionRepository;
    }

    public GameSession startSession(Long userId, String gameMode) {
        GameSession session = new GameSession();
        session.setUserId(userId);
        session.setScore(0);
        session.setGameMode(gameMode);
        session.setTimestamp(LocalDateTime.now());
        return gameSessionRepository.save(session);
    }

    public GameSession updateScore(Long sessionId, int score) {
        GameSession session = gameSessionRepository.findById(sessionId)
                .orElseThrow(() -> new RuntimeException("Session not found"));

        session.setScore(score);
        return gameSessionRepository.save(session);
    }

    public List<GameSession> getUserSessions(Long userId) {
        return gameSessionRepository.findByUserId(userId);
    }
}
