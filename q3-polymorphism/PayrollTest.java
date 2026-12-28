// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 3: Polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Kofi Mensah", "STF-001", 4500.0),
            new HourlyEmployee("Abena Osei", "STF-002", 25.0, 175.0),
            new CommissionEmployee("Yaw Asante", "STF-003", 2000.0, 15000.0, 0.08),
            new Intern("Esi Owusu", "INT-004")
        };

        System.out.println("Staff Payroll:");
        for (Employee e : staff) {
            System.out.println("  " + e);
        }

        System.out.printf("%nTotal Payroll: GHS %.2f%n", Payroll.totalPayroll(staff));

        Employee sample = staff[2];
        System.out.printf("%nBonus for %s (default 10%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample));
        System.out.printf("Bonus for %s (15%%): GHS %.2f%n",
                sample.getName(), Payroll.calculateBonus(sample, 15.0));

        System.out.println("\nEmployee Descriptions:");
        for (Employee e : staff) {
            System.out.println("  " + Payroll.describe(e));
        }
    }
}
