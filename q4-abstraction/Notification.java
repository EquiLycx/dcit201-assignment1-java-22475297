// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q4

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (message == null) {
            throw new IllegalArgumentException("Message cannot be null.");
        }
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
            return String.format("[%s] FAILED: invalid recipient '%s'", getChannel(), recipient);
        }
        String preview = message.length() > 30 ? message.substring(0, 30) + "..." : message;
        return String.format("[%s] Sent to %s | \"%s\" | Cost: GHS %.2f", getChannel(), recipient, preview, getCost());
    }
}
