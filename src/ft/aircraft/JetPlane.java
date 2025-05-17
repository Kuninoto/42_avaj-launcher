package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Jet plane aircraft.
 */
public class JetPlane extends Aircraft {
    public JetPlane(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate);
    }

    /**
     * {@inheritDoc}
     */
    public void updateConditions() {
        switch (this.weatherTower.getWeather(coordinates)) {
            case "FOG": {
                System.out.println(this.toString() + " Playing hide-and-seek with towers!");

                int newLatitude = this.coordinates.getLatitude() + 1;
                this.coordinates.setLatitude(newLatitude);
                break;
            }
            case "RAIN": {
                System.out.println(this.toString() + " High-altitude car wash: engaged!");

                int newLatitude = this.coordinates.getLatitude() + 5;
                this.coordinates.setLatitude(newLatitude);
                break;
            }
            case "SNOW": {
                System.out.println(this.toString() + " Snow angels at Mach speed!");

                int newHeight = this.coordinates.getHeight() - 7;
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
                System.out.println(this.toString() + " Afterburners on, tan lines forming!");

                int newLatitude = this.coordinates.getLatitude() + 10;
                this.coordinates.setLatitude(newLatitude);
                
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
