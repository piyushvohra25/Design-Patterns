public class EmailSender implements Sender {

    @Override
    public void send(String msg, String senderName) {
        System.out.println("Email: " + msg);
        System.out.println("Sent by: " + senderName);
    }
    
}