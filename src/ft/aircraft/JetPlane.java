package ft.aircraft;

import ft.coordinates.Coordinates;

/**
 * Jet plane aircraft.
 */
public class JetPlane extends Aircraft {
    public JetPlane(long id, String name, Coordinates coordinate) {
        super(id, name, coordinate, JetPlane.class.getSimpleName());
    };

    public void updateConditions() {
        String weather = this.weatherTower.getWeather(coordinates);
        switch (weather) {
            case "SUN": {
                System.out.println(this.toString() + " SUN");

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
            case "RAIN": {
                System.out.println(this.toString() + " It's raining. Better watch out for lightings.");

                int newLatitude = this.coordinates.getLatitude() + 5;
                this.coordinates.setLatitude(newLatitude);
                break;
            }
            case "FOG": {
                System.out.println(this.toString() + " FOG");

                int newLatitude = this.coordinates.getLatitude() + 1;
                this.coordinates.setLatitude(newLatitude);
                break;
            }
            case "SNOW": {
                System.out.println(this.toString() + " OMG! Winter is coming!");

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
            default:
                // TODO
                break;
        }
    };
}
