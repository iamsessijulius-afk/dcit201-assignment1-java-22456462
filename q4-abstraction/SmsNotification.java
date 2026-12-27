// Name: Julius Epiphane Sessi
// Student ID: 22456462
// Question 4: Abstraction (Student Notification Service)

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
        return getRecipient().matches("0\\d{9}"); // 0 followed by 9 digits
    }

    @Override
    public double getCost() {
        // Divide by 160.0 (not 160) to keep the decimals, then round up
        double parts = Math.ceil(getMessage().length() / 160.0);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + getRecipient() + " scheduled for " + dateTime;
    }
}
