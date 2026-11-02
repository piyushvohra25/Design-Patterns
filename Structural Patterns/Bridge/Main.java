public class Main {

    public static void main(String args[]) {

        Notification n1 = new ReminderNotification(new EmailSender());
        n1.notify("Hello Message!", "Piyush");

        System.out.println();

        Notification n2 = new ReminderNotification(new SMSSender());
        n2.notify("Hello Message!", "Piyush");

        System.out.println();

        Notification n3 = new AlertNotification(new EmailSender());
        n3.notify("Hello Message!", "Piyush");

        System.out.println();

        Notification n4 = new AlertNotification(new SMSSender());
        n4.notify("Hello Message!", "Piyush");

    }
    
}