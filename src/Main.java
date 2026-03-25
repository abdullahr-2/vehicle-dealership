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
     * @param args No program arguments yet
     */
    public static void main(String[] args) {
        File file;
        VehicleManager vehicleManager=new VehicleManager();
        if(args.length != 1){
            System.out.println("There is no Given File. Exit and retry If you would like to enter a file. Otherwise one will be created for you");
            file = new File("save.txt");
        }
        else{
            file = new File(args[0]);
            if(file.exists()){
                Reader.readFile(file, vehicleManager);
            }
        }
        Menu.runMenu(vehicleManager);
        Reader.saveFile(file, vehicleManager);
        System.out.println("Thanks for visiting the vehicle dealership!");
    }
}