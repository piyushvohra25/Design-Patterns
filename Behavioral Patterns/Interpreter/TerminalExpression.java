public class TerminalExpression implements Expression {

    public int value;

    public TerminalExpression(int value) {
        this.value = value;
    }

    public int interpret() {
        return value;
    }
    
}