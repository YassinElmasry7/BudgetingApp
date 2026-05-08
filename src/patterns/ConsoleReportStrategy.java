package patterns;

import models.Transaction;

import java.util.List;

/**
 * Console-based report strategy implementation.
 * Generates detailed financial reports with transaction listings.
 *
 * @author Your Name
 * @version 1.0
 */
public class ConsoleReportStrategy implements ReportStrategy {

    /**
     * Generates a detailed report showing all transactions and totals.
     *
     * @param transactions List of transactions
     * @return Formatted report string
     */
    @Override
    public String generate(List<Transaction> transactions) {
        StringBuilder sb = new StringBuilder();
        sb.append("\n========== FINANCIAL REPORT ==========\n");
        double totalIncome = 0, totalExpense = 0;

        for (Transaction t : transactions) {
            if (t.getType().equals("Income")) {
                totalIncome += t.getAmount();
            } else {
                totalExpense += t.getAmount();
            }
            sb.append(t.getDate()).append(" | ").append(t.getType())
                    .append(" | ").append(t.getCategory()).append(" | $")
                    .append(t.getAmount()).append("\n");
        }

        sb.append("\n📈 Total Income: $").append(String.format("%.2f", totalIncome));
        sb.append("\n📉 Total Expense: $").append(String.format("%.2f", totalExpense));
        sb.append("\n💰 Balance: $").append(String.format("%.2f", totalIncome - totalExpense));
        sb.append("\n======================================\n");
        return sb.toString();
    }
}