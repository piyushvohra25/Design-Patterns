class CoffeePot extends Colleague {

    public CoffeePot(Mediator m) {
        super(m);
    }

    public void startCoffee() {
        System.out.println("CoffeePot: Starting to make coffee.");
    }
    
}