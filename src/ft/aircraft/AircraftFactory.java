package ft.aircraft;

import ft.coordinates.Coordinates;
import ft.flyable.Flyable;

public class AircraftFactory {
    private static AircraftFactory instance = null;
    private long craftsCount = 0;

    private AircraftFactory() {
    };

    public static synchronized AircraftFactory getInstance() {
        if (instance == null) {
            instance = new AircraftFactory();
        }
        return instance;
    };

    public Flyable newAircraft(String type, String name, Coordinates coordinates) throws Exception {
        this.craftsCount += 1;

        return switch (type) {
            case "Baloon", "Balloon" -> new Balloon(this.craftsCount, name, coordinates);
            case "Helicopter" -> new Helicopter(this.craftsCount, name, coordinates);
            case "JetPlane" -> new JetPlane(this.craftsCount, name, coordinates);
            default -> {
                this.craftsCount -= 1;
                throw new Exception("invalid aircraft type, expected one of \"Balloon\", \"Helicopter\", \"JetPlane\"");
            }
        };
    };
}
