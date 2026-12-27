// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 4 (Abstraction)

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
        String address = getRecipient();
        int at = address.indexOf('@');
        if (at <= 0) {
            return false;
        }
        int dot = address.indexOf('.', at);
        if (dot > at + 1 && address.endsWith(".") == false) {
            return true;
        }
        return false;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}