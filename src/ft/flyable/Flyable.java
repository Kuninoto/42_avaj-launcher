package ft.flyable;

import ft.weather.WeatherTower;

public abstract class Flyable {
    protected WeatherTower weatherTower;
    public abstract void updateConditions();
    public abstract void registerTower(WeatherTower tower);
    public abstract String getType();
    public abstract String getName();
    public abstract long getId();
}
