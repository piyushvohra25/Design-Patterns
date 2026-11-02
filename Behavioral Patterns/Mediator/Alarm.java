public class Alarm extends Colleague {

    public Alarm(Mediator m) {
        super(m);
    }

    public void startRinging() {
        System.out.println("Alarm: Ringing... Snooze turned off.");
        m.onAlarmEvent();
    }

    public void resetAlarm() {
        System.out.println("Alarm: Resetting alarm for tomorrow.");
    }
    
}