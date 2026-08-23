public class Mocha extends Toppings {

    Coffee c;

    public Mocha(Coffee c) {
        this.c = c;
    }

    public int cost() {
        return c.cost() + 75;
    }
    
}