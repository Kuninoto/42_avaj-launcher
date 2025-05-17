package ft.coordinates;

import ft.exceptions.InvalidCoordinatesException;

/**
 * Coordinates represents a geographical position.
 */
public class Coordinates {
    public final static int MIN_HEIGHT = 0;
    public final static int MAX_HEIGHT = 100;

    private int longitude;
    private int latitude;
    private int height;

    public Coordinates(int longitude, int latitude, int height) throws InvalidCoordinatesException {
        if (longitude < 0) {
            throw new InvalidCoordinatesException("longitude must be positive");
        }
        if (latitude < 0) {
            throw new InvalidCoordinatesException("latitude must be positive");
        }
        if (height < Coordinates.MIN_HEIGHT || height > Coordinates.MAX_HEIGHT) {
            throw new InvalidCoordinatesException(
                String.format("height must be in the %d-%d range", Coordinates.MIN_HEIGHT, Coordinates.MAX_HEIGHT)
            );
        }

        this.longitude = longitude;
        this.latitude = latitude;
        this.height = height;
    }

    public int getLongitude() {
        return this.longitude;
    }

    public int getLatitude() {
        return this.latitude;
    }

    public int getHeight() {
        return this.height;
    }

    public void setLongitude(int longitude) {
        this.longitude = longitude;
    }

    public void setLatitude(int latitude) {
        this.latitude = latitude;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String toString() {
        return String.format("(%d, %d, %d)", this.longitude, this.latitude, this.height);
    }
}
