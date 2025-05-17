package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Balloon aircraft.
 */
public class Balloon extends Aircraft {
    public Balloon(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate);
    }

    /**
     * {@inheritDoc}
     */
    public void updateConditions() {
        switch (this.weatherTower.getWeather(coordinates)) {
            case "FOG": {
                System.out.println(this.toString() + " Fog? More like hide-and-seek champion!");

                int newHeight = this.coordinates.getHeight() - 3;
                if (newHeight <= Coordinates.MIN_HEIGHT) {
                    // Cap height
                    newHeight = Coordinates.MIN_HEIGHT;

                    System.out.println(this.toString() + " landing.");
                    this.weatherTower.unregister(this);
                }
                this.coordinates.setHeight(newHeight);
                break;
            }
            case "RAIN": {
                System.out.println(this.toString() + " Water balloon achievement unlocked!");

                int newHeight = this.coordinates.getHeight() - 5;
                if (newHeight <= Coordinates.MIN_HEIGHT) {
                    // Cap height
                    newHeight = Coordinates.MIN_HEIGHT;

                    System.out.println(this.toString() + " landing.");
                    this.weatherTower.unregister(this);
                }
                this.coordinates.setHeight(newHeight);
                break;
            }
            case "SNOW": {
                System.out.println(this.toString() + " Snowflakes make great aerial confetti!");

                int newHeight = this.coordinates.getHeight() - 15;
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
                System.out.println(this.toString() + " Hot air getting hotter!");

                int newLongitude = this.coordinates.getLongitude() + 2;
                this.coordinates.setLongitude(newLongitude);
                
                int newHeight = this.coordinates.getHeight() + 4;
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
