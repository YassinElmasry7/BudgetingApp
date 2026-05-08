package models;

import java.time.LocalDate;

/**
 * Represents a financial savings goal.
 * Tracks target amount, current savings, and deadline.
 *
 * @author Your Name
 * @version 1.0
 */
public class Goal {
    private int id;
    private int userId;
    private String name;
    private double targetAmount;
    private double currentAmount;
    private LocalDate deadline;

    /**
     * Constructs a new Goal object.
     *
     * @param id            Unique goal ID
     * @param userId        ID of user who owns this goal
     * @param name          Goal name (e.g., "Vacation", "Car")
     * @param targetAmount  Target amount to save
     * @param currentAmount Amount already saved (usually 0)
     * @param deadline      Deadline date to achieve the goal
     */
    public Goal(int id, int userId, String name, double targetAmount, double currentAmount, LocalDate deadline) {
        this.id = id;
        this.userId = userId;
        this.name = name;
        this.targetAmount = targetAmount;
        this.currentAmount = currentAmount;
        this.deadline = deadline;
    }

    /**
     * Returns the goal ID.
     *
     * @return Goal ID
     */
    public int getId() {
        return id;
    }

    /**
     * Returns the user ID who owns this goal.
     *
     * @return User ID
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Returns the goal name.
     *
     * @return Goal name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the target amount for this goal.
     *
     * @return Target amount
     */
    public double getTargetAmount() {
        return targetAmount;
    }

    /**
     * Returns the current saved amount.
     *
     * @return Current amount saved
     */
    public double getCurrentAmount() {
        return currentAmount;
    }

    /**
     * Returns the deadline date.
     *
     * @return Deadline as LocalDate
     */
    public LocalDate getDeadline() {
        return deadline;
    }

    /**
     * Updates the current saved amount.
     *
     * @param amount New current amount
     */
    public void setCurrentAmount(double amount) {
        this.currentAmount = amount;
    }

    /**
     * Calculates the percentage of goal completed.
     *
     * @return Percentage (currentAmount / targetAmount * 100)
     */
    public double getPercentage() {
        return (currentAmount / targetAmount) * 100;
    }
}