public class Main {

    public static void main(String args[]) {
        Turkey t = new WildTurkey();

        Duck duck = new TurkeyAdapter(t);
        duck.fly();
        duck.quack();
    }

}