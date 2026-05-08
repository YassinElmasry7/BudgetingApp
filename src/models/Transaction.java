package models;

/**
 * Represents a financial transaction (Income or Expense).
 * Stores transaction details including amount, category, and date.
 *
 * @author Your Name
 * @version 1.0
 */
public class Transaction {
    private int id;
    private int userId;
    private String type;
    private double amount;
    private String category;
    private String description;
    private String date;

    /**
     * Constructs a new Transaction object.
     *
     * @param id          Unique transaction ID
     * @param userId      ID of user who owns this transaction
     * @param type        "Income" or "Expense"
     * @param amount      Transaction amount (must be positive)
     * @param category    Category like Food, Transport, Salary
     * @param description Optional note about the transaction
     * @param date        Date of transaction (YYYY-MM-DD format)
     */
    public Transaction(int id, int userId, String type, double amount, String category, String description, String date) {
        this.id = id;
        this.userId = userId;
        this.type = type;
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }

    /**
     * Returns the transaction ID.
     *
     * @return Transaction ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the ID of the user who owns this transaction.
     *
     * @return User ID
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Returns the transaction type (Income or Expense).
     *
     * @return "Income" or "Expense"
     */
    public String getType() {
        return type;
    }

    /**
     * Returns the transaction amount.
     *
     * @return Amount as double
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the transaction category.
     *
     * @return Category name
     */
    public String getCategory() {
        return category;
    }

    /**
     * Returns the transaction description.
     *
     * @return Description text (may be empty)
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the transaction date.
     *
     * @return Date in YYYY-MM-DD format
     */
    public String getDate() {
        return date;
    }
}