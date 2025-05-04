package ft.weather;

import ft.coordinates.Coordinates;
import ft.tower.Tower;

public class WeatherTower extends Tower {
    public String getWeather(Coordinates coordinates) {
        return WeatherProvider.getInstance().getCurrentWeather(coordinates);
    };

    public void changeWeather() {
        this.conditionChanged();
    };

    @Override
    public String getType() {
        return "weather";
    };
}
