// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 4: Abstraction (Student Notification Service)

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

    // Each channel must supply its own version of these
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // final: the steps for sending are the same for every channel
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return String.format("%s to %s: %s (GHS %.2f)", getChannel(), recipient, preview, getCost());
    }
}
