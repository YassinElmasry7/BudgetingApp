package repositories;

import models.User;

import java.util.Optional;

/**
 * Repository interface for User data access operations.
 * Defines standard CRUD operations for User entities.
 *
 * @author Your Name
 * @version 1.0
 */
public interface UserRepository {

    /**
     * Saves a new user to the database.
     *
     * @param user User object to save
     * @return Saved user with generated ID, or null if save failed
     */
    User save(User user);

    /**
     * Finds a user by their email address.
     *
     * @param email Email address to search for
     * @return Optional containing User if found, empty otherwise
     */
    Optional<User> findByEmail(String email);

    /**
     * Finds a user by their ID.
     *
     * @param id User ID to search for
     * @return Optional containing User if found, empty otherwise
     */
    Optional<User> findById(int id);

    /**
     * Checks if an email address already exists in the database.
     *
     * @param email Email address to check
     * @return true if email exists, false otherwise
     */
    boolean emailExists(String email);
}