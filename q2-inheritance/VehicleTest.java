// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 2: Inheritance (Transport Fares) - test program

public class VehicleTest {
    public static void main(String[] args) {
        double km = 20;

        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new Taxi("GT-9012-22", 10.00, false),
            new IntercityBus("AS-3456-24", 50, 40.00, "STC"),
            new VipBus("GW-7890-25", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("   Fare for %.0f km: GHS %.2f%n", km, v.calculateFare(km));
        }

        // The inherited getters also work on a subclass object
        IntercityBus bus = new IntercityBus("AS-3456-24", 50, 40.00, "STC");
        System.out.println("Getters: " + bus.getRegistrationNumber() + ", "
                + bus.getCapacity() + " seats, " + bus.getCompany());
    }
}
