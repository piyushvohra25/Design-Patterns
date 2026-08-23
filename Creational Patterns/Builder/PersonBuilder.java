public class PersonBuilder {

    public String fname;
    public String lname;
    public int age;
    public int height;
    public int bp;
    public int heartRate;
    public int sscMarks;
    public int hscMarks;
    public float cgpa;

    public String getFname() {
        return fname;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public String getLname() {
        return lname;
    }

    public void setLname(String lname) {
        this.lname = lname;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getBp() {
        return bp;
    }

    public void setBp(int bp) {
        this.bp = bp;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(int heartRate) {
        this.heartRate = heartRate;
    }

    public int getSscMarks() {
        return sscMarks;
    }

    public void setSscMarks(int sscMarks) {
        this.sscMarks = sscMarks;
    }

    public int getHscMarks() {
        return hscMarks;
    }

    public void setHscMarks(int hscMarks) {
        this.hscMarks = hscMarks;
    }

    public float getCgpa() {
        return cgpa;
    }

    public void setCgpa(float cgpa) {
        this.cgpa = cgpa;
    }

    // SPECIAL METHOD (OBJECT CREATION)
    public Person getPerson() {
        return new Person(this);
    }

}