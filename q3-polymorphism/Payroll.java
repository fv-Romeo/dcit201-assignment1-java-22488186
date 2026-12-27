// Fafanyo Romeo Vuvla 22488186 q3-polymorphism

public class Payroll {
    public static double totalPayroll(Employee [] staff) {
        double total = 0;
        for (Employee e : staff) {
            total += e.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return 0.1 * e.calculatePay();
    }

    public static double calculateBonus(Employee e, double percent) {
        return percent/100 * e.calculatePay();
    }

    public static String describe(Employee e) {
        if (e instanceof HourlyEmployee h) {
            return String.format("This employee worked for %s hours ", h.getHoursWorked());

        } else if (e instanceof CommissionEmployee c) {
            return String.format("This employee sold goods worth %.2f ", c.getSalesTotal());
        }
        return "This employee is on a fixed amount";
    } 
}
