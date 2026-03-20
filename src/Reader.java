import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Reader {
    public Vehicle readFile(File file) {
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
                    String price=values[3];
                    String horsePower=values[4];
                    String mileage=values[5];
                    String year=values[6];
                    String info=values[7];
                    
                    // Switch case for what the entity could be. it is the third value which determines what the entity is
                    switch (values[1]) {
                        case "CAR"-> System.out.println("Car");
                        case "TRUCK"-> System.out.println("Truck");
                        case "VEHICLE" -> System.out.println("Vehicle");
                }
            }
            return new Vehicle();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


}
