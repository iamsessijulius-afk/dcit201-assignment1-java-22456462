// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 2: Inheritance (Transport Fares)

public class IntercityBus extends Vehicle {
    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is not overridden, so the Vehicle version is inherited

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}
