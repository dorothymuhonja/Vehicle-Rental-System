
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;




interface Vehicle {
    String getMake();
    String getModel();
    int getYear();

    
    Map<String, Object> toDictionary();
}

interface CarVehicle {
    int getNumDoors();
    void setNumDoors(int doors);
    String getFuelType();
    void setFuelType(String fuelType);
}

interface MotorVehicle {
    int getNumWheels();
    void setNumWheels(int wheels);
    String getType();
    void setType(String type);
}

interface TruckVehicle {
    double getCargoCapacity();
    void setCargoCapacity(double capacity);
    String getTransmissionType();
    void setTransmissionType(String transmissionType);
}


class Car implements Vehicle, CarVehicle {
    private final String make;
    private final String model;
    private final int year;
    private int numDoors;
    private String fuelType;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    @Override public String getMake() {return make;}
    @Override public String getModel() {return model;}
    @Override public int getYear() {return year;}

    @Override public int getNumDoors() {return numDoors;}
    @Override public void setNumDoors(int doors) {this.numDoors = doors;}

    @Override public String getFuelType() {return fuelType;}
    @Override public void setFuelType(String fuelType) {this.fuelType = fuelType;}

    @Override
    public Map<String, Object> toDictionary() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("Type", "Car");
        map.put("Make", make);
        map.put("Model", model);
        map.put("Year", year);
        map.put("Doors", numDoors);
        map.put("Fuel", fuelType);

        return map;
    }
}

class Motorcycle implements Vehicle, MotorVehicle {
    private String make;
    private String model;
    private int year;
    private int numWheels;
    private String type;

    public Motorcycle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    @Override public String getMake() {return make;}
    @Override public String getModel() {return model;}
    @Override public int getYear() {return year;}

    @Override public int getNumWheels() {return numWheels;}
    @Override public void setNumWheels(int wheels) {this.numWheels = wheels;}

    @Override public String getType() {return type;}
    @Override public void setType(String type) {this.type = type;}

    @Override
    public Map<String, Object> toDictionary() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("Type", "Motorcycle");
        map.put("Make", make);
        map.put("Model", model);
        map.put("Year", year);
        map.put("Wheels", numWheels);
        map.put("Style", type);
        return map;
    }

}

class Truck implements Vehicle, TruckVehicle {
    private String make;
    private String model;
    private int year;
    private double cargoCapacity;
    private String transmissionType;

    public Truck(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    @Override public String getMake() {return make;}
    @Override public String getModel() {return model;}
    @Override public int getYear() {return year;}

    @Override public double getCargoCapacity() {return cargoCapacity;}
    @Override public void setCargoCapacity(double capacity) {this.cargoCapacity = capacity;}

    @Override public String getTransmissionType() {return transmissionType;}
    @Override public void setTransmissionType(String transmissionType) {this.transmissionType = transmissionType;}

    @Override
    public Map<String, Object> toDictionary() {
        Map<String, Object> map = new LinkedHashMap<>();
        map.put("Type", "Truck");
        map.put("Make", make);
        map.put("Model", model);
        map.put("Year", year);
        map.put("Capacity (Tons)", cargoCapacity);
        map.put("Transmission", transmissionType);
        return map;
    }


}

public class VehicleRentalSystem {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Vehicle> inventory = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("=== Vehicle Rental Agency Management System ===");
        boolean running = true;

        while (running) {
            System.out.println("\n1. Register New Car");
            System.out.println("2. Register New Motorcycle");
            System.out.println("3. Register New Truck");
            System.out.println("4. View Registerd Vehicles");
            System.out.println("5. Exit System");
            System.out.println("Please enter your choice (1-5): ");

            int choice = readIntChecked();

            switch (choice) {
                case 1:
                    createCar();
                    break;
                case 2:
                    createMotorcycle();
                    break;
                case 3:
                    createTruck();
                    break;
                case 4:
                    showInventory();
                    break;
                case 5:
                    running = false;
                    System.out.println("System closed. Thank you!");
                    break;
                default:
                    System.out.println("Invalid entry. Please pick from 1-5.");
            }

            
        }

    
    }

    private static String[] captureBaseInput() {
        System.out.print("Enter Make: ");
        String make = scanner.nextLine().trim();
        System.out.print("Enter Model: ");
        String model = scanner.nextLine().trim();

        String[] details = new String[2];
        details[0] = make;
        details[1] = model;
        return details;
    }

    private static int captureYear() {
        while (true) { 
            System.out.print("Enter Production Year: ");
            int year = readIntChecked();
            if (year >= 1886 && year <= 2027) {
                return year;

            }
            System.out.println("Error: The year must be between 1886 and 2027.");
        }
    }

    private static String matchValidOptions(String label, List<String> legalChoices) {
        while (true) { 
           System.out.print("Enter " + label + " " + legalChoices + ": ");
           String input = scanner.nextLine().trim().toLowerCase();
           
           if (legalChoices.contains(input)) {
            return input;
           }
           System.out.println("Invalid option. Please input an allowed choice from the list");

        }
    }

    private static int readIntChecked() {
        while (true) { 
            try {
               int value = scanner.nextInt();
               scanner.nextLine();
               return value; 
            } catch (InputMismatchException e) {
                System.out.print("Input Error! Please enter a whole number: ");
                scanner.nextLine();
            }
        }
    }

    private static double readDoubleChecked() {
        while (true) { 
            try {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
           
            } catch (InputMismatchException e) {
                System.out.print("Input Error! Please enter a decimal number: ");
                scanner.nextLine();

            }

        }
    }

    private static void createCar() {
        String[] basicData = captureBaseInput();
        int productionYear = captureYear();
        Car car = new Car(basicData[0], basicData[1], productionYear);

        System.out.print("Enter Number of Doors: ");
        car.setNumDoors(readIntChecked());

        car.setFuelType(matchValidOptions("Fuel Variant", List.of("petrol", "diesel", "electricity")));

        inventory.add(car);
        System.out.println("Car registered successfully.");

    }

    private static void createMotorcycle() {
        String[] basicData = captureBaseInput();
        int productionYear = captureYear();
        Motorcycle moto = new Motorcycle(basicData[0], basicData[1], productionYear);

        System.out.print("Enter Number of Wheels: ");
        moto.setNumWheels(readIntChecked());

        moto.setType(matchValidOptions("Motorcycle Class", List.of("sport", "cruiser", "off-road")));

        inventory.add(moto);
        System.out.println("Motorcycle registered successfully.");
    }

    private static void createTruck() {
        String[] basicData = captureBaseInput();
        int productionYear = captureYear();
        Truck truck = new Truck(basicData[0], basicData[1], productionYear);

        System.out.print("Enter Cargo Capacity (Tons): ");
        truck.setCargoCapacity(readDoubleChecked());

        truck.setTransmissionType(matchValidOptions("Transmission Configuration", List.of("manual", "automatic")));

        inventory.add(truck);
        System.out.println("Truck registered successfully.");
    }

    private static void showInventory() {
        System.out.println("\n=== CURRENT VEHICLE INVENTORY ===");
        if(inventory.isEmpty()) {
            System.out.println("No vehicles found in the inventory registry.");
            return;
        }

        int index = 1;
        for (Vehicle vehicle : inventory) {
            Map<String, Object> dataDictionary = vehicle.toDictionary();
            String printOutput = "";

            for (Map.Entry<String, Object> entry : dataDictionary.entrySet()) {
                if (!printOutput.equals("")) {
                    printOutput += " | ";
                }
                printOutput += entry.getKey() + ": " + entry.getValue();
            } 

            System.out.println("[" + index + "]" + printOutput);
            index++;
        }
    }
}