public class Main {

    public static void main(String[] args) {
        HomeAutomationMediator mediator = new HomeAutomationMediator();

        Alarm alarm = new Alarm(mediator);
        CoffeePot coffeePot = new CoffeePot(mediator);
        Calendar calendar = new Calendar(mediator);
        Sprinkler sprinkler = new Sprinkler(mediator);

        mediator.setColleagues(alarm, coffeePot, calendar, sprinkler);

        System.out.println("--- Simulating Morning Alarm ---");
        alarm.startRinging();
        
        System.out.println("\n--- Simulating Calendar Event ---");
        calendar.checkCalendarEvent("TrashDay");
    }

}