public class Customer implements Observer {

    public String name;

    public Customer(String name) {
        this.name = name;
    }

    public void update(String msg) {
        System.out.println(" "+msg);
    }

}