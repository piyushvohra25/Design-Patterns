public class Main {

    public static void main(String args[]) {

        System.out.println("--- Mallard Duck ---");

        Duck mallard = new MallardDuck();
        mallard.display();
        mallard.performQuack();
        mallard.performFly();

        System.out.println("\n--- Rubber Duck ---");
        Duck rubberDuck = new RubberDuck();
        rubberDuck.display();
        rubberDuck.performQuack();
        rubberDuck.performFly();

        System.out.println("\n--- Upgrading Rubber Duck ---");
        rubberDuck.setFlyBehavior(new FlyWithWings());
        System.out.println("Rubber duck attached with a rocket pack!");
        rubberDuck.performFly();
    }

}