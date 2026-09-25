import java.util.*;

public class ProxyServer implements Server {

    public RealServer rs;
    protected String username;
    protected String password;

    public void setCredentials(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public void connect(String url) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String inputUsername = sc.nextLine();

        System.out.print("Enter password: ");
        String inputPassword = sc.nextLine();

        sc.close();

        setCredentials(inputUsername, inputPassword);

        if (username.equals("piyush_vohra_100") && password.equals("pvohra1234")) {
            rs = new RealServer();
            rs.connect(url);
        } else {
            System.out.println("Access denied. Invalid credentials.");
        }
    }

}