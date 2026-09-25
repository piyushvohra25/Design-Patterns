public class RealHDImage implements Image {

    String name;

    public RealHDImage(String name) {
        this.name = name;
        loadImageFromStorage(name);
    }

    public void loadImageFromStorage(String name) {
        System.out.println("Loading"+" "+name+" from storage.");
    }

    public String getFileName() {
        return name;
    }

    public void display() {
        System.out.println("Displaying"+" "+name);
    }
    
}