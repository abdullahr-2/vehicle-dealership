/**
 * March 4, 2025
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

import java.io.File;

/**
 * This file is the entry-point of the program
 */

public class Main {

    /**
     * Main program starts the menu loop
     *
     * @param args No program arguments yet
     */
    private static final VehicleManager vehicleManager = VehicleManager.getInstance();
    private static File saveFile;
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Running without file...");
        }
        else if (args.length > 1) {
            System.out.println("Too many arguments passed, running without file...");
        }
        else {
            saveFile = new File(args[0]);

            if (saveFile.exists()){
                System.out.println("Loading file");
                Reader.readFile(saveFile, vehicleManager);

                System.out.println("Current save file is " + saveFile);
            }
            else {
                System.out.println("Save file does not exist, running without file...");
            }
        }

        Menu.runMenu();
        Reader.saveFile(saveFile, vehicleManager);
        System.out.println("Thanks for visiting the vehicle dealership!");
    }

    /**
     * Getter for the save file
     * @return The save file
     */
    public static File getSaveFile() {
        return saveFile;
    }

    /**
     * Changes current save file to one passed as argument
     * @param newFile file to become new save file
     */
    public static void setSaveFile(File newFile) {
        saveFile = newFile;
    }
}