public class Main {

    public static void main(String args[]) {
        RBU r1 = new RBU(new SteelFurnitureFactory());
        r1.setupClass();
        r1.setupCanteen();

        RBU r2 = new RBU(new WoodenFurnitureFactory());
        r2.setupClass();
        r2.setupCanteen();
    }

}