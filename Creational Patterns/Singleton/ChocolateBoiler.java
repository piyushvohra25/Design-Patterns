public class ChocolateBoiler {

    public boolean isEmpty;
    public boolean isBoiled;
    public static ChocolateBoiler cb = new ChocolateBoiler();

    private ChocolateBoiler() {
        this.isEmpty = true;
        this.isBoiled = false;
    }

    public static ChocolateBoiler getChocolateBoilerObject() {
        return cb;
    }

    public void fill() {
        if(isEmpty) {
            System.out.println("Fill the boiler");
            isEmpty = false;
        } else {
            System.out.println("Boiler already filled!");
        }
    }

    public void boil() {
        if(!isEmpty && !isBoiled) {
            System.out.println("Boiling Chocolate finished!");
            isBoiled = true;
        } else if(!isEmpty && isBoiled) {
            System.out.println("Already Boiled!");
        } else {
            System.out.println("Boiler is empty!");
        }
    }

    public void empty() {
        if(isEmpty) {
            System.out.println("Already empty!");
        } else {
            System.out.println("Boiler unfilled!");
            isBoiled = false;
            isEmpty = true;
        }
    }

}