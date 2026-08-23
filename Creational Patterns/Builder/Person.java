public class Person {

    public String fname;
    public String lname;
    public int age;
    public int height;
    public int bp;
    public int heartRate;
    public int sscMarks;
    public int hscMarks;
    public float cgpa;

    public Person(PersonBuilder pb) {
        this.fname = pb.getFname();
        this.lname = pb.getLname();
        this.age = pb.getAge();
        this.height = pb.getHeight();
        this.bp = pb.getBp();
        this.heartRate = pb.getHeartRate();
        this.sscMarks = pb.getSscMarks();
        this.hscMarks = pb.getHscMarks();
        this.cgpa = pb.getCgpa();
    }

    public String toString() {
        return "Person{" +
                "fname='" + fname + '\'' +
                ", lname='" + lname + '\'' +
                ", age=" + age +
                ", height=" + height +
                ", bp=" + bp +
                ", heartRate=" + heartRate +
                ", sscMarks=" + sscMarks +
                ", hscMarks=" + hscMarks +
                ", cgpa=" + cgpa +
                '}';
    }
    
}