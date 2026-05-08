package services;

import models.User;
import repositories.SQLiteUserRepository;
import repositories.UserRepository;

import java.util.Optional;

/**
 * Authentication service for user sign-up and login.
 * Handles user registration and authentication logic.
 *
 * @author Your Name
 * @version 1.0
 */
public class AuthService {
    private UserRepository userRepository;

    /**
     * Constructor initializes the UserRepository with SQLite implementation.
     */
    public AuthService() {
        this.userRepository = new SQLiteUserRepository();
    }

    /**
     * Registers a new user in the system.
     *
     * @param name     User's full name (cannot be empty)
     * @param email    User's email address (must be unique)
     * @param password User's password (minimum 6 characters)
     * @return User object if registration successful, null otherwise
     */
    public User signUp(String name, String email, String password) {
        if (userRepository.emailExists(email)) {
            System.out.println("❌ Email already exists!");
            return null;
        }

        if (password.length() < 6) {
            System.out.println("❌ Password must be at least 6 characters");
            return null;
        }

        User user = new User(0, name, email, password);
        return userRepository.save(user);
    }

    /**
     * Authenticates a user and logs them into the system.
     *
     * @param email    User's registered email address
     * @param password User's password
     * @return User object if credentials are valid, null otherwise
     */
    public User login(String email, String password) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(password)) {
            System.out.println("✅ Login successful! Welcome " + userOpt.get().getName());
            return userOpt.get();
        }
        System.out.println("❌ Invalid email or password");
        return null;
    }
}