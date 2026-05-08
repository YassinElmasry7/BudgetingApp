package repositories;

import models.Budget;
import utils.DatabaseHelper;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * SQLite implementation of BudgetRepository interface.
 * Handles database operations for Budget entities using SQLite.
 *
 * @author Your Name
 * @version 1.0
 */
public class SQLiteBudgetRepository implements BudgetRepository {

    /**
     * Saves a new budget to SQLite database.
     *
     * @param budget Budget to save
     * @return Saved budget with generated ID
     */
    @Override
    public Budget save(Budget budget) {
        String sql = "INSERT INTO budgets(user_id, category, amount, month, year, spent) VALUES(?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, budget.getUserId());
            pstmt.setString(2, budget.getCategory());
            pstmt.setDouble(3, budget.getAmount());
            pstmt.setInt(4, budget.getMonth());
            pstmt.setInt(5, budget.getYear());
            pstmt.setDouble(6, budget.getSpent());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return new Budget(rs.getInt(1), budget.getUserId(), budget.getCategory(),
                        budget.getAmount(), budget.getMonth(), budget.getYear(), budget.getSpent());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Finds budget by user, category, and month/year.
     *
     * @param userId   User ID
     * @param category Category name
     * @param month    Month
     * @param year     Year
     * @return Optional containing Budget if found
     */
    @Override
    public Optional<Budget> findByUserCategoryAndMonth(int userId, String category, int month, int year) {
        String sql = "SELECT * FROM budgets WHERE user_id = ? AND category = ? AND month = ? AND year = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, category);
            pstmt.setInt(3, month);
            pstmt.setInt(4, year);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return Optional.of(new Budget(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("category"),
                        rs.getDouble("amount"), rs.getInt("month"), rs.getInt("year"), rs.getDouble("spent")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return Optional.empty();
    }

    /**
     * Retrieves all budgets for a user.
     *
     * @param userId User ID
     * @return List of all budgets for user
     */
    @Override
    public List<Budget> findByUserId(int userId) {
        List<Budget> budgets = new ArrayList<>();
        String sql = "SELECT * FROM budgets WHERE user_id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                budgets.add(new Budget(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("category"),
                        rs.getDouble("amount"), rs.getInt("month"), rs.getInt("year"), rs.getDouble("spent")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return budgets;
    }

    /**
     * Retrieves budgets for a specific month/year.
     *
     * @param userId User ID
     * @param month  Month
     * @param year   Year
     * @return List of budgets for that month
     */
    @Override
    public List<Budget> findByUserIdAndMonth(int userId, int month, int year) {
        List<Budget> budgets = new ArrayList<>();
        String sql = "SELECT * FROM budgets WHERE user_id = ? AND month = ? AND year = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, month);
            pstmt.setInt(3, year);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                budgets.add(new Budget(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("category"),
                        rs.getDouble("amount"), rs.getInt("month"), rs.getInt("year"), rs.getDouble("spent")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return budgets;
    }

    /**
     * Updates spent amount for a budget.
     *
     * @param budgetId Budget ID
     * @param spent    New spent amount
     */
    @Override
    public void updateSpent(int budgetId, double spent) {
        String sql = "UPDATE budgets SET spent = ? WHERE id = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, spent);
            pstmt.setInt(2, budgetId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}