// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class IntercityBus extends Vehicle {
    private String company;
    
    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany(){
        return company;
    }

    @Override
    public String getDetails(){
        return super.getDetails() + String.format(" | Company: %s", getCompany());
    }  
}
