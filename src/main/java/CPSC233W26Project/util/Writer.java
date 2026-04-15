package CPSC233W26Project.util;

import CPSC233W26Project.vehicles.Vehicle;
import CPSC233W26Project.vehicles.VehicleManager;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/*
 * March 25, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

/**
 * CPSC 233 Project Data file.
 * <p>
 * Handles writing to files for Vehicle data.
 * <p>
 * Provides static methods to save current VehicleManager data to a CSV file.
 */
public class Writer {

    /**
     * Saves all vehicles in the given VehicleManager to a CSV file.
     * Each vehicle is written on a separate line, and fields are separated by commas.
     *
     * @param file The file to which the files will be saved
     * @param manager The VehicleManager containing all registered vehicles
     */
    public static boolean saveFile(File file, VehicleManager manager) {
        boolean success = false;

        try (PrintWriter pw = new PrintWriter(file)) {
            String separator = ",";

            for (Vehicle vehicle : manager.getVehiclesList()){
                // Get all fields as Strings
                String[] allInfo = vehicle.exportFields();

                // Join fields with separated and write the line
                pw.println(String.join(separator, allInfo));
            }

            success = true;
        } catch (Exception e) {
            System.err.println("File could not be saved!");
        }

        return success;
    }
}
