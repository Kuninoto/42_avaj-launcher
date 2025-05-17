package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Helicopter aircraft.
 */
public class Helicopter extends Aircraft {
    public Helicopter(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate);
    }

    /**
     * {@inheritDoc}
     */
    public void updateConditions() {
        switch (this.weatherTower.getWeather(coordinates)) {
            case "FOG": {
                System.out.println(this.toString() + " Fog flying: instruments optional!");

                int newLongitude = this.coordinates.getLongitude() + 1;
                this.coordinates.setLongitude(newLongitude);
                break;
            }
            case "RAIN": {
                System.out.println(this.toString() + " Built-in aerial car wash!");

                int newLongitude = this.coordinates.getLongitude() + 5;
                this.coordinates.setLongitude(newLongitude);
                break;
            }
            case "SNOW": {
                System.out.println(this.toString() + " Making snow globes jealous!");

                int newHeight = this.coordinates.getHeight() - 12;
                if (newHeight <= Coordinates.MIN_HEIGHT) {
                    // Cap height
                    newHeight = Coordinates.MIN_HEIGHT;

                    System.out.println(this.toString() + " landing.");
                    this.weatherTower.unregister(this);
                }
                this.coordinates.setHeight(newHeight);
                break;
            }
            case "SUN": {
                System.out.println(this.toString() + " World's highest ceiling fan!");

                int newLongitude = this.coordinates.getLongitude() + 10;
                this.coordinates.setLongitude(newLongitude);

                int newHeight = this.coordinates.getHeight() + 2;
                if (newHeight > Coordinates.MAX_HEIGHT) {
                    // Cap height
                    newHeight = Coordinates.MAX_HEIGHT;
                }
                this.coordinates.setHeight(newHeight);
                break;
            }
        }
    }
}
