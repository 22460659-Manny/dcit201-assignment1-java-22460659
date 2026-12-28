
public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        service.add(new SmsNotification(
                "0241234567",
                "Your examination timetable is now available."
        ));

        service.add(new EmailNotification(
                "student@gmail.com",
                "Your registration has been completed successfully."
        ));

        service.add(new PushNotification(
                "tok_123456789",
                "You have received a new faculty announcement."
        ));

        service.add(new SmsNotification(
                "1234567890",
                "This SMS has an invalid phone number."
        ));

        service.add(new SmsNotification(
                "0209876543",
                "This is a very long SMS message designed to exceed one hundred and sixty characters so that we can test whether the notification system correctly charges for every block of one hundred and sixty characters."
        ));

        System.out.println("===== SENDING NOTIFICATIONS =====");

        double totalCost = service.sendAll();

        System.out.println("\nTotal Notification Cost: GHS " + totalCost);

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        service.scheduleAll("2026-12-30 10:00 AM");
    }
}
