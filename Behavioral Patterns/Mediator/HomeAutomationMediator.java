class HomeAutomationMediator implements Mediator {

    private Alarm alarm;
    private CoffeePot coffeePot;
    private Calendar calendar;
    private Sprinkler sprinkler;

    public void setColleagues(Alarm alarm, CoffeePot coffeePot, Calendar calendar, Sprinkler sprinkler) {
        this.alarm = alarm;
        this.coffeePot = coffeePot;
        this.calendar = calendar;
        this.sprinkler = sprinkler;
    }

    @Override
    public void onAlarmEvent() {
        System.out.println("Mediator: Alarm event received. Coordinating rules...");
        boolean weekend = calendar.isWeekend();
        
        if (!weekend) {
            coffeePot.startCoffee();
        } else {
            System.out.println("Mediator: No coffee on weekend.");
        }
        
        checkTemp();
    }

    @Override
    public void onCalendarEvent(String eventType) {
        if (eventType.equals("TrashDay") && calendar.isTrashDay()) {
            alarm.resetAlarm();
        }
    }
    
    private void checkShower() {
        System.out.println("Mediator: Checking shower status...");
    }
    
    private void checkTemp() {
        System.out.println("Mediator: Checking temperature...");
    }
    
}