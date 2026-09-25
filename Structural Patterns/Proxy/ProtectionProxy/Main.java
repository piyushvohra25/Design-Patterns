public class Main {

    public static void main(String args[]) {

        Server s = new ProxyServer();
        s.connect("www.google.com");
        
    }
}