package service;

import java.sql.*;
import config.DBConnection;
import dao.*;
import model.*;

public class UQuestService {
    private StudentDAO studentDAO = new StudentDAO();
    private QuestDAO questDAO = new QuestDAO();
    private RewardDAO rewardDAO = new RewardDAO();

    public void completeQuest(String rollNo, int questId) throws SQLException {
        // Fetch the current quest and XP value directly from MySQL.
        Quest quest = questDAO.getQuest(questId);
        if (quest == null) throw new SQLException("Quest not found or inactive.");

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                String checkSql = "SELECT completion_id FROM quest_completions WHERE roll_no=? AND quest_id=?";
                try (PreparedStatement check = con.prepareStatement(checkSql)) {
                    check.setString(1, rollNo);
                    check.setInt(2, questId);
                    try (ResultSet rs = check.executeQuery()) {
                        if (rs.next()) throw new SQLException("You have already completed this quest.");
                    }
                }

                try (PreparedStatement add = con.prepareStatement(
                        "INSERT INTO quest_completions(roll_no,quest_id,xp_earned) VALUES(?,?,?)")) {
                    add.setString(1, rollNo);
                    add.setInt(2, questId);
                    add.setInt(3, quest.getXp());
                    add.executeUpdate();
                }
                try (PreparedStatement update = con.prepareStatement("UPDATE students SET xp=xp+? WHERE roll_no=?")) {
                    update.setInt(1, quest.getXp());
                    update.setString(2, rollNo);
                    if (update.executeUpdate() == 0) throw new SQLException("Student not found.");
                }
                con.commit();
                System.out.println("Quest completed! You earned " + quest.getXp() + " XP.");
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }

    public void redeemReward(String rollNo, int rewardId) throws SQLException {
        // Fetch the current reward cost directly from MySQL.
        Reward reward = rewardDAO.getReward(rewardId);
        if (reward == null) throw new SQLException("Reward not found or inactive.");

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement update = con.prepareStatement(
                        "UPDATE students SET xp=xp-? WHERE roll_no=? AND xp>=?")) {
                    update.setInt(1, reward.getXp());
                    update.setString(2, rollNo);
                    update.setInt(3, reward.getXp());
                    if (update.executeUpdate() == 0) throw new SQLException("Student not found or not enough XP.");
                }
                try (PreparedStatement add = con.prepareStatement(
                        "INSERT INTO reward_redemptions(roll_no,reward_id,xp_spent) VALUES(?,?,?)")) {
                    add.setString(1, rollNo);
                    add.setInt(2, rewardId);
                    add.setInt(3, reward.getXp());
                    add.executeUpdate();
                }
                con.commit();
                System.out.println("Reward redeemed successfully: " + reward.getName());
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        }
    }
}
