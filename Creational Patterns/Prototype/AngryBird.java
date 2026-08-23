abstract public class AngryBird implements Cloneable {

    public String color;

    public AngryBird(String color) {
        this.color = color;
    }

    abstract public void fly();

    abstract public void hit();

    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
}