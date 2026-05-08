package services;

import models.Budget;
import models.Transaction;
import patterns.Subject;
import repositories.BudgetRepository;
import repositories.SQLiteBudgetRepository;
import repositories.SQLiteTransactionRepository;
import repositories.TransactionRepository;

import java.time.LocalDate;
import java.util.List;

/**
 * Service for managing financial transactions.
 * Handles adding transactions and updating budget spending.
 * Extends Subject to notify observers about budget alerts.
 *
 * @author Your Name
 * @version 1.0
 */
public class TransactionService extends Subject {
    private TransactionRepository transactionRepository;
    private BudgetRepository budgetRepository;
    private int currentUserId;

    /**
     * Constructor initializes repositories for the logged-in user.
     *
     * @param userId ID of the currently logged-in user
     */
    public TransactionService(int userId) {
        this.currentUserId = userId;
        this.transactionRepository = new SQLiteTransactionRepository();
        this.budgetRepository = new SQLiteBudgetRepository();
    }

    /**
     * Adds a new transaction (Income or Expense) to the system.
     * If the transaction is an expense, updates budget spent amount.
     *
     * @param type        "Income" or "Expense"
     * @param amount      Transaction amount
     * @param category    Transaction category
     * @param description Optional description
     */
    public void addTransaction(String type, double amount, String category, String description) {
        String date = LocalDate.now().toString();
        Transaction transaction = new Transaction(0, currentUserId, type, amount, category, description, date);
        transactionRepository.save(transaction);

        System.out.println("✅ " + type + " added: $" + amount + " (" + category + ")");

        if (type.equals("Expense")) {
            updateBudgetSpent(category, amount);
        }
    }

    /**
     * Updates the spent amount for a budget category.
     * Sends notifications when budget is near or over limit.
     *
     * @param category Budget category
     * @param amount   Expense amount to add
     */
    private void updateBudgetSpent(String category, double amount) {
        LocalDate now = LocalDate.now();
        int month = now.getMonthValue();
        int year = now.getYear();

        java.util.Optional<Budget> budgetOpt = budgetRepository.findByUserCategoryAndMonth(currentUserId, category, month, year);

        if (budgetOpt.isPresent()) {
            Budget budget = budgetOpt.get();
            double newSpent = budget.getSpent() + amount;
            budgetRepository.updateSpent(budget.getId(), newSpent);
            budget.setSpent(newSpent);

            double percentage = budget.getPercentage();
            if (percentage >= 100) {
                notifyObservers("❌ " + category + ": You EXCEEDED your budget! Spent $" + String.format("%.2f", newSpent) + " / $" + String.format("%.2f", budget.getAmount()));
            } else if (percentage >= 80) {
                notifyObservers("⚠️ " + category + ": You used " + String.format("%.1f", percentage) + "% of your $" + String.format("%.2f", budget.getAmount()) + " budget");
            }
        }
    }

    /**
     * Retrieves all transactions for the current user.
     *
     * @return List of all user transactions
     */
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findByUserId(currentUserId);
    }

    /**
     * Calculates total income for the current user.
     *
     * @return Total income amount
     */
    public double getTotalIncome() {
        return transactionRepository.getTotalByType(currentUserId, "Income");
    }

    /**
     * Calculates total expense for the current user.
     *
     * @return Total expense amount
     */
    public double getTotalExpense() {
        return transactionRepository.getTotalByType(currentUserId, "Expense");
    }

    /**
     * Calculates current balance (Income - Expense).
     *
     * @return Current balance
     */
    public double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
}