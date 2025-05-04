package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Balloon aircraft.
 */
public class Balloon extends Aircraft {
    public Balloon(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate, Balloon.class.getSimpleName());
    }

    public void updateConditions() {
        String weather = this.weatherTower.getWeather(coordinates);
        switch (weather) {
            case "SUN": {
                System.out.println(this.toString() + " Let's enjoy the good weather and take some pics.");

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
            case "RAIN": {
                System.out.println(this.toString() + " Damn you rain! You messed up my ballon.");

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
            case "FOG": {
                System.out.println(this.toString() +  "FOG.");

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
            case "SNOW": {
                System.out.println(this.toString() + " It's snowing. We're gonna crash.");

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
            default:
                // TODO
                break;
        }
    };
}
