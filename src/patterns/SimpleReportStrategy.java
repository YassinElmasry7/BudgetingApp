package patterns;

import models.Transaction;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Simple report strategy implementation.
 * Generates summary reports showing expenses by category.
 *
 * @author Your Name
 * @version 1.0
 */
public class SimpleReportStrategy implements ReportStrategy {

    /**
     * Generates a summary report showing expenses by category.
     *
     * @param transactions List of transactions
     * @return Formatted summary report string
     */
    @Override
    public String generate(List<Transaction> transactions) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n===== EXPENSE BY CATEGORY =====\n");

        Map<String, Double> categoryTotals = new HashMap<>();
        double totalIncome = 0, totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.getType().equals("Expense")) {
                categoryTotals.merge(t.getCategory(), t.getAmount(), Double::sum);
                totalExpense += t.getAmount();
            } else {
                totalIncome += t.getAmount();
            }
        }

        if (totalExpense > 0) {
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                double percentage = (entry.getValue() / totalExpense) * 100;
                sb.append(String.format("%s: $%.2f (%.1f%%)\n", entry.getKey(), entry.getValue(), percentage));
            }
        } else {
            sb.append("No expenses recorded.\n");
        }

        sb.append("\n💰 Total Income: $").append(String.format("%.2f", totalIncome));
        sb.append("\n💸 Total Expense: $").append(String.format("%.2f", totalExpense));
        sb.append("\n💎 Savings: $").append(String.format("%.2f", totalIncome - totalExpense));

        return sb.toString();
    }
}