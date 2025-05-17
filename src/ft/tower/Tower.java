package ft.tower;

import java.util.ArrayList;
import java.util.List;

import ft.flyable.Flyable;

/**
 * The Tower class is responsible for managing the registration and unregistration of aircraft.
 */
public class Tower {
    private List<Flyable> observers = new ArrayList<Flyable>();

    /**
     * Registers an aircraft to the tower.
     * 
     * @param flyable The aircraft to register
     */
    public void register(Flyable flyable) {
        if (this.observers.contains(flyable)) {
            System.out.printf("Tower says: %s already registered to %s tower.\n", flyable.toString(), this.getType());
            return;
        }

        this.observers.add(flyable);
        System.out.printf("Tower says: %s registered to %s tower.\n", flyable.toString(), this.getType());
    };

    /**
     * Unregisters an aircraft from the tower.
     * 
     * @param flyable The aircraft to unregister
     */
    public void unregister(Flyable flyable) {
        this.observers.remove(flyable);
        System.out.printf("Tower says: %s unregistered from %s tower.\n", flyable.toString(), this.getType());
    };

    /**
     * Notifies all registered aircraft to update their conditions.
     */
    protected void conditionChanged() {
        for (Flyable flyable : this.observers) {
            flyable.updateConditions();
        }
    };

    /**
     * Gets the type of the tower.
     * 
     * @return The type of the tower
     */
    public String getType() {
        if (this.getClass() == Tower.class) {
            throw new UnsupportedOperationException("getType() must be called from subclasses only");
        }

        // If subclasses end up not implementing it, have "Unknown" as a fallback
        return "Unknown";
    }
}
