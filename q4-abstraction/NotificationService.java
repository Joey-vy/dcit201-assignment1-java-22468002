// Name: Nortey Joseph Nii Yeboah | Student ID: 22468002 | Question 4 (Abstraction)

import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private List<Notification> notifications = new ArrayList<Notification>();

    public void add(Notification n) {
        notifications.add(n);
    }

    public double sendAll() {
        double total = 0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            System.out.println(n.send());
            if (n.isValidRecipient() == true) {
                total = total + n.getCost();
            }
        }
        return total;
    }

    public int scheduleAll(String dateTime) {
        int count = 0;
        for (int i = 0; i < notifications.size(); i++) {
            Notification n = notifications.get(i);
            if (n.isValidRecipient() == true && n instanceof Schedulable s) {
                System.out.println(s.schedule(dateTime));
                count = count + 1;
            }
        }
        return count;
    }
}