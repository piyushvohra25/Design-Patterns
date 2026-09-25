public class ReminderNotification extends Notification {

    public ReminderNotification(Sender s) {
        super(s);
    }

    public void notify(String msg, String senderName) {
        System.out.println("Reminder Notification:");
        s.send(msg, senderName);
    }
    
}