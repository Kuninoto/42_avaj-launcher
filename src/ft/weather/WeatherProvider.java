package ft.weather;

import ft.coordinates.Coordinates;

/**
 * WeatherProvider is a singleton that provides the current weather for a given set of coordinates.
 */
public class WeatherProvider {
    private static WeatherProvider instance;
    private static final String[] weather = {"FOG", "RAIN", "SNOW", "SUN"};

    private WeatherProvider() {
    }

    public static WeatherProvider getInstance() {
        if (instance == null) {
            instance = new WeatherProvider();
        }
        return instance;
    }

    /**
     * Gets (generates) the current weather at the specified coordinates.
     * 
     * @param coordinates The 3D coordinates to check weather for
     *
     * @return The weather
     */
    public String getCurrentWeather(Coordinates coordinates) {
        int sum = coordinates.getLongitude() + coordinates.getLatitude() + coordinates.getHeight();
        return weather[Math.abs(sum % 4)];
    }
}
