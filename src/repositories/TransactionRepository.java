package repositories;

import models.Transaction;

import java.util.List;

/**
 * Repository interface for Transaction data access operations.
 * Defines methods for retrieving and managing financial transactions.
 *
 * @author Your Name
 * @version 1.0
 */
public interface TransactionRepository {

    /**
     * Saves a new transaction to the database.
     *
     * @param transaction Transaction object to save
     * @return Saved transaction with generated ID
     */
    Transaction save(Transaction transaction);

    /**
     * Retrieves all transactions for a specific user.
     *
     * @param userId User ID to get transactions for
     * @return List of transactions (empty if none)
     */
    List<Transaction> findByUserId(int userId);

    /**
     * Retrieves transactions for a user within a date range.
     *
     * @param userId    User ID
     * @param startDate Start date (YYYY-MM-DD)
     * @param endDate   End date (YYYY-MM-DD)
     * @return List of transactions in date range
     */
    List<Transaction> findByUserIdAndDateRange(int userId, String startDate, String endDate);

    /**
     * Retrieves transactions for a user by category.
     *
     * @param userId   User ID
     * @param category Category name
     * @return List of transactions in category
     */
    List<Transaction> findByUserIdAndCategory(int userId, String category);

    /**
     * Calculates total amount for a specific transaction type.
     *
     * @param userId User ID
     * @param type   "Income" or "Expense"
     * @return Total amount as double
     */
    double getTotalByType(int userId, String type);

    /**
     * Calculates total amount for a specific type and category.
     *
     * @param userId   User ID
     * @param type     "Income" or "Expense"
     * @param category Category name
     * @return Total amount as double
     */
    double getTotalByTypeAndCategory(int userId, String type, String category);
}