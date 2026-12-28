// Fafanyo Romeo Vuvla 22488186 q4-abstraction


import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications;

    public NotificationService() {
        notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0.0;

        System.out.println("\n===== SENDING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable) {

                Schedulable schedulable = (Schedulable) notification;

                if (notification.isValidRecipient()) {
                    System.out.println(
                            schedulable.schedule(dateTime)
                    );
                }
            }
        }
    }
}