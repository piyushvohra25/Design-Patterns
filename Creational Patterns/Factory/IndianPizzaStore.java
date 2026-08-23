public class IndianPizzaStore extends PizzaStore {

    public Pizza createPizza(String type) {
        if(type.equals("cheese")) {
            return new IndianCheesePizza();
        } else if(type.equals("pepperoni")) {
            return new IndianPepperoniPizza();
        } else {
            return null;
        }
    }
    
}