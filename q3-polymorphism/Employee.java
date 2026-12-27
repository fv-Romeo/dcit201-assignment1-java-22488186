// Fafanyo Romeo Vuvla 22488186 q3-polymorphism

public class Employee {
    private String name;
    private String staffId;
    private double monthlySalary;

    public Employee(String name, String staffId, double monthlySalary){
        this.name = name;
        this.staffId = staffId;
        this.monthlySalary = monthlySalary;
    }

    public String getName() {
        return name;
    }

    public String getStaffId() {
        return staffId;
    }

    public double calculatePay() {
        return monthlySalary;
    }

    public String getRole() {
        return "Salaried";
    }

    @Override
    public String toString() {
        return String.format("Staff Id: %s | Staff Name: %s | Role: %s | Staff Pay: %.2f", getStaffId(), getName(), getRole(), calculatePay());    
    }    
}