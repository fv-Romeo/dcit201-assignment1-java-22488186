// Fafanyo Romeo Vuvla 22488186 q3-polymorphism

public class PayrollTest {
    public static void main(String[] args) {
        Employee [] employees = {
            new Employee("Hamzah Robinson", "22455698", 4500.0),
            new HourlyEmployee("Maya Nelson", "22455191", 15.00, 175),
            new CommissionEmployee("Blay Jackson", "22445191", 1000.00, 5000.0, 0.02),
            new Intern("Fafanyo Romeo Vuvla", "22488186")
        };

        for (Employee e : employees) {
            System.out.println(e);
            System.out.println(Payroll.describe(e));
        }
    
        System.out.println("Total payroll is GHS " + Payroll.totalPayroll(employees));
        System.out.println(Payroll.calculateBonus(employees[0]));
        System.out.println(Payroll.calculateBonus(employees[0], 50.0));
    }
    
}
