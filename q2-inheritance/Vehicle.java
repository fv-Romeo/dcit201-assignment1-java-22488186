// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class Vehicle {
    private final String registrationNumber;
    private final int capacity;
    protected double baseFare;
    public static final double RATE_PER_KM = 1.50;

    public Vehicle(String registrationNumber, int capacity, double baseFare) {
        this.registrationNumber = registrationNumber;
        this.capacity = capacity;
        this.baseFare = baseFare;
    }

    public final String getRegistrationNumber(){
        return registrationNumber;
    }
     
    public int getCapacity(){
        return capacity;
    }

    public double calculateFare(double km){
        return baseFare + RATE_PER_KM * km;
    }

    public String getDetails(){
        return String.format("Reg: %s | Capacity: %s", getRegistrationNumber(), getCapacity());
    }
    
    
}
