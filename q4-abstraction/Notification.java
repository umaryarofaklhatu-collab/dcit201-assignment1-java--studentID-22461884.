// Name: Umar Fakihatu Yaro | Student ID: 22461884 | Question 4: Abstraction

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return String.format("FAILED [%s] Invalid recipient: %s", getChannel(), recipient);
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("[%s] To: %s | Message: \"%s\" | Cost: GHS %.2f",
                getChannel(), recipient, preview, getCost());
    }
}
