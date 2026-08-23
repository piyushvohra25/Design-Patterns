public class Director {

    public void createPatient(PersonBuilder pb) {
        pb.setFname("Manish");
        pb.setLname("Pande");
        pb.setAge(23);
        pb.setBp(80);
        pb.setHeartRate(95);
        pb.getPerson();
    }

    public void createStudent(PersonBuilder pb) {
        pb.setFname("Piyush");
        pb.setLname("Vohra");
        pb.setAge(20);
        pb.setHscMarks(89);
        pb.setSscMarks(99);
        pb.setCgpa((float) 9.94);
        pb.getPerson();
    }
    
}