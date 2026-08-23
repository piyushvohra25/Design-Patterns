public class Main {
    
    public static void main(String args[]) {
        PizzaStore indianStore = new IndianPizzaStore();
        indianStore.orderPizza("cheese");

        System.out.println();

        PizzaStore italianStore = new ItalianPizzaStore();
        italianStore.orderPizza("pepperoni");
    }

}