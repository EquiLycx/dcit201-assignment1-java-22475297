// Seyab Desmond, 22475297, DCIT 201, Assignment 1, Q4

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
        String r = getRecipient();
        if (r == null) {
            return false;
        }
        int at = r.indexOf('@');
        if (at <= 0) {
            return false;
        }
        return r.indexOf('.', at + 1) > at + 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return String.format("Scheduled Email to %s for %s", getRecipient(), dateTime);
    }
}

