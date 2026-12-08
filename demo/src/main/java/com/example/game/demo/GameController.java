package com.example.game.demo;

import com.example.game.demo.dao.TreasureDAO;
import com.example.game.demo.model.Treasure;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Map;

import java.sql.SQLException;
import java.util.List;
import com.example.game.demo.dao.PlayerDAO;

@RestController
public class GameController {

    private final TreasureDAO treasureDAO;
private final PlayerDAO playerDAO;

public GameController(TreasureDAO treasureDAO, PlayerDAO playerDAO) {
    this.treasureDAO = treasureDAO;
    this.playerDAO = playerDAO;
}

    @GetMapping("/")
    public String home() {
        return "Welcome to the Treasure Hunt Game!";
    }

    @GetMapping("/api/game/status")
    public String status() {
        return "Treasure Hunt Server is running!";
    }

    @GetMapping("/api/game/map")
    public ResponseEntity<?> getMap() {

        try {
            List<Treasure> treasures = treasureDAO.getAllTreasures();

            return ResponseEntity.ok(treasures);

        } catch (SQLException e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error retrieving treasures from database");
        }
    }
    @PostMapping("/api/game/collect/{treasureId}")
public ResponseEntity<?> collectTreasure(
        @PathVariable Long treasureId,
        @RequestParam Long playerId) {

    try {
        Map<String, Object> result =
            treasureDAO.collectTreasure(treasureId, playerId);

        if (Boolean.TRUE.equals(result.get("success"))) {
            return ResponseEntity.ok(result);
        }

        String message = (String) result.get("message");

        if ("Player not found".equals(message) ||
            "Treasure not found".equals(message)) {
            return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(result);
        }

        return ResponseEntity
            .status(HttpStatus.CONFLICT)
            .body(result);

    } catch (SQLException e) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body("Database error while collecting treasure");
    }
}
@PostMapping("/api/game/start")
public ResponseEntity<?> startGame() {

    return ResponseEntity.ok(
        Map.of(
            "success", true,
            "message", "Treasure Hunt game started!",
            "status", "RUNNING"
        )
    );
}
@PostMapping("/api/game/reset")
public ResponseEntity<?> resetGame() {

    try {
        treasureDAO.resetGame();

        return ResponseEntity.ok(
            Map.of(
                "success", true,
                "message", "Game reset successfully!"
            )
        );

    } catch (SQLException e) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(
                Map.of(
                    "success", false,
                    "message", "Error resetting game"
                )
            );
    }
}

@GetMapping("/api/leaderboard")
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

}