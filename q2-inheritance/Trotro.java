// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class Trotro extends Vehicle {
    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute(){
        return route;
    }

    @Override
    public double calculateFare(double km){
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails(){
        return String.format("Reg: %s | Capacity: %s | Route: %s", getRegistrationNumber(), getCapacity(), getRoute());
    }

    
}
