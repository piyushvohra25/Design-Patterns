import java.util.*;

public class Amazon implements Subject {

    public String productName;

    List<Observer> customerList = new ArrayList<>();

    public Amazon(String productName) {
        this.productName = productName;
    }

    public void addCustomer(Observer o) {
        customerList.add(o);
    }

    public void removeCustomer(Observer o) {
        customerList.remove(o);
    }

    public void notification(String message) {
        int count = 1;
        for(Observer o : customerList) {
            o.update("Customer "+count+" notified: "+message);
            count++;
        }
    }

    public void updateStock(String stockUpdate) {
        System.out.println("Stock updated for: "+stockUpdate);
        notification("Stock updated for: "+stockUpdate);
    }

}