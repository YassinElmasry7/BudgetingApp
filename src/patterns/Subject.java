package patterns;

import java.util.ArrayList;
import java.util.List;

/**
 * Subject class for the Observer design pattern.
 * Manages a list of observers and notifies them of changes.
 *
 * @author Your Name
 * @version 1.0
 */
public class Subject {
    private List<Observer> observers = new ArrayList<>();

    /**
     * Attaches an observer to receive notifications.
     *
     * @param observer Observer to attach
     */
    public void attach(Observer observer) {
        observers.add(observer);
    }

    /**
     * Detaches an observer from receiving notifications.
     *
     * @param observer Observer to detach
     */
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all attached observers with a message.
     *
     * @param message Message to send to all observers
     */
    public void notifyObservers(String message) {
        for (Observer observer : observers) {
            observer.update(message);
        }
    }
}