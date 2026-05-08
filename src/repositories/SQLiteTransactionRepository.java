package repositories;

import models.Transaction;
import utils.DatabaseHelper;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * SQLite implementation of TransactionRepository interface.
 * Handles database operations for Transaction entities using SQLite.
 *
 * @author Your Name
 * @version 1.0
 */
public class SQLiteTransactionRepository implements TransactionRepository {

    /**
     * Saves a transaction to SQLite database.
     *
     * @param transaction Transaction to save
     * @return Saved transaction with generated ID
     */
    @Override
    public Transaction save(Transaction transaction) {
        String sql = "INSERT INTO transactions(user_id, type, amount, category, description, date) VALUES(?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, transaction.getUserId());
            pstmt.setString(2, transaction.getType());
            pstmt.setDouble(3, transaction.getAmount());
            pstmt.setString(4, transaction.getCategory());
            pstmt.setString(5, transaction.getDescription());
            pstmt.setString(6, transaction.getDate());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) {
                return new Transaction(rs.getInt(1), transaction.getUserId(), transaction.getType(),
                        transaction.getAmount(), transaction.getCategory(), transaction.getDescription(), transaction.getDate());
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Retrieves all transactions for a user.
     *
     * @param userId User ID
     * @return List of transactions ordered by date descending
     */
    @Override
    public List<Transaction> findByUserId(int userId) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE user_id = ? ORDER BY date DESC";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("type"),
                        rs.getDouble("amount"), rs.getString("category"),
                        rs.getString("description"), rs.getString("date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Retrieves transactions for a user within date range.
     *
     * @param userId    User ID
     * @param startDate Start date
     * @param endDate   End date
     * @return List of transactions in range
     */
    @Override
    public List<Transaction> findByUserIdAndDateRange(int userId, String startDate, String endDate) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE user_id = ? AND date BETWEEN ? AND ? ORDER BY date DESC";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, startDate);
            pstmt.setString(3, endDate);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("type"),
                        rs.getDouble("amount"), rs.getString("category"),
                        rs.getString("description"), rs.getString("date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Retrieves transactions for a user by category.
     *
     * @param userId   User ID
     * @param category Category name
     * @return List of transactions in category
     */
    @Override
    public List<Transaction> findByUserIdAndCategory(int userId, String category) {
        List<Transaction> transactions = new ArrayList<>();
        String sql = "SELECT * FROM transactions WHERE user_id = ? AND category = ? ORDER BY date DESC";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, category);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                transactions.add(new Transaction(
                        rs.getInt("id"), rs.getInt("user_id"), rs.getString("type"),
                        rs.getDouble("amount"), rs.getString("category"),
                        rs.getString("description"), rs.getString("date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }

    /**
     * Calculates total amount for a transaction type.
     *
     * @param userId User ID
     * @param type   "Income" or "Expense"
     * @return Total amount (0 if none)
     */
    @Override
    public double getTotalByType(int userId, String type) {
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM transactions WHERE user_id = ? AND type = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, type);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Calculates total amount for a type and category.
     *
     * @param userId   User ID
     * @param type     "Income" or "Expense"
     * @param category Category name
     * @return Total amount (0 if none)
     */
    @Override
    public double getTotalByTypeAndCategory(int userId, String type, String category) {
        String sql = "SELECT COALESCE(SUM(amount), 0) as total FROM transactions WHERE user_id = ? AND type = ? AND category = ?";
        try (PreparedStatement pstmt = DatabaseHelper.getConnection().prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setString(2, type);
            pstmt.setString(3, category);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}