// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Vehicle("GR-1234-24", 15, 5.0),
            new Trotro("GR-2041-23", 15, 4.0, "Circle - Legon"),
            new Taxi("GW-8821-24", 10.0, true),
            new IntercityBus("GT-5510-22", 50, 25.0, "STC"),
            new VipBus("GR-9901-25", 42, 35.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle vehicle : fleet) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare (%.0f km): %.2f%n%n", distanceKm, vehicle.calculateFare(distanceKm));
        }
    }
}

