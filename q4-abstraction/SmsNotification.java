// Fafanyo Romeo Vuvla 22488186 q4-abstraction


public class SmsNotification extends Notification implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int length = getMessage().length();

        int parts = (int) Math.ceil(length / 160.0);

        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "SMS scheduling failed: Invalid recipient.";
        }

        return "SMS scheduled for " + getRecipient()
                + " at " + dateTime;
    }
}