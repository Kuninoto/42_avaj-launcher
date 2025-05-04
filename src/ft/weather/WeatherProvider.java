package ft.weather;

import ft.coordinates.Coordinates;

public class WeatherProvider {
    private static WeatherProvider instance;
    private static final String[] weather = {"RAIN", "FOG", "SUN", "SNOW"};

    private WeatherProvider() {
    }

    public static WeatherProvider getInstance() {
        if (instance == null) {
            instance = new WeatherProvider();
        }
        return instance;
    }

    /**
     * Gets the current weather at the specified coordinates.
     * 
     * @param coordinates The 3D coordinates to check weather for.
     *
     * @return The weather.
     */
    public String getCurrentWeather(Coordinates coordinates) {
        int sum = coordinates.getLongitude() + coordinates.getLatitude() + coordinates.getHeight();
        return weather[Math.abs(sum % 4)];
    }
}
