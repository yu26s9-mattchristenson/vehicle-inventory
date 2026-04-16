package com.pluralsight;

import com.pluralsight.models.Vehicle;
import com.pluralsight.ui.Console;

public class Main {

    public static void main(){

        Vehicle[] vehicles = new Vehicle[20];

        int numberOfVehicles;

        vehicles[0] = new Vehicle(101121, "Ford Explorer", "Red", 45000, 13500);
        vehicles[1] = new Vehicle(101122, "Toyota Camry", "Blue", 60000, 11000);
        vehicles[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        vehicles[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        vehicles[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        vehicles[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);

        numberOfVehicles = 6;

        String prompt = """

What do you want to do?
1 - List all vehicles
2 - Search by make/model
3 - Search by price range
4 - Search by color
5 - Add a vehicle
6 - Quit
Enter your command: """;

      int command;

        do{
            command = Console.promptForInt(prompt);

            switch (command){
                case 1: //1 - List all vehicles
                    listAllVehicles(vehicles, numberOfVehicles);
                    break;
                case 2: //2 - Search by make/model
                    findVehiclesByMakeModel();
                    break;
                case 3: //3 - Search by price range
                    findVehiclesByPriceRange();
                    break;
                case 4: //4 - Search by color
                    findVehiclesByColor();
                    break;
                case 5: //5 - Add a vehicle
                    addVehicle();
                    break;
                case 6: //6 - Quit
                    // do nothing, loop will quite.
                    break;
                default:
                    System.out.println("Invalid Command!  Please try again.");
                    break;

            }

        } while (command != 6);

        System.out.println("Goodbye!");




    }

    private static void listAllVehicles(Vehicle[] vehicles, int numberOfVehicles) {
        System.out.println("List Vehicles");
        displayVehicles(vehicles, numberOfVehicles);


    }

    private static void displayVehicles(Vehicle[] vehicles, int numberOfVehicles){

        System.out.println("Vehicle ID   Make / Model        Color       Mileage        Price");
        for(int i = 0; i < numberOfVehicles; i++){
            Vehicle v = vehicles[i];
            System.out.printf("%10d %-20s %-10s %10d %14.2f\n",
                    v.getVehicleId(),
                    v.getMakeModel(),
                    v.getColor(),
                    v.getOdometerReading(),
                    v.getPrice());
        }



    }

    private static void findVehiclesByMakeModel() {
        System.out.println("Search by Make Model");
        //todo
    }

    private static void findVehiclesByPriceRange() {
        System.out.println("Search by Price");
        //todo
    }

    private static void findVehiclesByColor() {
        System.out.println("Search by Color");
        //todo
    }

    private static void addVehicle() {
        System.out.println("Add Vehicle");
        //todo
    }


}
