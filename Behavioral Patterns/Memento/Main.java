public class Main {

    public static void main(String args[]) {

        TextEditor te = new TextEditor();
        CareTaker ct = new CareTaker();

        te.write("Hello");
        te.write(", Piyush here!");
        te.print();
        ct.addMemento(te.save());

        te.write(" How are you?");
        te.print();
        te.restore(ct.getMemento());
        te.print();

    }

}