import java.util.*;

public class CareTaker {

    ArrayList<Memento> list = new ArrayList<>();

    public void addMemento(Memento m) {
        list.add(m);
    }

    public Memento getMemento() {
        return list.remove(list.size() - 1);
    }
    
}