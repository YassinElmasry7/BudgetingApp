package patterns;

/**
 * Observer implementation for budget alerts.
 * Displays warning messages when budget limits are approached or exceeded.
 *
 * @author Your Name
 * @version 1.0
 */
public class BudgetAlertObserver implements Observer {

    /**
     * Displays a budget alert message to the console.
     *
     * @param message Alert message containing budget information
     */
    @Override
    public void update(String message) {
        System.out.println("🔔 BUDGET ALERT: " + message);
    }
}