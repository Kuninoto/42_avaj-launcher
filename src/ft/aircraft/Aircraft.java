package ft.aircraft;

import ft.coordinates.Coordinates;
import ft.flyable.Flyable;
import ft.weather.WeatherTower;

/**
 * Represents an aircraft with identification and position information.
 */
public class Aircraft extends Flyable {
    protected long id;
    protected String name;
    protected Coordinates coordinates;
    protected String type;

    protected Aircraft(long id, String name, Coordinates coordinate, String type) {
        this.id = id;
        this.name = name;
        this.coordinates = coordinate;
        this.type = type;
    };

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getType() {
        return this.type;
    }

    public Coordinates getCoordinates() {
        return this.coordinates;
    }

    public void registerTower(WeatherTower tower) {
        this.weatherTower = tower;
    }

    public void updateConditions() {}

    @Override
    public String toString() {
        return String.format("%s#%s(%d)", this.type, this.name, this.id); 
    }
}
