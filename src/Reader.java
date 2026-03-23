import java.io.*;
import java.util.Scanner;

public class Reader {
    public static void readFile(File file) {
        String separator =",";

        try (Scanner scanner = new Scanner(file)) {
            // Gets number of rows and number of columns from the first two lines of file
            // Vehicle vehicle = new Vehicle();

            // While the file has not been completely scanned
            while(scanner.hasNextLine()) {
                String line = scanner.nextLine();

                String[] values = line.split(separator);

                int vehicleID = Integer.parseInt(values[0]);
                String type = values[1];
                String name = values[2];
                double price = Double.parseDouble(values[3]);
                int horsePower = Integer.parseInt(values[4]);
                int mileage = Integer.parseInt(values[5]);
                int year = Integer.parseInt(values[6]);
                // String info=values[7];

                Vehicle.addVehicle(type, name, price, horsePower, mileage, year);

                // Switch case for what the entity could be. it is the third value which determines what the entity is
                // switch (type) {
                //     case "CAR"-> System.out.println("Car");
                //     case "TRUCK"-> System.out.println("Truck");
                //     case "VEHICLE" -> System.out.println("Vehicle");
                //    }
            }
        } catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }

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
}
