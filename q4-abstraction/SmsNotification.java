// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q4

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
        return r != null && r.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        int len = getMessage().length();
        int chunks = len == 0 ? 1 : (int) Math.ceil(len / 160.0);
        return chunks * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Scheduled SMS to %s for %s", getRecipient(), dateTime);
    }
}

