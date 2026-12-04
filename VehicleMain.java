
class Vehicle {

    private int id;
    private String brand;
    private double rentPerDay;
    private boolean available;

    public Vehicle(int id, String brand, double rentPerDay) {
        this.id = id;
        this.brand = brand;
        this.rentPerDay = rentPerDay;
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void displayDetails() {
        System.out.println("Vehicle ID: " + id);
        System.out.println("Brand: " + brand);
        System.out.println("Rent per Day: Rs." + rentPerDay);
        System.out.println("Available: " + (available ? "Yes" : "No"));
    }
}

class Car extends Vehicle {

    public Car(int id, String brand, double rentPerDay) {
        super(id, brand, rentPerDay);
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- CAR DETAILS ---");
        super.displayDetails();
    }
}

class Bike extends Vehicle {

    public Bike(int id, String brand, double rentPerDay) {
        super(id, brand, rentPerDay);
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- BIKE DETAILS ---");
        super.displayDetails();
    }
}

class Customer {

    private String name;

    public Customer(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class RentalSystem {

    private Vehicle[] vehicles = {
        new Car(1, "Toyota", 2000),
        new Car(2, "Honda", 1800),
        new Bike(3, "Royal Enfield", 800),
        new Bike(4, "Yamaha", 500)
    };

    public void displayVehicles() {

        System.out.println("\n--- AVAILABLE VEHICLES ---");

        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                v.displayDetails();
            }
        }
    }

    public void rentVehicle(int id, Customer customer, int days) {

        if (days <= 0) {
            System.out.println("Invalid rental days!");
            return;
        }

        for (Vehicle v : vehicles) {

            if (v.getId() == id) {

                if (v.isAvailable()) {

                    double total = v.getRentPerDay() * days;

                    v.setAvailable(false);

                    System.out.println("\nVehicle rented successfully!");
                    System.out.println("Customer: " + customer.getName());
                    System.out.println("Vehicle: " + v.getBrand());
                    System.out.println("Total Rent: Rs." + total);

                } else {
                    System.out.println("Vehicle is already rented!");
                }

                return;
            }
        }

        System.out.println("Vehicle not found!");
    }

    public void returnVehicle(int id) {

        for (Vehicle v : vehicles) {

            if (v.getId() == id) {

                if (!v.isAvailable()) {
                    v.setAvailable(true);
                    System.out.println("Vehicle returned successfully!");
                } else {
                    System.out.println("Vehicle was not rented!");
                }

                return;
            }
        }

        System.out.println("Vehicle not found!");
    }
}

public class VehicleMain {

    public static void main(String[] args) {

        RentalSystem system = new RentalSystem();

        Customer customer = new Customer("Ajith");

        System.out.println("===== VEHICLE RENTAL SYSTEM =====");

        system.displayVehicles();

        system.rentVehicle(1, customer, 3);

        system.displayVehicles();

        system.returnVehicle(1);

        system.displayVehicles();
    }
}
