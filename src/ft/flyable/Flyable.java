package ft.flyable;

import ft.weather.WeatherTower;

public abstract class Flyable {
    protected WeatherTower weatherTower;

    /**
     * Makes the aircraft update its coordinates according to the weather conditions
     * reported by the weather tower.
     */
    public abstract void updateConditions();

    /**
     * Makes the aircraft register tower as its reporting tower.
     * 
     * @param tower The weather tower to register
     */
    public void registerTower(WeatherTower tower) {
        this.weatherTower = tower;
    };
}
