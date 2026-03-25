import enums.*;

import java.io.*;
import java.util.Scanner;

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
                String type = values[0];
                String name = values[1];
                double price = Double.parseDouble(values[2]);
                int horsepower = Integer.parseInt(values[3]);
                int mileage = Integer.parseInt(values[4]);
                int manufacturingYear = Integer.parseInt(values[5]);

                Vehicle vehicle = null;

                // Vehicle info changes depending on subtype
                switch (type.toUpperCase()) {
                    case "CAR":
                        BodyStyle bodyStyle = BodyStyle.valueOf(values[6].toUpperCase());
                        int numberOfDoors = Integer.parseInt(values[7]);
                        int seatingCapacity = Integer.parseInt(values[8]);
                        int trunkCapacity = Integer.parseInt(values[9]);
                        TransmissionType transmissionType = TransmissionType.valueOf(values[10].toUpperCase());
                        vehicle = new Car(name, price, horsepower, mileage, manufacturingYear, bodyStyle, numberOfDoors, seatingCapacity, trunkCapacity, transmissionType);
                }

                if (vehicle != null) {
                    manager.addVehicle(vehicle);
                }
            }
        } catch (IOException ee) {
            throw new RuntimeException(ee);
        }
    }

    /*
    public static void saveFile(File file) {
        try (PrintWriter pw = new PrintWriter(file)) {
            String separator = ",";

            for(Integer id: Vehicle.getAllVehicleIDs()){
                pw.write(id + separator);

                String[] allInfo = Vehicle.getVehiclesInfo(id);

                for(String info: allInfo){
                    pw.write(info + separator);
                }
                pw.println(); // Moves to next line
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }
     */
}
