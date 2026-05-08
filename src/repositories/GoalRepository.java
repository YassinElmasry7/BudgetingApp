package repositories;

import models.Goal;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface for Goal data access operations.
 * Defines methods for managing financial savings goals.
 *
 * @author Your Name
 * @version 1.0
 */
public interface GoalRepository {

    /**
     * Saves a new goal to the database.
     *
     * @param goal Goal object to save
     * @return Saved goal with generated ID
     */
    Goal save(Goal goal);

    /**
     * Retrieves all goals for a user.
     *
     * @param userId User ID
     * @return List of goals (empty if none)
     */
    List<Goal> findByUserId(int userId);

    /**
     * Finds a goal by its ID.
     *
     * @param id Goal ID
     * @return Optional containing Goal if found
     */
    Optional<Goal> findById(int id);

    /**
     * Updates the current saved amount for a goal.
     *
     * @param id     Goal ID
     * @param amount New current amount
     */
    void updateCurrentAmount(int id, double amount);
}