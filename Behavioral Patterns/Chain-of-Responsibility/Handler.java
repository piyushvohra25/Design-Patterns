public interface Handler {

    public void processRequest();

    public void callNextHandler();
    
}