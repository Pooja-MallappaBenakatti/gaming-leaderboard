package com.example.demo.repository;

import com.example.demo.entity.Leaderboard;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {

    // Find leaderboard entry by userId
    Optional<Leaderboard> findByUserId(Long userId);

    // Get leaderboard sorted by highest score
    List<Leaderboard> findAllByOrderByTotalScoreDesc();
}
