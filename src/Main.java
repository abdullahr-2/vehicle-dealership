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
    public static File file;
    public static void main(String[] args) {
        if(args.length != 1){
            file = new File("save.txt");
        }
        else{
            file = new File(args[0]);
            if(file.exists()){
                System.out.println("Loading file");
                Reader.readFile(file, vehicleManager);
            }
        }
        System.out.println("Current save file is " + file);
        Menu.runMenu();
        Reader.saveFile(file, vehicleManager);
        System.out.println("Thanks for visiting the vehicle dealership!");
    }
}