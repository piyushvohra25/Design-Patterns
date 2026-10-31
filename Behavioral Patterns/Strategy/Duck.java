public abstract class Duck {

    FlyBehavior fb;
    QuackBehavior qb;

    public void setFlyBehavior(FlyBehavior fb) {
        this.fb = fb;
    }

    public void setQuackBehavior(QuackBehavior qb) {
        this.qb = qb;
    }

    abstract public void display();

    public void performFly() {
        fb.fly();
    }

    public void performQuack() {
        qb.quack();
    }

    public void swim() {
        System.out.println("Can Swim....");
    }
    
}