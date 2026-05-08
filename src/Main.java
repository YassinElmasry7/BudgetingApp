import models.User;
import patterns.BudgetAlertObserver;
import patterns.ConsoleReportStrategy;
import patterns.ReportStrategy;
import patterns.SimpleReportStrategy;
import services.AuthService;
import services.BudgetService;
import services.GoalService;
import services.TransactionService;
import utils.DatabaseHelper;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

/**
 * Main entry point for the Personal Budgeting System.
 * Provides a console-based menu interface for all features.
 *
 * @author Your Name
 * @version 1.0
 */
public class Main {
    private static User currentUser = null;
    private static TransactionService transactionService = null;
    private static BudgetService budgetService = null;
    private static GoalService goalService = null;
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Main method that starts the application.
     * Initializes database, handles authentication, and displays main menu.
     *
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        DatabaseHelper.initializeDatabase();

        System.out.println("========================================");
        System.out.println("   💰 PERSONAL BUDGETING SYSTEM 💰");
        System.out.println("========================================");

        AuthService authService = new AuthService();

        while (currentUser == null) {
            System.out.println("\n1. Sign Up");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    System.out.print("Password (min 6 chars): ");
                    String password = scanner.nextLine();
                    currentUser = authService.signUp(name, email, password);
                    break;
                case 2:
                    System.out.print("Email: ");
                    String loginEmail = scanner.nextLine();
                    System.out.print("Password: ");
                    String loginPassword = scanner.nextLine();
                    currentUser = authService.login(loginEmail, loginPassword);
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }

        transactionService = new TransactionService(currentUser.getId());
        budgetService = new BudgetService(currentUser.getId());
        goalService = new GoalService(currentUser.getId());

        transactionService.attach(new BudgetAlertObserver());

        while (true) {
            showMainMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTransaction();
                    break;
                case 2:
                    viewTransactions();
                    break;
                case 3:
                    createBudget();
                    break;
                case 4:
                    budgetService.showBudgets();
                    break;
                case 5:
                    createGoal();
                    break;
                case 6:
                    goalService.showGoals();
                    break;
                case 7:
                    addToGoal();
                    break;
                case 8:
                    generateReport();
                    break;
                case 9:
                    showDashboard();
                    break;
                case 10:
                    System.out.println("Goodbye " + currentUser.getName() + "!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    /**
     * Displays the main menu options.
     */
    private static void showMainMenu() {
        System.out.println("\n========================================");
        System.out.println("Welcome, " + currentUser.getName());
        System.out.println("========================================");
        System.out.println("1. Add Transaction (Income/Expense)");
        System.out.println("2. View All Transactions");
        System.out.println("3. Create Budget");
        System.out.println("4. View Budgets");
        System.out.println("5. Create Financial Goal");
        System.out.println("6. View Goals");
        System.out.println("7. Add Money to Goal");
        System.out.println("8. Generate Report");
        System.out.println("9. Dashboard Summary");
        System.out.println("10. Exit");
        System.out.print("Choose: ");
    }

    /**
     * Handles adding a new transaction.
     * Prompts user for transaction details.
     */
    private static void addTransaction() {
        System.out.println("\n--- Add Transaction ---");
        System.out.print("Type (Income/Expense): ");
        String type = scanner.nextLine();
        System.out.print("Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Category (e.g., Food, Transport, Salary): ");
        String category = scanner.nextLine();
        System.out.print("Description (optional): ");
        String description = scanner.nextLine();

        transactionService.addTransaction(type, amount, category, description);
    }

    /**
     * Displays all transactions for the current user.
     */
    private static void viewTransactions() {
        List<models.Transaction> transactions = transactionService.getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("\n--- ALL TRANSACTIONS ---");
        for (models.Transaction t : transactions) {
            System.out.printf("%s | %s | %s | $%.2f | %s%n",
                    t.getDate(), t.getType(), t.getCategory(), t.getAmount(), t.getDescription());
        }
    }

    /**
     * Handles creating a new budget.
     */
    private static void createBudget() {
        System.out.println("\n--- Create Budget ---");
        System.out.print("Category: ");
        String category = scanner.nextLine();
        System.out.print("Budget Amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        budgetService.createBudget(category, amount);
    }

    /**
     * Handles creating a new financial goal.
     */
    private static void createGoal() {
        System.out.println("\n--- Create Financial Goal ---");
        System.out.print("Goal Name (e.g., Vacation, Car): ");
        String name = scanner.nextLine();
        System.out.print("Target Amount: ");
        double target = scanner.nextDouble();
        scanner.nextLine();
        System.out.print("Deadline (YYYY-MM-DD): ");
        String deadlineStr = scanner.nextLine();
        LocalDate deadline = LocalDate.parse(deadlineStr);

        goalService.createGoal(name, target, deadline);
    }

    /**
     * Handles adding money to an existing goal.
     * Displays goals and prompts for ID and amount.
     */
    private static void addToGoal() {
        System.out.println("\n--- Add to Goal ---");
        goalService.showGoals();
        System.out.print("Enter Goal ID: ");
        int goalId = scanner.nextInt();
        System.out.print("Amount to add: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        goalService.addToGoal(goalId, amount);
    }

    /**
     * Generates and displays a financial report.
     * Prompts user for report type (simple or detailed).
     */
    private static void generateReport() {
        List<models.Transaction> transactions = transactionService.getAllTransactions();
        if (transactions.isEmpty()) {
            System.out.println("No transactions to generate report.");
            return;
        }

        System.out.println("\n1. Simple Report (Expense by Category)");
        System.out.println("2. Detailed Report (All Transactions)");
        System.out.print("Choose: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        ReportStrategy strategy;
        if (choice == 1) {
            strategy = new SimpleReportStrategy();
        } else {
            strategy = new ConsoleReportStrategy();
        }

        String report = strategy.generate(transactions);
        System.out.println(report);
    }

    /**
     * Displays dashboard summary with income, expense, balance, budgets, and goals.
     */
    private static void showDashboard() {
        double totalIncome = transactionService.getTotalIncome();
        double totalExpense = transactionService.getTotalExpense();
        double balance = transactionService.getBalance();

        System.out.println("\n========== DASHBOARD ==========");
        System.out.println("📈 Total Income:  $" + String.format("%.2f", totalIncome));
        System.out.println("📉 Total Expense: $" + String.format("%.2f", totalExpense));
        System.out.println("💰 Balance:       $" + String.format("%.2f", balance));
        System.out.println("================================\n");

        budgetService.showBudgets();
        goalService.showGoals();
    }
}