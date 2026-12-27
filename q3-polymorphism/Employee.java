// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 3: Polymorphism (Staff Payroll)

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary) {
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        // Calls the methods, not the fields, so each subclass shows its own role and pay
        return String.format("%s | %s | %s | GHS %.2f", staffId, name, getRole(), calculatePay());
    }
}
