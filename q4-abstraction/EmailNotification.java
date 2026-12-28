// Fafanyo Romeo Vuvla 22488186 q4-abstraction


public class EmailNotification extends Notification implements Schedulable {

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String email = getRecipient();

        int atPosition = email.indexOf('@');

        return atPosition > 0
                && email.indexOf('.', atPosition) > atPosition + 1
                && email.indexOf('.', atPosition) < email.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!isValidRecipient()) {
            return "Email scheduling failed: Invalid recipient.";
        }

        return "Email scheduled for " + getRecipient()
                + " at " + dateTime;
    }
}