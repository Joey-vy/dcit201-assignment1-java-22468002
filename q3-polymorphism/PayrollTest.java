// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 3 (Polymorphism)

public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = new Employee[4];
        staff[0] = new Employee("Esi Owusu", "S001", 4500.00);
        staff[1] = new HourlyEmployee("Yaw Asare", "H002", 20.00, 180);
        staff[2] = new CommissionEmployee("Abena Darko", "C003", 2000.00, 30000.00, 0.05);
        staff[3] = new Intern("Kwame Nkrumah Jr", "I004");

        System.out.println("--- Staff ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(staff[i].toString());
        }

        System.out.println("");
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));

        System.out.println("");
        System.out.println("--- Bonus for " + staff[0].getName() + " ---");
        System.out.println("Default bonus (10%): GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus at 15%: GHS " + String.format("%.2f", Payroll.calculateBonus(staff[0], 15)));

        System.out.println("");
        System.out.println("--- describe() ---");
        for (int i = 0; i < staff.length; i++) {
            System.out.println(Payroll.describe(staff[i]));
        }
    }
}