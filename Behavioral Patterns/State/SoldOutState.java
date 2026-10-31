public class SoldOutState implements State {

    GumballMachine gumballMachine;

    public SoldOutState(GumballMachine gumballMachine) {
        this.gumballMachine = gumballMachine;
    }

    public void insertQuarter() {
        System.out.println("Machine is sold out!");
    }

    public void ejectQuarter() {
        System.out.println("You need to insert quarter first!");
    }

    public void turnCrank() {
        System.out.println("Crank turned, but no gumballs!");
    }

    public void dispense() {
        System.out.println("No gumballs dispensed!");
    }
    
}