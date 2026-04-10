package ca.ucalgary.cpsc233w26project.Shell; /**
 * March 4, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

import ca.ucalgary.cpsc233w26project.Reader;
import ca.ucalgary.cpsc233w26project.VehicleManager;

import java.io.File;

/**
 * CPSC 233 Project Menu file.
 * <p>
 * This file is the entry-point of the program
 */
public class Main {
    /**
     * ca.ucalgary.cpsc233w26project.Shell.Main program starts the menu loop
     *
     * @param args Files to load
     */
    private static final VehicleManager vehicleManager = VehicleManager.getInstance();
    private static File saveFile;

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Running without file...");
        } else if (args.length > 1) {
            System.out.println("Too many arguments passed, running without file...");
        } else {
            saveFile = new File(args[0]);

            if (saveFile.exists()){
                System.out.println("Loading file");
                Reader.readFile(saveFile, vehicleManager);

                System.out.println("Current save file is " + saveFile.getAbsolutePath());
            }
            else {
                System.out.println("Save file does not exist, running without file...");
            }
        }

        // Run the interactive menu
        Menu.runMenu();

        System.out.println("Thanks for visiting the vehicle dealership!");
    }
}