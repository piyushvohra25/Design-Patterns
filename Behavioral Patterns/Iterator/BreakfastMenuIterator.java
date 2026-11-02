import java.util.*;

public class BreakfastMenuIterator implements Iterator {

    ArrayList<MenuItem> items;
    int position;

    public BreakfastMenuIterator(ArrayList<MenuItem> items) {
        this.items = items;
    }

    public Object next() {
        MenuItem menuItem = items.get(position);
        position = position + 1;
        return menuItem;
    }

    public boolean hasNext() {
        return position < items.size();
    }
    
}