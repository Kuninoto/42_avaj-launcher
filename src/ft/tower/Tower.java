package ft.tower;

import java.util.ArrayList;
import java.util.List;

import ft.flyable.Flyable;

public class Tower {
    private List<Flyable> observers = new ArrayList<Flyable>();

    public void register(Flyable flyable) {
        if (this.observers.contains(flyable)) {
            System.out.printf("Tower says: %s already registered to %s tower.\n", flyable.toString(), this.getType());
            return;
        }

        this.observers.add(flyable);
        System.out.printf("Tower says: %s registered to %s tower.\n", flyable.toString(), this.getType());
    };

    public void unregister(Flyable flyable) {
        this.observers.remove(flyable);
        System.out.printf("Tower says: %s unregistered from %s tower.\n", flyable.toString(), this.getType());
    };

    protected void conditionChanged() {
        // Create a copy of the observers list to avoid ConcurrentModificationException
        List<Flyable> copy = new ArrayList<Flyable>(this.observers);
        for (Flyable flyable : copy) {
            flyable.updateConditions();
        }
    };

    public String getType() {
        if (this.getClass() == Tower.class) {
            throw new UnsupportedOperationException("getType() must be implemented by a subclass");
        }

        // If subclass ends up not implementing it, have "Unknown" as a fallback
        return "Unknown";
    }
}
