// Fafanyo Romeo Vuvla 22488186 q1-encapsulation
public class MoMoWallet {
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.00;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        this.ownerName = ownerName;
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
            throw new IllegalArgumentException("Invalid phoneNumber");
        }
        this.phoneNumber = phoneNumber;
        if (pin == null || !pin.matches("[0-9]\\d{3}")) {
            throw new IllegalArgumentException("Invalid pin");
        }
        this.pin = pin;
    }
}