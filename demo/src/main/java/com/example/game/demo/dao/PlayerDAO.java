package com.example.game.demo.dao;

import com.example.game.demo.model.Player;
import org.springframework.stereotype.Repository;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Repository
public class PlayerDAO {

    private final DataSource dataSource;

    public PlayerDAO(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public void addPlayer(Player player) throws SQLException {

        String sql = "INSERT INTO players (name, score) VALUES (?, ?)";

        try (Connection con = dataSource.getConnection();
             PreparedStatement ps = con.prepareStatement(
                 sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, player.getName());
            ps.setInt(2, player.getScore());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    player.setId(rs.getLong(1));
                }
            }
        }
    }
    public List<Player> getLeaderboard() throws SQLException {

    List<Player> players = new ArrayList<>();

    String sql =
        "SELECT * FROM players ORDER BY score DESC, id ASC";

    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {

    Player player = new Player();

    player.setId(rs.getLong("id"));
    player.setName(rs.getString("name"));
    player.setScore(rs.getInt("score"));

    players.add(player);
}
    }

    return players;
}

public Integer getPlayerScore(Long playerId) throws SQLException {

    String sql = "SELECT score FROM players WHERE id = ?";

    try (Connection con = dataSource.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {

        ps.setLong(1, playerId);

        try (ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("score");
            }
        }
    }

    return null;
}

    
}