package patterns;

/**
 * Observer interface for the Observer design pattern.
 * Defines the update method that gets called when a subject changes.
 *
 * @author Your Name
 * @version 1.0
 */
public interface Observer {

    /**
     * Called by the subject to notify the observer of a change.
     *
     * @param message The notification message
     */
    void update(String message);
}