package ft.coordinates;

/**
 * Represents a geographical position.
 */
public class Coordinates {
    public final static int MIN_HEIGHT = 0;
    public final static int MAX_HEIGHT = 100;

    private int longitude;
    private int latitude;
    private int height;

    public Coordinates(int longitude, int latitude, int height) {
        this.longitude = longitude;
        this.latitude = latitude;
        this.height = height;
    };

    public int getLongitude() {
        return this.longitude;
    };

    public int getLatitude() {
        return this.latitude;
    };

    public int getHeight() {
        return this.height;
    };

    public int setLongitude(int longitude) {
        return this.longitude = longitude;
    };

    public int setLatitude(int latitude) {
        return this.latitude = latitude;
    };

    public int setHeight(int height) {
        return this.height = height;
    };

    public String toString() {
        return String.format("(%d, %d, %d)", this.longitude, this.latitude, this.height);
    };
}
