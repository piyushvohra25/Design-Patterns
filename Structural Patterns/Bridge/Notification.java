abstract public class Notification {

    Sender s;

    public Notification(Sender s) {
        this.s = s;
    }

    abstract public void notify(String msg, String senderName);
    
}