package services;

import models.Goal;
import repositories.GoalRepository;
import repositories.SQLiteGoalRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Service for managing financial savings goals.
 * Handles creating goals, displaying progress, and adding savings.
 *
 * @author Your Name
 * @version 1.0
 */
public class GoalService {
    private GoalRepository goalRepository;
    private int currentUserId;

    /**
     * Constructor initializes GoalRepository for the logged-in user.
     *
     * @param userId ID of the currently logged-in user
     */
    public GoalService(int userId) {
        this.currentUserId = userId;
        this.goalRepository = new SQLiteGoalRepository();
    }

    /**
     * Creates a new financial savings goal.
     *
     * @param name         Goal name (e.g., "Vacation")
     * @param targetAmount Target amount to save
     * @param deadline     Deadline date to achieve the goal
     */
    public void createGoal(String name, double targetAmount, LocalDate deadline) {
        Goal goal = new Goal(0, currentUserId, name, targetAmount, 0, deadline);
        goalRepository.save(goal);
        System.out.println("✅ Goal created: Save $" + targetAmount + " for \"" + name + "\" by " + deadline);
    }

    /**
     * Displays all goals for the current user.
     * Shows progress, target amount, deadline, and completion status.
     */
    public void showGoals() {
        List<Goal> goals = goalRepository.findByUserId(currentUserId);
        if (goals.isEmpty()) {
            System.out.println("📭 No financial goals set.");
            return;
        }

        System.out.println("\n===== FINANCIAL GOALS =====");
        for (Goal g : goals) {
            double percentage = g.getPercentage();
            String status = percentage >= 100 ? "✅ COMPLETED!" : "🏃 IN PROGRESS";
            System.out.printf("[ID: %d] %s: $%.2f / $%.2f (%.1f%%) %s (Deadline: %s)%n",
                    g.getId(), g.getName(), g.getCurrentAmount(), g.getTargetAmount(), percentage, status, g.getDeadline());
        }
    }

    /**
     * Adds money to a specific goal.
     *
     * @param goalId ID of the goal to add to
     * @param amount Amount to add
     */
    public void addToGoal(int goalId, double amount) {
        Optional<Goal> goalOpt = goalRepository.findById(goalId);
        if (goalOpt.isPresent()) {
            Goal goal = goalOpt.get();
            double newAmount = goal.getCurrentAmount() + amount;
            goalRepository.updateCurrentAmount(goalId, newAmount);
            System.out.println("✅ Added $" + amount + " to goal \"" + goal.getName() + "\"");
        } else {
            System.out.println("❌ Goal not found");
        }
    }
}