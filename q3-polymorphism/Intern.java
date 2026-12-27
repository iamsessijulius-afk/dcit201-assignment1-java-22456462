// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 3: Polymorphism (Staff Payroll)

public class Intern extends Employee {
    private static final double STIPEND = 1200.0;

    public Intern(String name, String staffId) {
        super(name, staffId, STIPEND); // the inherited calculatePay() returns this
    }

    @Override
    public String getRole() {
        return "Intern";
    }
}
