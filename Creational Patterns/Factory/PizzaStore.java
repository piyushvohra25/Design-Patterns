abstract public class PizzaStore {

    public void orderPizza(String type) {
        Pizza pizza;

        pizza = createPizza(type);

        pizza.receipe();
        pizza.bake();
        pizza.cut();
        pizza.pack();
    }

    abstract public Pizza createPizza(String type);
    
}