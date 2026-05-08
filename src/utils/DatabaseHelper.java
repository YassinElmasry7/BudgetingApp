package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Utility class for managing SQLite database connection and initialization.
 * Handles database creation and table setup for the budgeting system.
 *
 * @author Your Name
 * @version 1.0
 */
public class DatabaseHelper {
    private static final String DB_URL = "jdbc:sqlite:budgeting.db";
    private static Connection connection = null;

    /**
     * Returns a connection to the SQLite database.
     * Creates a new connection if none exists or if existing connection is closed.
     *
     * @return Connection object for database operations
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(DB_URL);
        }
        return connection;
    }

    /**
     * Initializes the database by creating all required tables.
     * Tables created: users, transactions, budgets, goals.
     * If tables already exist, no action is taken.
     */
    public static void initializeDatabase() {
        String userTable = """
                    CREATE TABLE IF NOT EXISTS users (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        name TEXT NOT NULL,
                        email TEXT UNIQUE NOT NULL,
                        password TEXT NOT NULL
                    )
                """;

        String transactionTable = """
                    CREATE TABLE IF NOT EXISTS transactions (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        user_id INTEGER NOT NULL,
                        type TEXT NOT NULL,
                        amount REAL NOT NULL,
                        category TEXT NOT NULL,
                        description TEXT,
                        date TEXT NOT NULL,
                        FOREIGN KEY (user_id) REFERENCES users(id)
                    )
                """;

        String budgetTable = """
                    CREATE TABLE IF NOT EXISTS budgets (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        user_id INTEGER NOT NULL,
                        category TEXT NOT NULL,
                        amount REAL NOT NULL,
                        month INTEGER NOT NULL,
                        year INTEGER NOT NULL,
                        spent REAL DEFAULT 0,
                        FOREIGN KEY (user_id) REFERENCES users(id)
                    )
                """;

        String goalTable = """
                    CREATE TABLE IF NOT EXISTS goals (
                        id INTEGER PRIMARY KEY AUTOINCREMENT,
                        user_id INTEGER NOT NULL,
                        name TEXT NOT NULL,
                        target_amount REAL NOT NULL,
                        current_amount REAL DEFAULT 0,
                        deadline TEXT NOT NULL,
                        FOREIGN KEY (user_id) REFERENCES users(id)
                    )
                """;

        try (Statement stmt = getConnection().createStatement()) {
            stmt.execute(userTable);
            stmt.execute(transactionTable);
            stmt.execute(budgetTable);
            stmt.execute(goalTable);
            System.out.println("Database initialized successfully.");
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }
}