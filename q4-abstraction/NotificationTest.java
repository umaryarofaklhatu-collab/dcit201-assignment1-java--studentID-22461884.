// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSmsMessage = "Reminder from DCIT 201: Assignment 1 is due this Friday at 11:59 PM on Sakai. "
                + "Make sure your GitHub repository is public, has at least five commits, includes a complete README.md, "
                + "and contains all four question folders.";

        service.add(new SmsNotification("0241234567", "Class moved to Room NNB 2."));
        service.add(new SmsNotification("0551112222", longSmsMessage));
        service.add(new EmailNotification("fakiha@ug.edu.gh", "Your lab results have been posted."));
        service.add(new PushNotification("tok_abc1234567", "New announcement in DCIT 201."));
        service.add(new EmailNotification("not-an-email", "This should fail validation."));

        System.out.println("Sending all notifications:");
        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost (valid notifications): GHS %.2f%n", totalCost);

        System.out.println("\nScheduling valid schedulable notifications:");
        service.scheduleAll("2026-12-30 09:00");
    }
}
