// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 4 (Abstraction)

public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        if (recipient == null || message == null) {
            throw new IllegalArgumentException("Recipient and message cannot be null.");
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
        if (isValidRecipient() == false) {
            return "FAILED: invalid recipient \"" + recipient + "\" for " + getChannel();
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return "[" + getChannel() + "] To: " + recipient + " | Message: " + preview + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}