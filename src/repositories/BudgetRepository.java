package repositories;

import models.Budget;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Budget data access operations.
 * Defines methods for managing monthly budget limits.
 *
 * @author Your Name
 * @version 1.0
 */
public interface BudgetRepository {

    /**
     * Saves a new budget to the database.
     *
     * @param budget Budget object to save
     * @return Saved budget with generated ID
     */
    Budget save(Budget budget);

    /**
     * Finds a budget by user, category, and month/year.
     *
     * @param userId   User ID
     * @param category Category name
     * @param month    Month (1-12)
     * @param year     Year
     * @return Optional containing Budget if found
     */
    Optional<Budget> findByUserCategoryAndMonth(int userId, String category, int month, int year);

    /**
     * Retrieves all budgets for a user.
     *
     * @param userId User ID
     * @return List of budgets
     */
    List<Budget> findByUserId(int userId);

    /**
     * Retrieves budgets for a user in a specific month/year.
     *
     * @param userId User ID
     * @param month  Month (1-12)
     * @param year   Year
     * @return List of budgets for that month
     */
    List<Budget> findByUserIdAndMonth(int userId, int month, int year);

    /**
     * Updates the spent amount for a budget.
     *
     * @param budgetId Budget ID
     * @param spent    New spent amount
     */
    void updateSpent(int budgetId, double spent);
}