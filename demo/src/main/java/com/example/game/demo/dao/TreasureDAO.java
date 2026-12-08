package com.example.game.demo.dao;
import java.util.Map;
import com.example.game.demo.model.Treasure;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class TreasureDAO {

    private final DataSource dataSource;

    public TreasureDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public List<Treasure> getAllTreasures() throws SQLException {

        List<Treasure> treasures = new ArrayList<>();

        String sql = "SELECT * FROM treasures ORDER BY id";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Long collectedBy = rs.getObject("collected_by", Long.class);

                Treasure treasure = new Treasure(
                    rs.getLong("id"),
                    rs.getString("name"),
                    rs.getInt("x"),
                    rs.getInt("y"),
                    rs.getInt("points"),
                    rs.getBoolean("collected"),
                    collectedBy
                );

                treasures.add(treasure);
            }
        }

        return treasures;
    }
    public Map<String, Object> collectTreasure(
        Long treasureId, Long playerId) throws SQLException {

    try (Connection con = dataSource.getConnection()) {

        con.setAutoCommit(false);

        try {
           
            String treasureSql =
                "SELECT points, collected FROM treasures " +
                "WHERE id = ? FOR UPDATE";

            int points;

            try (PreparedStatement ps =
                    con.prepareStatement(treasureSql)) {

                ps.setLong(1, treasureId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        con.rollback();
                        return Map.of(
                            "success", false,
                            "message", "Treasure not found"
                        );
                    }

                    if (rs.getBoolean("collected")) {
                        con.rollback();
                        return Map.of(
                            "success", false,
                            "message", "Treasure already collected"
                        );
                    }

                    points = rs.getInt("points");
                }
            }

           
            String scoreSql =
                "UPDATE players SET score = score + ? " +
                "WHERE id = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(scoreSql)) {

                ps.setInt(1, points);
                ps.setLong(2, playerId);

                if (ps.executeUpdate() == 0) {
                    con.rollback();
                    return Map.of(
                        "success", false,
                        "message", "Player not found"
                    );
                }
            }

           
            String updateSql =
                "UPDATE treasures SET collected = TRUE, " +
                "collected_by = ? WHERE id = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(updateSql)) {

                ps.setLong(1, playerId);
                ps.setLong(2, treasureId);
                ps.executeUpdate();
            }

            int totalScore = 0;

            String getScoreSql =
                "SELECT score FROM players WHERE id = ?";

            try (PreparedStatement ps =
                    con.prepareStatement(getScoreSql)) {

                ps.setLong(1, playerId);

                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) {
                        totalScore = rs.getInt("score");
                    }
                }
            }

            con.commit();

            return Map.of(
                "success", true,
                "message", "Treasure collected successfully!",
                "playerId", playerId,
                "treasureId", treasureId,
                "pointsEarned", points,
                "totalScore", totalScore
            );

        } catch (SQLException | RuntimeException e) {
            con.rollback();
            throw e;
        }
    }
}
public void resetGame() throws SQLException {

    try (Connection con = dataSource.getConnection()) {

        con.setAutoCommit(false);

        try {
            String resetPlayers =
                "UPDATE players SET score = 0";

            String resetTreasures =
                "UPDATE treasures SET collected = FALSE, collected_by = NULL";

            try (PreparedStatement ps =
                    con.prepareStatement(resetPlayers)) {
                ps.executeUpdate();
            }

            try (PreparedStatement ps =
                    con.prepareStatement(resetTreasures)) {
                ps.executeUpdate();
            }

            con.commit();

        } catch (SQLException e) {
            con.rollback();
            throw e;
        }
    }
}
}
