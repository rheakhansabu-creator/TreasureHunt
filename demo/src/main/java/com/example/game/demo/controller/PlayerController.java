package com.example.game.demo.controller;

import com.example.game.demo.dao.PlayerDAO;
import com.example.game.demo.model.Player;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.sql.SQLException;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.sql.SQLException;
import java.util.Map;


@RestController
@RequestMapping("/api/players")
public class PlayerController {

    private final PlayerDAO playerDAO;

    public PlayerController(PlayerDAO playerDAO) {
        this.playerDAO = playerDAO;
    }

    @PostMapping
    public ResponseEntity<?> registerPlayer(
            @RequestBody Player player) {

        try {
            if (player.getName() == null ||
                player.getName().trim().isEmpty()) {

                return ResponseEntity.badRequest()
                        .body("Player name cannot be empty");
            }

            player.setScore(0);

            playerDAO.addPlayer(player);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(player);

        } catch (SQLException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Database error while registering player");
        }
    }
    @GetMapping("/leaderboard")
public ResponseEntity<?> getLeaderboard() {

    try {
        return ResponseEntity.ok(
            playerDAO.getLeaderboard()
        );

    } catch (SQLException e) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Error retrieving leaderboard");
    }
}

@GetMapping("/{playerId}/score")
public ResponseEntity<?> getPlayerScore(@PathVariable Long playerId) {

    try {
        Integer score = playerDAO.getPlayerScore(playerId);

        if (score == null) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                    "success", false,
                    "message", "Player not found"
                ));
        }

        return ResponseEntity.ok(
            Map.of(
                "playerId", playerId,
                "score", score
            )
        );

    } catch (SQLException e) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(Map.of(
                "success", false,
                "message", "Database error"
            ));
    }
}

}
