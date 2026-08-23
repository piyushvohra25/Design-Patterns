public class Main {

    public static void main(String args[]) {
        RedAngryBird r1 = new RedAngryBird("RED");
        r1.fly();
        r1.hit();

        try {
            RedAngryBird r2 = (RedAngryBird)r1.clone();
            r2.fly();
            r2.hit();
        } catch(CloneNotSupportedException e) {
            System.out.println("Exception ocuured!");
        }
    }

}