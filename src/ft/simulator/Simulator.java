package ft.simulator;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import ft.aircraft.AircraftFactory;
import ft.flyable.Flyable;
import ft.weather.WeatherTower;
import ft.coordinates.Coordinates;

public class Simulator {
    private static final String OUTFILE_NAME = "simulation.txt";

    public static void main(String[] args) {
        if (args.length != 1) {
            System.err.println("avaj-launcher: fatal: invalid number of arguments");
            System.exit(1);
        }

        if (args[0].length() == 0) {
            System.err.println("avaj-launcher: fatal: scenario file path is empty");
            System.exit(1);
        }

        Scanner reader = null;
        long lineCount = 0;
        try {
            if (!args[0].endsWith(".txt")) {
                System.err.println("avaj-launcher: fatal: invalid scenario file: must be a .txt file");
                System.exit(1);
            }

            // Redirect output to simulation.txt
            PrintStream outfile = new PrintStream(new FileOutputStream(OUTFILE_NAME));
            System.setOut(outfile);

            WeatherTower tower = new WeatherTower();
            
            File scenarioFile = new File(args[0]);
            reader = new Scanner(scenarioFile);
            if (!reader.hasNextLine()) {
                throw new Exception("empty file");
            }

            String firstLine = reader.nextLine();
            lineCount += 1;

            int simulationCount = Integer.parseInt(firstLine);
            if (simulationCount <= 0) {
                throw new Exception("simulation count must be bigger than 0");
            }

            while (reader.hasNextLine()) {
                String line = reader.nextLine();
                lineCount += 1;

                String[] parts = line.split(" ");
                if (parts.length != 5) {
                    throw new Exception("line " + lineCount + " must contain 5 fields (TYPE, NAME, LONGITUDE, LATITUDE, HEIGHT)");
                }

                String type = parts[0];
                if (
                    !type.equals("Balloon")
                    && !type.equals("JetPlane")
                    && !type.equals("Helicopter")
                ) {
                    throw new Exception("invalid aircraft type at line " + lineCount + ", expect one of \"Balloon\", \"JetPlane\", \"Helicopter\"");
                }

                String name = parts[1];
                int longitude = Integer.parseInt(parts[2]);
                if (longitude < 0) {
                    throw new Exception("longitude on line " + lineCount + " must be positive");
                }

                int latitude = Integer.parseInt(parts[3]);
                if (latitude < 0) {
                    throw new Exception("latitude on line " + lineCount + " must be positive");
                }

                int height = Integer.parseInt(parts[4]);
                if (height < Coordinates.MIN_HEIGHT || height > Coordinates.MAX_HEIGHT) {
                    throw new Exception(String.format("height on line %d  must be in the %d-%d range", lineCount, Coordinates.MIN_HEIGHT, Coordinates.MAX_HEIGHT));
                }

                Coordinates cords = new Coordinates(longitude, latitude, height);
                Flyable aircraft = AircraftFactory.getInstance().newAircraft(type, name, cords);

                tower.register(aircraft);
                aircraft.registerTower(tower);
            }

            for (long i = 0; i < simulationCount; i += 1) {
                tower.changeWeather();
            }
        } catch (NumberFormatException e) {
            // TODO
            System.err.println("avaj-launcher: fatal: invalid scenario file: expected an integer on line " + lineCount);
            System.exit(1);
        } catch (FileNotFoundException e) {
            System.err.println("avaj-launcher: fatal: failed to open \"" + args[0] + "\" " + "file not found");
            System.exit(1);
        } catch (Exception e) {
            System.err.println("avaj-launcher: fatal: invalid scenario file: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        } finally {
            if (reader != null) {
                reader.close();
            }
        }
    }
}
