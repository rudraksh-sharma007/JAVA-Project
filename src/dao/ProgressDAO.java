package dao;

import java.sql.*;
import config.DBConnection;

public class ProgressDAO {
    public void showCompletedQuests(String rollNo) throws SQLException {
        String sql = "SELECT q.name, qc.xp_earned, qc.completed_at FROM quest_completions qc " +
                "JOIN quests q ON qc.quest_id=q.quest_id WHERE qc.roll_no=? ORDER BY qc.completed_at";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rollNo);
            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;
                while (rs.next()) {
                    found = true;
                    System.out.println(rs.getString("name") + " - " + rs.getInt("xp_earned") + " XP");
                }
                if (!found) System.out.println("No quests completed yet.");
            }
        }
    }
}
