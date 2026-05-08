package services;

import models.Budget;
import repositories.BudgetRepository;
import repositories.SQLiteBudgetRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Service for managing monthly budgets.
 * Handles creating budgets and displaying budget status.
 *
 * @author Your Name
 * @version 1.0
 */
public class BudgetService {
    private BudgetRepository budgetRepository;
    private int currentUserId;

    /**
     * Constructor initializes BudgetRepository for the logged-in user.
     *
     * @param userId ID of the currently logged-in user
     */
    public BudgetService(int userId) {
        this.currentUserId = userId;
        this.budgetRepository = new SQLiteBudgetRepository();
    }

    /**
     * Creates a new monthly budget for a category.
     * Only one budget per category per month is allowed.
     *
     * @param category Category name
     * @param amount   Budget limit amount
     */
    public void createBudget(String category, double amount) {
        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();

        java.util.Optional<Budget> existing = budgetRepository.findByUserCategoryAndMonth(currentUserId, category, month, year);

        if (existing.isPresent()) {
            System.out.println("❌ Budget for " + category + " already exists this month!");
            return;
        }

        Budget budget = new Budget(0, currentUserId, category, amount, month, year, 0);
        budgetRepository.save(budget);
        System.out.println("✅ Budget created: $" + amount + " for " + category);
    }

    /**
     * Displays all budgets for the current month.
     * Shows spent amount, limit, percentage, and status.
     */
    public void showBudgets() {
        LocalDate now = LocalDate.now();
        List<Budget> budgets = budgetRepository.findByUserIdAndMonth(currentUserId, now.getMonthValue(), now.getYear());

        if (budgets.isEmpty()) {
            System.out.println("📭 No budgets for this month.");
            return;
        }

        System.out.println("\n===== MONTHLY BUDGETS =====");
        for (Budget b : budgets) {
            double percentage = b.getPercentage();
            String status;
            if (percentage >= 100) {
                status = "🔴 EXCEEDED";
            } else if (percentage >= 80) {
                status = "🟡 NEAR LIMIT";
            } else {
                status = "🟢 ON TRACK";
            }
            System.out.printf("%s: $%.2f / $%.2f (%.1f%%) %s%n",
                    b.getCategory(), b.getSpent(), b.getAmount(), percentage, status);
        }
    }
}