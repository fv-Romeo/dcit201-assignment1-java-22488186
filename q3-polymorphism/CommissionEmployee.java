// Fafanyo Romeo Vuvla 22488186 q3-polymorphism

public class CommissionEmployee extends Employee{
    private double salesTotal;
    private double commissionRate;

    public CommissionEmployee(String name, String staffId, double baseSalary, double salesTotal, double commissionRate) {
        super(name, staffId, baseSalary);
        this.salesTotal = salesTotal;
        this.commissionRate = commissionRate;
    }
    
    public double getSalesTotal(){
        return salesTotal;
    }

    @Override
    public String getRole(){
        return "Commission";
    }

    @Override
    public double calculatePay(){
        return super.calculatePay() + salesTotal * commissionRate;
    }
    
}
