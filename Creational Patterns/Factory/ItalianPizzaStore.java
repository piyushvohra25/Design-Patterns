public class ItalianPizzaStore extends PizzaStore {

    public Pizza createPizza(String type) {
        if(type.equals("cheese")) {
            return new ItalianCheesePizza();
        } else if(type.equals("pepperoni")) {
            return new ItalianPepperoniPizza();
        } else {
            return null;
        }
    }
    
}