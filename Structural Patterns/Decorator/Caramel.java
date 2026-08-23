public class Caramel extends Toppings {

    Coffee c;

    public Caramel(Coffee c) {
        this.c = c;
    }

    public int cost() {
        return c.cost() + 60;
    }
    
}