// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 3: Polymorphism (Staff Payroll) - test program

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Abena Osei", "S001", 4500),
            new HourlyEmployee("Kwame Asante", "H002", 20, 170), // 10 extra hours
            new CommissionEmployee("Efua Quaye", "C003", 2000, 30000, 0.05),
            new Intern("Yaw Darko", "I004")
        };

        System.out.println("--- Staff ---");
        for (Employee e : staff) {
            System.out.println(e); // println calls toString()
        }

        System.out.println("--- Total payroll ---");
        System.out.printf("GHS %.2f%n", Payroll.totalPayroll(staff));

        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.printf("Default 10%%: GHS %.2f%n", Payroll.calculateBonus(staff[0]));
        System.out.printf("At 15%%: GHS %.2f%n", Payroll.calculateBonus(staff[0], 15));

        System.out.println("--- Descriptions ---");
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}
