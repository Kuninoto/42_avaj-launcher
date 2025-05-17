package ft.aircraft;

import ft.coordinates.Coordinates;
import ft.flyable.Flyable;

/**
 * Represents an aircraft with identification and position information.
 */
public abstract class Aircraft extends Flyable {
    protected long id;
    protected String name;
    protected Coordinates coordinates;

    protected Aircraft(long id, String name, Coordinates coordinate) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinate;
    }

    @Override
    public String toString() {
        return String.format("%s#%s(%d)", this.getClass().getSimpleName(), this.name, this.id); 
    }
}
