public class SoldState implements State {

    GumballMachine gumballMachine;

    public SoldState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        System.out.println("Wait, yo've already turned the crank!");
    }

    public void ejectQuarter() {
        System.out.println("Sorry!, you've turned the crank!");
    }

    public void turnCrank() {
        System.out.println("Yo've already turned the crank!");
    }

    public void dispense() {
        gumballMachine.releaseBall();

        if(gumballMachine.getCount() > 0) {
            gumballMachine.setState(gumballMachine.getNoQuarterState());
        } else {
            System.out.println("Machine is now out of gumballs!");
            gumballMachine.setState(gumballMachine.getSoldOutState());
        }
    }
    
}