public class InvokerRemote {

    Command c;

    public InvokerRemote(Command c) {
        this.c = c;
    }

    public void onCommand() {
        c.executeOn();
    }

    public void offCommand() {
        c.executeOff();
    }
    
}