public class AlertNotification extends Notification {

    public AlertNotification(Sender s) {
        super(s);
    }

    public void notify(String msg, String senderName) {
        System.out.println("Alert Notification:");
        s.send(msg, senderName);
    }
    
}