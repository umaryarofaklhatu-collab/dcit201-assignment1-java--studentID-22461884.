// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 4: Abstraction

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
        String r = getRecipient();
        return r != null && r.matches("^0\\d{9}$");
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        if (len == 0) {
            return 0.0;
        }
        int segments = (int) Math.ceil(len / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("[SMS] Scheduled for %s -> %s", dateTime, getRecipient());
    }
}
