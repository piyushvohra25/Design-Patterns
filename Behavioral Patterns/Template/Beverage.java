abstract public class Beverage {

    public void addWater() {
        System.out.println("Water added...");
    }

    public void addMilk() {
        System.out.println("Milk added...");
    }

    abstract public void addBeverage();

    public void boil() {
        System.out.println("Boiling started...");
    }

    abstract public void addChoice();

    public void addSugar() {
        System.out.println("Sugar added!");
    }

    public void pourInCup() {
        System.out.println("Finally pouring into the cup!");
    }

    public void prepareBeverage() {
        addWater();
        addMilk();
        addBeverage();
        boil();
        addChoice();
        addSugar();
        pourInCup();
    }
    
}