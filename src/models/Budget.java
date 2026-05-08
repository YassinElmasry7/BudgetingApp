package models;

/**
 * Represents a monthly budget for a specific spending category.
 * Tracks user's spending limits and actual spending.
 *
 * @author Your Name
 * @version 1.0
 */
public class Budget {
    private int id;
    private int userId;
    private String category;
    private double amount;
    private int month;
    private int year;
    private double spent;

    /**
     * Constructs a new Budget object.
     *
     * @param id       Unique budget ID
     * @param userId   ID of user who owns this budget
     * @param category Category for this budget (e.g., Food, Transport)
     * @param amount   Budget limit amount
     * @param month    Month of budget (1-12)
     * @param year     Year of budget
     * @param spent    Amount already spent in this category
     */
    public Budget(int id, int userId, String category, double amount, int month, int year, double spent) {
        this.id = id;
        this.userId = userId;
        this.category = category;
        this.amount = amount;
        this.month = month;
        this.year = year;
        this.spent = spent;
    }

    /**
     * Returns the budget ID.
     *
     * @return Budget ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the user ID who owns this budget.
     *
     * @return User ID
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Returns the category name for this budget.
     *
     * @return Category name
     */
    public String getCategory() {
        return category;
    }

    /**
     * Returns the budget limit amount.
     *
     * @return Budget amount
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Returns the month of this budget.
     *
     * @return Month number (1-12)
     */
    public int getMonth() {
        return month;
    }

    /**
     * Returns the year of this budget.
     *
     * @return Year
     */
    public int getYear() {
        return year;
    }

    /**
     * Returns the amount already spent.
     *
     * @return Spent amount
     */
    public double getSpent() {
        return spent;
    }

    /**
     * Updates the spent amount.
     *
     * @param spent New spent amount
     */
    public void setSpent(double spent) {
        this.spent = spent;
    }

    /**
     * Calculates the remaining budget amount.
     *
     * @return Remaining amount (amount - spent)
     */
    public double getRemaining() {
        return amount - spent;
    }

    /**
     * Calculates the percentage of budget used.
     *
     * @return Percentage (spent / amount * 100)
     */
    public double getPercentage() {
        return (spent / amount) * 100;
    }
}