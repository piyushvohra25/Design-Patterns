import java.util.*;

public class LunchMenu implements Menu {

    ArrayList<MenuItem> menuItems;

    public LunchMenu() {
        menuItems = new ArrayList<>();
    }

    public void addItem(String name, String description, boolean vegetarian, double price) {
        MenuItem item = new MenuItem(name, description, vegetarian, price);
        menuItems.add(item);
    }

    public Iterator createIterator() {
        return new LunchMenuIterator(menuItems);
    }

}