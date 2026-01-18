package ft.weather;

import ft.coordinates.Coordinates;
import ft.tower.Tower;

/**
 * WeatherTower is a subclass of Tower that provides a method to get the weather at a given coordinates.
 */
public class WeatherTower extends Tower {
    /**
     * Gets the weather at given coordinates.
     * 
     * @param coordinates The coordinates to get the weather at
     *
     * @return The weather at the given coordinates
     */
    public String getWeather(Coordinates coordinates) {
        return WeatherProvider.getInstance().getCurrentWeather(coordinates);
    };

    /**
     * Notifies all registered aircraft that the weather has changed.
     */
    public void changeWeather() {
        this.conditionChanged();
    };

    /**
     * {@inheritDoc}
     */
    @Override
    public String getType() {
        return "weather";
    };
}
