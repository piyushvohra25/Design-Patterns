public class Main {

    public static void main(String args[]) {
        ChocolateBoiler cb1 = ChocolateBoiler.getChocolateBoilerObject();
        ChocolateBoiler cb2 = ChocolateBoiler.getChocolateBoilerObject();

        cb1.fill();
        cb1.boil();
        cb2.fill();
        cb1.empty();
        cb2.fill();
    }
}