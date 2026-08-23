abstract public class Pizza {

    abstract public void receipe();

    public void bake() {
        System.out.println("Bake for 25 minutes at 350");
    }

    public void cut() {
        System.out.println("Cutting the pizza into diagonal slices");
    }

    public void pack() {
        System.out.println("Place pizza in official PizzaStore box");
    }

}