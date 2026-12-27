// Fafanyo Romeo Vuvla 22488186 q2-inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle [] vehicles = {
        new Trotro("GH-7324-26", 16, 15.0, "Abokobi"),
        new Taxi("GH-1324-26", 30.0, true),
        new IntercityBus("GH-7344-26", 32, 25, "Rick Travel and Tour"),
        new VipBus("GH-5468-26", 64, 50, "Transport Co", false)
    };

    for (Vehicle v : vehicles) {
        System.out.println(v.getDetails());
        System.out.println(String.format("Fare for vehicle: %.2f", v.calculateFare(20)));
    }
    }   
}
