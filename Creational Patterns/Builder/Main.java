public class Main {

    public static void main(String args[]) {
        Director d = new Director();
        PersonBuilder pb = new PersonBuilder();

        d.createStudent(pb);

        Person p = pb.getPerson();
        System.out.println(p);

    }

}