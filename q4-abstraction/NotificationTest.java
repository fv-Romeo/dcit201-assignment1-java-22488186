// Fafanyo Romeo Vuvla 22488186 q4-abstraction


public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // 1. Valid SMS notification
        Notification sms = new SmsNotification(
                "0241234567",
                "Your examination timetable has been released."
        );

        // 2. Valid Email notification
        Notification email = new EmailNotification(
                "student@ug.edu.gh",
                "Your course registration has been successfully completed."
        );

        // 3. Valid Push notification
        Notification push = new PushNotification(
                "tok_1234567890",
                "You have received a new announcement."
        );

        // 4. Invalid SMS notification
        Notification invalidSms = new SmsNotification(
                "12345",
                "This notification has an invalid phone number."
        );

        // 5. SMS longer than 160 characters
        Notification longSms = new SmsNotification(
                "0201234567",
                "Dear student, this is an important faculty announcement. "
                + "Please ensure that you attend the upcoming departmental "
                + "meeting and bring all the necessary documents. "
                + "Your attendance is very important."
        );

        // Add all notifications to the service
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        double totalCost = service.sendAll();

        // Print total cost
        System.out.printf(
                "\nTotal Notification Cost: GHS %.2f%n",
                totalCost
        );

        // Schedule eligible notifications
        service.scheduleAll("2026-12-28 09:00");
    }
}
