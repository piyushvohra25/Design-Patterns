public class Main {

    public static void main(String args[]) {
        ReceiverLight light = new ReceiverLight();
        Command lightCommand = new CommandLight(light);
        InvokerRemote remote = new InvokerRemote(lightCommand);

        remote.onCommand();
        remote.offCommand();
    }

}