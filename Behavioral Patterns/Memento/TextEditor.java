public class TextEditor {

    public String text = "";

    public void write(String newText) {
        this.text += newText;
    }

    public Memento save() {
        return new Memento(text);
    }

    public void restore(Memento m) {
        this.text = m.getText();
    }

    public void print() {
        System.out.println(text);
    }
    
}