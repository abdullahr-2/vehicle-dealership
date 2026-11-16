## Before Reading
This project is a University of Calgary project made alongside 2 members:

Kian Natividad | kian.natividad@ucalgary.ca

Gabriel Garcia Zenteno | gabriel.garciazente@ucalgary.ca

### My Contributions
- Compare Statistics Function (both Java and Scenebuilder), including vehicle-selection validation and readable dropdown labels
- Top 3 Newest (both Java and Scenebuilder)
- Top 3 Oldest (both Java and Scenebuilder)
- Plane.java class
- Motorcycle.java class
- Initial implementation of Car.java and Truck.java, including type-specific fields and getters/setters
- Original Data.java inventory backend, including vehicle ID generation, storage, and add, edit, and delete operations
- Early model restructuring: renamed Data.java to Vehicle.java, extracted Car.java into a separate file, and updated menu and test references
- Wrote and expanded JUnit tests for vehicle creation, common and type-specific field editing, getters/setters, compareTo, equals, exported fields, and toString
- Project GUI designs
- Created UML diagrams for project documentation
- Documented test cases in an Excel spreadsheet for submission, including each test case, why it was needed, and supporting details
- Documentation for in-class check-ups
- README.md


## Vehicle Dealership Data Managing Project

## Description
This program manages data for a simulated Vehicle Dealership.
It allows users to store and organize multiple types of vehicles, including cars, motorcycles, trucks, and planes. For each vehicle, the program records details such as name, mileage, horsepower, manufacturing year, price, and type.

Users can add, edit, and delete vehicles at any time. The program also provides various output features, such as displaying all vehicles or a specific vehicle, identifying the top three vehicles based on mileage, price, or other numerical stats, and determining the newest or oldest vehicles in inventory.
Additionally, it allows users to compare two vehicles based on their stored data.

[//]: # (## Visuals)
<!--maybe add later -->

[//]: # (Depending on what you are making, it can be a good idea to include screenshots or even a video &#40;you'll frequently see GIFs rather than actual videos&#41;. Tools like ttygif can help, but check out Asciinema for a more sophisticated method.)

[//]: # (## Installation)

[//]: # (Within a particular ecosystem, there may be a common way of installing things, such as using Yarn, NuGet, or Homebrew. However, consider the possibility that whoever is reading your README is a novice and would like more guidance. Listing specific steps helps remove ambiguity and gets people to using your project as quickly as possible. If it only runs in a specific context like a particular programming language version or operating system or has dependencies that have to be installed manually, also add a Requirements subsection.)

## Running the Program
There are 2 ways to run this program:

### 1) Through IDE:
Open an IDE in the root project folder and run _src/main/java/CPSC233W26Project/GUI/DealershipApplication.java_
### 2) Through .jar file:
Open cmd/powershell in _{path_to_root_project_folder}/out/artifacts/CPSC233W26Project_ and run _java --module-path "C:\Program Files\Java\javafx-sdk-25.0.2\lib" --add-modules javafx.controls,javafx.fxml -jar CPSC233W26Project.jar_

## Usage
Running the program will bring you to the menu screen, where it is split up into 3 sections: 
- On the left is the section where you can select to add, edit, or remove a vehicle. If "Add Vehicle" is selected, the Add Vehicle window starts up, and you can add a vehicle with the basic and specific information that it has.
- The center section consists of the main vehicle list, where each of the vehicles added can be viewed, and edited or deleted when clicking on a specific vehicle row with the respective radio button selected on the left section. This center section also has a filter at the top to search by vehicle type.
- On the right is the section for output. It consists of a statistics box at the top that serves multiple purposes. If a vehicle row from the center section is hovered over, it shows the special information that the vehicle has. The section also consists of output buttons, where, when a specific button is clicked, the program will output the function of the button in the statistics field
  - The specific button, "Compare Statistics", opens a separate window with two sections. The left section comprises of two drop-down menu's, where the vehicles to compare is selected. Once you press the "Compare" button, the right section then lists the comparison between the two vehicles.

If you would like to load in a csv file containing vehicles, either drag-and-drop the file directly onto the application, or look towards the menu and go to File → Load, then select the csv file to load.

If you would like to save a csv file of the vehicles in the manager, look toward the menu and go to File → Save to save the file into the project directory, or use File → Save As to save the file to anywhere on the computer.

To view information about this project, look toward the menu and go to Help → About VehicleDealership.


## Authors and acknowledgment
Abdullah Rashid abdullah.rashid1@ucalgary.ca

Kian Natividad kian.natividad@ucalgary.ca

Gabriel Garcia Zenteno gabriel.garciazente@ucalgary.ca

To view information about this project, look toward the menu and go to Help → About VehicleDealership.

## Project status
Completed
