// Fafanyo Romeo Vuvla 22488186 q3-polymorphism

public class HourlyEmployee extends Employee{
    private double hourlyrate;
    private int hoursworked;

    public HourlyEmployee(String name, String staffId, double hourlyrate, int hoursworked) {
        super(name, staffId, 0);
        this.hourlyrate = hourlyrate;
        this.hoursworked = hoursworked;

    }

    public int getHoursWorked(){
        return hoursworked;
    }

    @Override
    public double calculatePay() {
        if (hoursworked > 160) {
            return (hoursworked - 160) * (1.5 * hourlyrate) + 160 * hourlyrate;
        }
        else {
            return (hoursworked * hourlyrate);
        }
    }

    @Override
    public String getRole() {
        return "Hourly";
    }  
}
