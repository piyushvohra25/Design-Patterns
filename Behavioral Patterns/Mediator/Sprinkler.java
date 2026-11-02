class Sprinkler extends Colleague {

    public Sprinkler(Mediator m) {
        super(m);
    }

    public void doSprinkler() {
        System.out.println("Sprinkler: Watering the lawn.");
    }

}