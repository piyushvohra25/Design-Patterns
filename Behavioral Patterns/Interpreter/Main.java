public class Main {

    public static void main(String args[]) {
        Expression e1 = new NonTerminalExpression(new TerminalExpression(4), new TerminalExpression(5));
        System.out.println(e1.interpret());
    }

}