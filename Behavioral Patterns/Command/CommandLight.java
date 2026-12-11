public class CommandLight implements Command {

    ReceiverLight l;

    public CommandLight(ReceiverLight l) {
        this.l = l;
    }

    public void executeOn() {
        l.on();
    }

    public void executeOff() {
        l.off();
    }
    
}