// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 4 (Abstraction)

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Lectures resume on Monday at 8am."));
        service.add(new EmailNotification("student@st.ug.edu.gh", "Your timetable has been updated on the portal."));
        service.add(new PushNotification("tok_abc123xyz789", "Quiz starts in 10 minutes."));

        service.add(new SmsNotification("12345", "This SMS has a bad number."));
        service.add(new EmailNotification("not-an-email", "This email has a bad address."));
        service.add(new PushNotification("tok_short", "This push has a bad token."));

        String part = "Reminder: please complete your course registration before the deadline. ";
        String longMessage = part + part + part;
        service.add(new SmsNotification("0551112222", longMessage));

        System.out.println("--- sendAll() ---");
        double total = service.sendAll();
        System.out.println("");
        System.out.println("Total cost of valid notifications: GHS " + String.format("%.2f", total));

        System.out.println("");
        System.out.println("--- scheduleAll() ---");
        int scheduled = service.scheduleAll("2026-12-25 09:00");
        System.out.println("Scheduled: " + scheduled);
    }
}