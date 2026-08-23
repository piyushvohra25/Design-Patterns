public class Main {

    public static void main(String args[]) {
        Coffee c = new Espresso();
        Toppings t1 = new Mocha(c);
        Toppings t2 = new Caramel(t1);
        Toppings t3 = new IceCream(t2);

        System.out.println(t3.cost());

        c = new HouseBlend();
        t1 = new Mocha(c);
        t2 = new Caramel(t1);
        t3 = new IceCream(t2);

        System.out.println(t3.cost());
    }
}