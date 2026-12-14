package dao;

import java.sql.*;
import config.DBConnection;
import java.util.ArrayList;
import model.Reward;

public class RewardDAO {
    public ArrayList<Reward> getAllRewards() throws SQLException {
        ArrayList<Reward> rewards = new ArrayList<>();
        String sql = "SELECT reward_id, name, xp_cost FROM rewards WHERE active=1 ORDER BY reward_id";
        try (Connection con = DBConnection.getConnection(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) rewards.add(new Reward(rs.getInt("reward_id"), rs.getString("name"), rs.getInt("xp_cost")));
        }
        return rewards;
    }

    public Reward getReward(int id) throws SQLException {
        String sql = "SELECT reward_id, name, xp_cost FROM rewards WHERE reward_id=? AND active=1";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Reward(rs.getInt("reward_id"), rs.getString("name"), rs.getInt("xp_cost"));
            }
        }
        return null;
    }
}
