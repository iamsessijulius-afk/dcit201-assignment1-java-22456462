// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 3: Polymorphism (Staff Payroll)

public class Payroll {

    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay(); // each object works out its own pay
        }
        return total;
    }

    // Default bonus: 10% of pay
    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    // Overloaded version: percent is a whole-number percentage, e.g. 15 means 15%
    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        // Pattern matching: if the test is true, h (or c) is ready to use without a cast
        if (e instanceof HourlyEmployee h) {
            return h.getName() + " worked " + h.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee c) {
            return c.getName() + String.format(" sold GHS %.2f", c.getSales());
        } else {
            return e.getName() + " is on a fixed amount";
        }
    }
}
