import java.io.*;

public class Reader {
    public static void readFile(File file) {
        String line="";
        String delimiter =",";
        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            //gets number of rows and number of columns from the first two lines of file
//            Vehicle vehicle = new Vehicle();
            //For each line
            while((line=br.readLine()) != null){
                //Splits lines
                String[] values = line.split(delimiter);
                //If there is more than two values then there is an entity to add
                    // gets the row and column, which are the first two values in the line
                    int id=Integer.parseInt(values[0]);
                    String type=values[1];
                    String name=values[2];
                    double price= Double.parseDouble(values[3]);
                    int horsePower= Integer.parseInt(values[4]);
                    int mileage= Integer.parseInt(values[5]);
                    int year= Integer.parseInt(values[6]);
//                    String info=values[7];
                    Vehicle.addVehicle(type, name, price, horsePower, mileage, year);
                    // Switch case for what the entity could be. it is the third value which determines what the entity is
//                    switch (type) {
//                        case "CAR"-> System.out.println("Car");
//                        case "TRUCK"-> System.out.println("Truck");
//                        case "VEHICLE" -> System.out.println("Vehicle");
                }
            } catch (IOException ex) {
            throw new RuntimeException(ex);
        }



    }

    public static void saveFile(File file) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            for(Integer id: Vehicle.getAllVehicleIDs()){
                String delimiter =",";
                bw.write(id+delimiter);
                String[] allInfo = Vehicle.getVehiclesInfo(id);
                for(String info: allInfo){
                    bw.write(info+delimiter);
                }
                bw.newLine();
            }
        }
        catch (IOException ex) {
            throw new RuntimeException(ex);
        }
    }



}
