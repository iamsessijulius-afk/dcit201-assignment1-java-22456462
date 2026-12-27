// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 3: Polymorphism (Staff Payroll)

public class CommissionEmployee extends Employee {
    private double sales;
    private double commissionRate; // for example 0.05 means 5%

    public CommissionEmployee(String name, String staffId, double baseSalary, double sales, double commissionRate) {
        super(name, staffId, baseSalary);
        this.sales = sales;
        this.commissionRate = commissionRate;
    }

    public double getSales() {
        return sales;
    }

    @Override
    public double calculatePay() {
        return super.calculatePay() + sales * commissionRate;
    }

    @Override
    public String getRole() {
        return "Commission";
    }
}
