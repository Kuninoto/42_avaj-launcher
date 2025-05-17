package ft.aircraft;

import ft.coordinates.Coordinates;
import ft.exceptions.InvalidAircraftTypeException;
import ft.flyable.Flyable;

public class AircraftFactory {
    public static final String TYPE_BALLOON = "Balloon";
    public static final String TYPE_HELICOPTER = "Helicopter";
    public static final String TYPE_JETPLANE = "JetPlane";
    public static final String[] VALID_TYPES = {TYPE_BALLOON, TYPE_HELICOPTER, TYPE_JETPLANE};

    private static AircraftFactory instance = null;
    private long craftsCount = 0;

    private AircraftFactory() {
    }

    /**
     * Gets the singleton instance of the AircraftFactory.
     * 
     * @return The singleton instance of the AircraftFactory.
     */
    public static AircraftFactory getInstance() {
        if (instance == null) {
            instance = new AircraftFactory();
        }
        return instance;
    }

    /**
     * Creates a new aircraft of the specified type.
     * 
     * @param type The type of aircraft to create
     * @param name The name of the aircraft
     * @param coordinates The coordinates of the aircraft
     *
     * @return A new aircraft of the specified type
     *
     * @throws InvalidAircraftTypeException if the aircraft type is invalid
     */
    public Flyable newAircraft(String type, String name, Coordinates coordinates) throws InvalidAircraftTypeException {
        this.craftsCount++;

        return switch (type) {
            case TYPE_BALLOON -> new Balloon(this.craftsCount, name, coordinates);
            case TYPE_HELICOPTER -> new Helicopter(this.craftsCount, name, coordinates);
            case TYPE_JETPLANE -> new JetPlane(this.craftsCount, name, coordinates);
            default -> {
                this.craftsCount -= 1; // Revert the craftsCount increment

                throw new InvalidAircraftTypeException(
                    String.format("invalid aircraft type, expected one of %s, got %s", String.join(", ", VALID_TYPES), type)
                );
            }
        };
    }
}
