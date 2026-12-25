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

    public boolean deposit(double amount) {
        if(amount > 0) {
            transactionCount += 1;
            balance += amount;
            return true;
        }
        else {
            return false;
        }
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        else {
            balance -= amount;
            transactionCount += 1;
            withdrawnToday += amount;
            return true;
        }
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        else {
            if (this.withdraw(amount, pin)) {
                to.deposit(amount);
                return true;
            } 
            else{
                return false;
            }     
        }
    }

    public boolean changePin(String oldPin, String newPin) {
        if (this.pin.equals(oldPin) && newPin != null && newPin.matches("[0-9]\\d{3}")) {
            this.pin = newPin;
            return true;
        }
        else {
            return false;
        }
    }

    public String getOwnerName(){
        return ownerName;
    }

    public String getPhoneNumber(){
        return phoneNumber;    
    }

    public double getBalance(){
        return balance;
    }

    public int getTransactionCount(){
        return transactionCount;
    }

    public String getMaskedPhone(){
        return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7,10);
    }

    @Override
    public String toString() {
       return String.format("%s (%s): GHS %.2f", getOwnerName(), getMaskedPhone(), getBalance());
    }

}