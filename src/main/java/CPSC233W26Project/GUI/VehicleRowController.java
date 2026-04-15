package CPSC233W26Project.GUI;

import CPSC233W26Project.enums.*;
import CPSC233W26Project.vehicles.*;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

/*
 * April 15, 2026
 *
 * Abdullah Rashid abdullah.rashid1@ucalgary.ca TUT 08
 *
 * Kian Natividad kian.natividad@ucalgary.ca TUT 03
 *
 * Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca TUT 12
 */

/**
 * CPSC 233 Project GUI file.
 * <p>
 * Controller for the generatively created Vehicle information rows.
 */
public class VehicleRowController {

    @FXML
    private Label idLabel;
    @FXML
    private Label typeLabel;
    @FXML
    private Label nameLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label horsepowerLabel;
    @FXML
    private Label mileageLabel;
    @FXML
    private Label yearLabel;
    @FXML
    private Label specialLabel;

    /**
     * Set each label to a vehicle's corresponding attribute.
     *
     * @param vehicle the Vehicle having its info stored
     */
    public void setData(Vehicle vehicle) {
        idLabel.setText(String.valueOf(vehicle.getVehicleID()));
        typeLabel.setText(vehicle.getType().toString());
        nameLabel.setText(vehicle.getName());
        priceLabel.setText(String.format("$%.2f", vehicle.getPrice()));
        horsepowerLabel.setText(String.valueOf(vehicle.getHorsepower()));
        mileageLabel.setText(String.valueOf(vehicle.getMileage()));
        yearLabel.setText(String.valueOf(vehicle.getManufacturingYear()));
        specialLabel.setText("Hover to see");
    }

    /**
     * Change the text labels for info header
     */
    public void setHeader() {
        idLabel.setText("ID");
        idLabel.setStyle("-fx-font-weight: bold;");
        typeLabel.setText("Type");
        typeLabel.setStyle("-fx-font-weight: bold;");
        nameLabel.setText("Name");
        nameLabel.setStyle("-fx-font-weight: bold;");
        priceLabel.setText("Price");
        priceLabel.setStyle("-fx-font-weight: bold;");
        horsepowerLabel.setText("Horsepower");
        horsepowerLabel.setStyle("-fx-font-weight: bold;");
        mileageLabel.setText("Mileage");
        mileageLabel.setStyle("-fx-font-weight: bold;");
        yearLabel.setText("Year");
        yearLabel.setStyle("-fx-font-weight: bold;");
        specialLabel.setText("Special");
        specialLabel.setStyle("-fx-font-weight: bold;");
    }

    /**
     * Gets the special attributes of a vehicle formatted into a String.
     *
     * @param vehicle the Vehicle that is having its data printed
     * @return the String containing the special attributes
     */
    public String getSpecialInfo(Vehicle vehicle) {
        VehicleType vehicleType = vehicle.getType();
        int id = vehicle.getVehicleID();
        String name = vehicle.getName();

        String stringFormat;

        switch (vehicleType) {
            case CAR -> {
                Car car = (Car) vehicle;
                stringFormat = """
                        %s(%d) Special Attributes
                        Body Style: %s
                        Number of Doors: %d
                        Seating Capacity: %d
                        Trunk Capacity: %d L
                        Transmission: %s
                        """;

                BodyStyle bodyStyle = car.getBodyStyle();
                int numOfDoors = car.getNumberOfDoors();
                int seatingCapacity = car.getSeatingCapacity();
                int trunkCapacity = car.getTrunkCapacity();
                TransmissionType transmissionType = car.getTransmissionType();

                String result = String.format(stringFormat, name, id, bodyStyle, numOfDoors, seatingCapacity, trunkCapacity, transmissionType);

                return result;
            }
            case MOTORCYCLE -> {
                Motorcycle motorcycle = (Motorcycle) vehicle;
                stringFormat = """
                        %s(%d) Special Attributes
                        Handle Bar Style: %s
                        Seat Height: %d in
                        Wheelbase: %d in
                        Fairing Type: %s
                        """;

                HandleBarStyle handleBarStyle = motorcycle.getHandleBarStyle();
                int seatHeight = motorcycle.getSeatHeight();;
                int wheelbase = motorcycle.getWheelbase();
                Fairing fairingType = motorcycle.getFairingType();

                String result = String.format(stringFormat, name, id, handleBarStyle, seatHeight, wheelbase, fairingType);

                return result;
            }
            case TRUCK -> {
                Truck truck = (Truck) vehicle;
                stringFormat = """
                        %s(%d) Special Attributes
                        Cargo Bed Size: %s
                        Towing Capacity: %d lbs
                        Payload Capacity (in lbs): %d lbs
                        Axle Configuration: %s
                        """;

                BedSize bedSize = truck.getCargoBedSize();
                int towingCapacity = truck.getTowingCapacity();
                int payloadCapacity = truck.getPayloadCapacity();
                AxleConfiguration axleConfiguration = truck.getAxleConfiguration();

                String result = String.format(stringFormat, name, id, bedSize, towingCapacity, payloadCapacity, axleConfiguration);

                return result;
            }
            case PLANE -> {
                Plane plane = (Plane) vehicle;
                stringFormat = """
                        %s(%d) Special Attributes
                        Wingspan: %d ft
                        Cruising Altitude: %d ft
                        Number of Engines: %d
                        Passenger Capacity: %d
                        Landing Gear Configuration: %s
                        """;

                int wingspan = plane.getWingspan();
                int cruisingAltitude = plane.getCruisingAltitude();
                int numOfEngines = plane.getNumberOfEngines();
                int passengerCapacity = plane.getPassengerCapacity();
                LandingGearConfig landingGearConfig = plane.getLandingGearConfiguration();

                String result = String.format(stringFormat, name, id, wingspan, cruisingAltitude, numOfEngines, passengerCapacity, landingGearConfig);

                return result;
            }
        }

        return "";
    }
}
