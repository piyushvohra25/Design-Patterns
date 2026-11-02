import java.util.*;

public class BreakfastMenu implements Menu {

    ArrayList<MenuItem> menuItems;

    public BreakfastMenu() {
        menuItems = new ArrayList<MenuItem>();
    }

    public void addItem(String name, String description, boolean vegetarian, double price) {
        MenuItem item = new MenuItem(name, description, vegetarian, price);
        menuItems.add(item);
    }

    public Iterator createIterator() {
        return new BreakfastMenuIterator(menuItems);
    }

}