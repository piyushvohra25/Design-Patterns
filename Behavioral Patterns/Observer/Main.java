public class Main {

    public static void main(String[] args) {

        Observer c1 = new Customer("Piyush");
        Observer c2 = new Customer("Manish");

        Subject amazon = new Amazon("iPhone 18");

        amazon.addCustomer(c1);
        amazon.addCustomer(c2);

        amazon.updateStock("iPhone 18");

    }
    
}