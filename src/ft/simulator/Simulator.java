package ft.simulator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Arrays;
import java.util.Scanner;

import ft.aircraft.AircraftFactory;
import ft.coordinates.Coordinates;
import ft.coordinates.InvalidCoordinatesException;
import ft.flyable.Flyable;
import ft.weather.WeatherTower;

public class Simulator {
    private static final String OUTFILE_NAME = "simulation.txt";

    public static void main(String[] args) {
        WeatherTower tower = new WeatherTower();
        long lineCount = 0;
        Scanner reader = null;

        try (PrintStream outfile = new PrintStream(new FileOutputStream(OUTFILE_NAME))) {
            // Redirect output to simulation.txt
            System.setOut(outfile);

            if (args.length != 1) {
                throw new IllegalArgumentException("invalid number of arguments");
            }
    
            if (args[0].isBlank()) {
                throw new IllegalArgumentException("scenario file path is empty");
            }
    
            if (!args[0].endsWith(".txt")) {
                throw new InvalidScenarioFileException("not a .txt file");
            }

            reader = new Scanner(new File(args[0]));
            if (!reader.hasNextLine()) {
                throw new InvalidScenarioFileException("empty file");
            }

            // Find first non-empty, non-comment line for simulation count
            String firstLine = "";
            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                lineCount++;

                if (!line.isBlank() && line.charAt(0) != '#') {
                    firstLine = line;
                    break;
                }
            }

            if (firstLine.isBlank()) {
                throw new InvalidScenarioFileException("no simulation count found");
            }

            int simulationCount = Integer.parseInt(firstLine);
            if (simulationCount <= 0) {
                throw new InvalidScenarioFileException("simulation count must be bigger than 0");
            }

            while (reader.hasNextLine()) {
                String line = reader.nextLine().trim();
                lineCount++;

                if (line.isBlank() || line.charAt(0) == '#') {
                    // Skip empty lines, lines that contain whitespaces only and comments
                    continue;
                }

                String[] parts = line.split(" ");
                if (parts.length != 5) {
                    throw new InvalidScenarioFileException("line " + lineCount + " must contain 5 fields (TYPE, NAME, LONGITUDE, LATITUDE, HEIGHT)");
                }

                String type = parts[0];
                if (!Arrays.asList(AircraftFactory.VALID_TYPES).contains(type)) {
                    throw new InvalidScenarioFileException("invalid aircraft type at line " + lineCount + ", expected one of " + String.join(", ", AircraftFactory.VALID_TYPES));
                }

                String name = parts[1];
                if (name.isBlank()) {
                    throw new InvalidScenarioFileException("invalid aircraft name at line " + lineCount + ", expected non-empty name");
                }

                int longitude = Integer.parseInt(parts[2]);
                int latitude = Integer.parseInt(parts[3]);
                int height = Integer.parseInt(parts[4]);

                Coordinates coords = new Coordinates(longitude, latitude, height);
                Flyable aircraft = AircraftFactory.getInstance().newAircraft(type, name, coords);

                tower.register(aircraft);
                aircraft.registerTower(tower);
            }

            // Run simulation
            for (int i = 0; i < simulationCount; i++) {
                tower.changeWeather();
            }
        } catch (FileNotFoundException e) {
            System.err.println("avaj-launcher: fatal: failed to open \"" + args[0] + "\" " + "file not found");
            System.exit(1);
        } catch (NumberFormatException e) {
            System.err.println("avaj-launcher: fatal: invalid scenario file: expected an integer on line " + lineCount);
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("avaj-launcher: fatal: " + e.getMessage());
            System.exit(1);
        } catch (InvalidScenarioFileException e) {
            System.err.println("avaj-launcher: fatal: invalid scenario file: " + e.getMessage());
            System.exit(1);
        } catch (InvalidCoordinatesException e) {
            System.err.println("avaj-launcher: fatal: invalid coordinates on line " + lineCount + ": " + e.getMessage());
            System.exit(1);
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
}
