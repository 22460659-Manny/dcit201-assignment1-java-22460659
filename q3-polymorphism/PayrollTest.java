
public class PayrollTest {

    public static void main(String[] args) {

        Employee[] staff = {
            new Employee("Ama Mensah", "ST001", 5000),
            new HourlyEmployee("Kofi Boateng", "ST002", 30, 180),
            new CommissionEmployee("Akua Owusu", "ST003", 2000, 10000, 0.05),
            new Intern("Yaw Asante", "ST004")
        };

        System.out.println("===== STAFF PAYROLL =====");

        for (Employee e : staff) {
            System.out.println(e);
        }

        System.out.println("\nTotal Payroll: GHS "
                + Payroll.totalPayroll(staff));

        System.out.println("\n10% Bonus for Ama: GHS "
                + Payroll.calculateBonus(staff[0]));

        System.out.println("20% Bonus for Ama: GHS "
                + Payroll.calculateBonus(staff[0], 20));

        System.out.println("\n===== EMPLOYEE DESCRIPTIONS =====");

        for (Employee e : staff) {
            Payroll.describe(e);
        }
    }
}
