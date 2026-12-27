// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class VipBus extends IntercityBus {
    private boolean hasWifi;
    

    public VipBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi){
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean getHasWifi(){
        return hasWifi;
    }


    @Override
    public double calculateFare(double km){
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + String.format(" | Has Wifi: %s", getHasWifi());
    }
}
