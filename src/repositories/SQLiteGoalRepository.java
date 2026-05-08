package repositories;

import models.Goal;
import utils.DatabaseHelper;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * SQLite implementation of GoalRepository interface.
 * Handles database operations for Goal entities using SQLite.
 *
 * @author Your Name
 * @version 1.0
 */
public class SQLiteGoalRepository implements GoalRepository {

    /**
     * Saves a new goal to SQLite database.
     *
     * @param goal Goal to save
     * @return Saved goal with generated ID
     */
    @Override
    public Goal save(Goal goal) {
        String sql = "INSERT INTO goals(user_id, name, target_amount, current_amount, deadline) VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, goal.getUserId());
            pstmt.setString(2, goal.getName());
            pstmt.setDouble(3, goal.getTargetAmount());
            pstmt.setDouble(4, goal.getCurrentAmount());
            pstmt.setString(5, goal.getDeadline().toString());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return new Goal(rs.getInt(1), goal.getUserId(), goal.getName(),
                        goal.getTargetAmount(), goal.getCurrentAmount(), goal.getDeadline());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all goals for a user.
     *
     * @param userId User ID
     * @return List of goals
     */
    @Override
    public List<Goal> findByUserId(int userId) {
        List<Goal> goals = new ArrayList<>();
        String sql = "SELECT * FROM goals WHERE user_id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                goals.add(new Goal(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("name"),
                        rs.getDouble("target_amount"), rs.getDouble("current_amount"),
                        LocalDate.parse(rs.getString("deadline"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return goals;
    }

    /**
     * Finds a goal by ID.
     *
     * @param id Goal ID
     * @return Optional containing Goal if found
     */
    @Override
    public Optional<Goal> findById(int id) {
        String sql = "SELECT * FROM goals WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Goal(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("name"),
                        rs.getDouble("target_amount"), rs.getDouble("current_amount"),
                        LocalDate.parse(rs.getString("deadline"))
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    /**
     * Updates current saved amount for a goal.
     *
     * @param id     Goal ID
     * @param amount New current amount
     */
    @Override
    public void updateCurrentAmount(int id, double amount) {
        String sql = "UPDATE goals SET current_amount = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setInt(2, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}