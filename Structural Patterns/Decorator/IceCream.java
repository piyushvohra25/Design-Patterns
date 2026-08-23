public class IceCream extends Toppings {

    Coffee c;

    public IceCream(Coffee c) {
        this.c = c;
    }

    public int cost() {
        return c.cost() + 100;
    }
    
}