// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q3

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Seyab Desmond", "STF-010", 4500.0),
            new HourlyEmployee("Jude Osei", "STF-002", 35.0, 175.0),
            new CommissionEmployee("Rebecca Asante", "STF-060", 2000.0, 15000.0, 0.08),
            new Intern("Joel Appiah", "INT-004")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[0];
        System.out.printf("Bonus (default 10%%) for %s: GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus (15%%) for %s: GHS %.2f%n%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
    }
}

