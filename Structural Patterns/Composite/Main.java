public class Main {

    public static void main(String args[]) {

        Folder fd1 = new Folder("Placement Folder");
        File f1 = new File("Resume", 50);
        fd1.add(f1);

        Folder fd2 = new Folder("Certifications");
        File f2 = new File("Java Certification", 20);
        File f3 = new File("Full Stack Certification", 30);
        fd2.add(f2);
        fd2.add(f3);

        fd1.add(fd2);

        System.out.println("Folder 1 contains: ");
        fd1.myData();

        System.out.println("Size of Folder 1 = " + fd1.showSize());

    }
}