public class SMSSender implements Sender {

    @Override
    public void send(String msg, String senderName) {
        System.out.println("SMS: " + msg);
        System.out.println("Sent by: " + senderName);
    }
    
}