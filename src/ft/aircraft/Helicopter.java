package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Helicopter aircraft.
 */
public class Helicopter extends Aircraft {
    public Helicopter(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate, Helicopter.class.getSimpleName());
    };

    public void updateConditions() {
        String weather = this.weatherTower.getWeather(coordinates);
        switch (weather) {
            case "SUN": {
                System.out.println(this.toString() + " This is hot.");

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
            case "RAIN": {
                System.out.println(this.toString() + " RAIN");

                int newLongitude = this.coordinates.getLongitude() + 5;
                this.coordinates.setLongitude(newLongitude);
                break;
            }
            case "FOG": {
                System.out.println(this.toString() + " FOG");

                int newLongitude = this.coordinates.getLongitude() + 1;
                this.coordinates.setLongitude(newLongitude);
                break;
            }
            case "SNOW": {
                System.out.println(this.toString() + " My rotor is going to freeze!");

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
            default:
                // TODO
                break;
        }
    };
}
