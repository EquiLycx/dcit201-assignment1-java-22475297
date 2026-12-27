// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q4

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsBody = "Reminder: DCIT 201 mid-semester exam seating arrangements have been " + "published on the department notice board. Please arrive 20 minutes early with " + "your student ID card and pens.";

        service.add(new SmsNotification("0244274648", longSmsBody));
        service.add(new SmsNotification("37654", "Invalid SMS test"));
        service.add(new EmailNotification("sdesmond@ug.edu.gh", "Lab 4 submission deadline is Friday."));
        service.add(new PushNotification("tok_9876543210", "New announcement in DCIT 201."));

        double totalCost = service.sendAll();
        System.out.printf("Total Cost (valid notifications): GHS %.2f%n%n", totalCost);

        service.scheduleAll("2026-12-28 08:30");
    }
}
