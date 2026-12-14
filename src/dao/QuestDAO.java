package dao;

import java.sql.*;
import config.DBConnection;
import java.util.ArrayList;
import model.Quest;

public class QuestDAO {
    public ArrayList<Quest> getAllQuests() throws SQLException {
        ArrayList<Quest> quests = new ArrayList<>();
        String sql = "SELECT quest_id, name, description, xp FROM quests WHERE active=1 ORDER BY quest_id";
        try (Connection con = DBConnection.getConnection(); Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) quests.add(new Quest(rs.getInt("quest_id"), rs.getString("name"),
                    rs.getString("description"), rs.getInt("xp")));
        }
        return quests;
    }

    public Quest getQuest(int id) throws SQLException {
        String sql = "SELECT quest_id, name, description, xp FROM quests WHERE quest_id=? AND active=1";
        try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Quest(rs.getInt("quest_id"), rs.getString("name"),
                        rs.getString("description"), rs.getInt("xp"));
            }
        }
        return null;
    }
}
