class Calendar extends Colleague {

    public Calendar(Mediator m) {
        super(m);
    }

    public boolean isWeekend() {
        System.out.println("Calendar: Checking day... It is a Weekday.");
        return false; 
    }

    public boolean isTrashDay() {
        System.out.println("Calendar: Checking trash day... It is Trash Day.");
        return true;
    }
    
    public void checkCalendarEvent(String eventType) {
        m.onCalendarEvent(eventType);
    }
    
}