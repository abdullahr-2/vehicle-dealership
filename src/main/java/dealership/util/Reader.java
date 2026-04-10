/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */
package main.java.dealership.util;


import ca.ucalgary.cpsc233w26project.enums.*;
import ca.ucalgary.cpsc233w26project.vehicles.*;
import main.java.dealership.vehicles.VehicleManager;

import java.io.*;
import java.util.Scanner;

/**
 * CPSC 233 Project Data file.
 * <p>
 * Handles reading from and writing to files for Vehicle data.
 * <p>
 * Provides static methods to load vehicle data from a CSV file into VehicleManager,
 * and to save current VehicleManager data to a CSV file.
 */
public class Reader {
    /**
     * Loads vehicle data from a CSV file into the VehicleManager.
     *
     * @param file the CSV file to read from
     * @param manager the VehicleManager to populate
     */
    public static void readFile(File file, VehicleManager manager) {
        String separator =",";
        try (Scanner scanner = new Scanner(file)) {
            // While the file has not been completely scanned
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(separator);

                // Parse values
                VehicleType type = VehicleType.fromDataName(values[0].toUpperCase());
                String name = values[1];
                double price = Double.parseDouble(values[2]);
                int horsepower = Integer.parseInt(values[3]);
                int mileage = Integer.parseInt(values[4]);
                int manufacturingYear = Integer.parseInt(values[5]);

                Vehicle vehicle = null;

                // Vehicle info changes depending on subtype
                switch (type) {
                    case CAR:
                        BodyStyle bodyStyle = BodyStyle.fromDataName(values[6].toUpperCase());
                        int numberOfDoors = Integer.parseInt(values[7]);
                        int seatingCapacity = Integer.parseInt(values[8]);
                        int trunkCapacity = Integer.parseInt(values[9]);
                        TransmissionType transmissionType = TransmissionType.fromDataName(values[10].toUpperCase());
                        vehicle = new Car(name, price, horsepower, mileage, manufacturingYear, bodyStyle,numberOfDoors, seatingCapacity, trunkCapacity, transmissionType);
                        break;

                    case MOTORCYCLE:
                        HandleBarStyle handleBarStyle = HandleBarStyle.fromDataName(values[6].toUpperCase());
                        int seatHeight = Integer.parseInt(values[7]);
                        int wheelBase = Integer.parseInt(values[8]);
                        Fairing fairingType = Fairing.fromDataName(values[9].toUpperCase());
                        vehicle = new Motorcycle(name, price, horsepower, mileage, manufacturingYear, handleBarStyle, seatHeight, wheelBase, fairingType);
                        break;

                    case PLANE:
                        int wingspan =  Integer.parseInt(values[6]);
                        int cruisingAltitude = Integer.parseInt(values[7]);
                        int numberOfEngines = Integer.parseInt(values[8]);
                        int passengerCapacity = Integer.parseInt(values[9]);
                        LandingGearConfig landingGearConfig = LandingGearConfig.fromDataName(values[10].toUpperCase());
                        vehicle = new Plane(name, price, horsepower, mileage, manufacturingYear, wingspan, cruisingAltitude, numberOfEngines, passengerCapacity, landingGearConfig);
                        break;

                    case TRUCK:
                        BedSize cargoBedSize = BedSize.fromDataName(values[6].toUpperCase());
                        int towingCapacity = Integer.parseInt(values[7]);
                        int payloadCapacity = Integer.parseInt(values[8]);
                        AxleConfiguration axleConfiguration = AxleConfiguration.fromDataName(values[9].toUpperCase());
                        vehicle = new Truck(name, price, horsepower, mileage, manufacturingYear, cargoBedSize, towingCapacity, payloadCapacity, axleConfiguration);
                        break;

                }

                if (vehicle != null) {
                    manager.addVehicle(vehicle);
                }
            }
           System.out.println("File Loaded");
        } catch (IOException e) {
            System.out.println("Could not read file. File not Loaded!");
        }
    }

    /**
     * Saves all vehicles in the given VehicleManager to a CSV file.
     * Each vehicle is written on a separate line, and fields are separated by commas.
     *
     * @param file The file to which the files will be saved
     * @param manager The VehicleManager containing all registered vehicles
     */
    public static void saveFile(File file, VehicleManager manager) {
        try (PrintWriter pw = new PrintWriter(file)) {
            String separator = ",";

            for(Vehicle vehicle : manager.getVehiclesList()){
                // Get all fields as Strings
                String[] allInfo = vehicle.getAllFields();

                // Join fields with separated and write the line
                pw.println(String.join(separator, allInfo));
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
