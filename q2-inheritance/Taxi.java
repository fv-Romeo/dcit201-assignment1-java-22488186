// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class Taxi extends Vehicle {
    private boolean airConditioned;

    public Taxi(String registrationNumber, double baseFare, boolean airConditioned) {
        super(registrationNumber, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean getAirConditioned(){
        return airConditioned;
    }

    @Override
    public double calculateFare(double km){
        if(airConditioned){
            return super.calculateFare(km) * 1.2;
        }
        else{
            return super.calculateFare(km);
        }

    }   

    @Override
    public String getDetails() {
        return super.getDetails() + String.format(" | Has A/C: %s", getAirConditioned());
    }
}
